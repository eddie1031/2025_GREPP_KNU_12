package io.dnlwjtud.accountservice.mapper;

import io.dnlwjtud.accountservice.model.dto.AuthenticationDetails;
import io.dnlwjtud.accountservice.model.entity.Account;

public class AuthenticationMapper {

    public static AuthenticationDetails toDetails(Account account) {
        return new AuthenticationDetails(account.getCode(), account.getUsername(), account.getPassword(), account.getRoles());
    }

}
