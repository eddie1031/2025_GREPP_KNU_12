package io.dnlwjtud.accountservice.service;


import io.dnlwjtud.accountservice.model.dto.AuthenticationDetails;
import io.dnlwjtud.base.model.vo.TokenBody;

public interface AuthenticationManager {

    AuthenticationDetails loadAuthenticationByCode(String accountCode);

    boolean validateToken(String token);
    TokenBody parseToken(String token);
    String issueToken(String code);

}
