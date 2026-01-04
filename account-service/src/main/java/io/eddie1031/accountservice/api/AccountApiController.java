package io.dnlwjtud.accountservice.api;

import io.dnlwjtud.accountservice.mapper.AccountMapper;
import io.dnlwjtud.accountservice.model.dto.AccountDescription;
import io.dnlwjtud.accountservice.model.dto.AccountDetail;
import io.dnlwjtud.accountservice.model.dto.CreateAccountRequest;
import io.dnlwjtud.accountservice.service.AccountService;
import io.dnlwjtud.base.model.web.BaseResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/accounts")
public class AccountApiController {

    private final AccountService accountService;

    public AccountApiController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BaseResponse<AccountDescription> createAccount(
            @RequestBody @Valid CreateAccountRequest request
    ) {
        return new BaseResponse<>(
                AccountMapper.toDescription(accountService.create(request)),
                "성공적으로 회원가입이 되었습니다."
        );
    }

    @GetMapping("/{code}")
    public BaseResponse<AccountDetail> getAccountDetail(
            @PathVariable String code
    ) {
        return new BaseResponse<>(
                AccountMapper.toDetail(accountService.getByAccountCode(code))
                ,"회원 정보를 성공적으로 불러왔습니다.");
    }


}
