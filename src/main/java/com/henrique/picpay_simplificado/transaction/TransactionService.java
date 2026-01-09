package com.henrique.picpay_simplificado.transaction;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.henrique.picpay_simplificado.auth.AuthorizerService;
import com.henrique.picpay_simplificado.notification.NotificationService;
import com.henrique.picpay_simplificado.wallet.Wallet;
import com.henrique.picpay_simplificado.wallet.WalletRepository;
import com.henrique.picpay_simplificado.wallet.WalletType;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TransactionService {
    private final TransactionRepository transactionRepository;
    private final WalletRepository walletRepository;
    private final AuthorizerService authorizerService;
    private final NotificationService notificationService;


    public TransactionService(TransactionRepository transactionRepository, WalletRepository walletRepository, AuthorizerService authorizerService, NotificationService notificationService) {
        this.transactionRepository = transactionRepository;
        this.walletRepository = walletRepository;
        this.authorizerService = authorizerService;
        this.notificationService = notificationService;
    }

    @Transactional
    public Transaction create(Transaction transaction) throws JsonProcessingException {

        // validar a transaçao
        validate(transaction);

        // criar a transação
        Transaction newTransaction = transactionRepository.save(transaction);

        // debitar da carteira
        Wallet payerWallet = walletRepository.findById(transaction.payer()).get();
        walletRepository.save(payerWallet.debit(transaction.value()));

        // creditar na outra carteira
        Wallet payeeWallet = walletRepository.findById(transaction.payee()).get();
        walletRepository.save(payeeWallet.credit(transaction.value()));

        // autorizar transaçao
        authorizerService.authorize(transaction);

        // notificar o usuario (ASSINCRONO)
        notificationService.notify(transaction);

        return newTransaction;

    }

    public List<Transaction> list() {
        return transactionRepository.findAll();
    }



    /*
     * A transaction is valid if:
     * - the payer is a common wallet
     * - the payer has enough balance
     * - the payer is not the payee
     */
    private void validate(Transaction transaction) {
        walletRepository.findById(transaction.payee())
                .map(payee -> walletRepository.findById(transaction.payer())

                        .map(
                                payer -> Boolean.TRUE.equals(isTransactionValid(transaction, payer)) ? transaction : null)
                                .orElseThrow(() -> new InvalidTransactionExeption("Invalid transaction - " + transaction))
                        )

                .orElseThrow(() -> new InvalidTransactionExeption("Invalid transaction - " + transaction));


    }

    private Boolean isTransactionValid(Transaction transaction, Wallet payer) {
        return payer.type() == WalletType.COMUM.getValue() &&
                payer.balance().compareTo(transaction.value()) >= 0 &&
                !payer.id().equals(transaction.payee()) ? true : null;
    }
}
