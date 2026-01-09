package com.henrique.picpay_simplificado.transaction;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("transaction")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping
    public Transaction createTransaction(@RequestBody Transaction transaction) throws JsonProcessingException {
        return transactionService.create(transaction);
    }

    @GetMapping
    public List<Transaction> list() {
        return  transactionService.list();
    }
}
