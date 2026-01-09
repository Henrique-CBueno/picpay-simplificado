package com.henrique.picpay_simplificado.auth;

import com.henrique.picpay_simplificado.transaction.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class AuthorizerService {
    private final RestClient restClient;
    private static final Logger LOGGER = LoggerFactory.getLogger(AuthorizerService.class);

    public AuthorizerService(RestClient.Builder builder) {
        this.restClient = builder
                .baseUrl("https://util.devi.tools/api/v2/authorize")
                .build();
    }

    public void authorize(Transaction transaction) {
        LOGGER.info("autorizando transacao...");

        ResponseEntity<Authorization> response = restClient.get()
                .retrieve()
                .toEntity(Authorization.class);

        if (response.getStatusCode().isError() || response.getBody() == null || !response.getBody().isAuthorized()) {
            LOGGER.error("Transacao nao foi autorizada. Response: {}", response.getBody());
            throw new UnauthorizedTransactionExeption("transacao nao foi autorizada");
        }
        LOGGER.info("Transacao autorizada com sucesso");
    }

}
