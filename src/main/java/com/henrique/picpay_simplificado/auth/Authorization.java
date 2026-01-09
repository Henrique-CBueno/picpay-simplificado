package com.henrique.picpay_simplificado.auth;

import com.fasterxml.jackson.annotation.JsonProperty;

public record Authorization(
        String status,
        AuthorizationData data) {
    public boolean isAuthorized() {
        return "success".equalsIgnoreCase(status) && data != null && data.authorization();
    }

    public record AuthorizationData(
            @JsonProperty("authorization") boolean authorization) {
    }
}
