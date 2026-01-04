package io.dnlwjtud.accountservice.service.implementations;

import io.dnlwjtud.accountservice.mapper.AuthenticationMapper;
import io.dnlwjtud.accountservice.model.dto.CreateAccountRequest;
import io.dnlwjtud.accountservice.model.entity.Account;
import io.dnlwjtud.accountservice.repository.AccountRepository;
import io.dnlwjtud.accountservice.service.AccountService;
import io.dnlwjtud.core.events.AccountCreatedEvent;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService, UserDetailsService {

    @Value("${accounts.events.topic.name}")
    private String accountEventsTopicName;

    private final PasswordEncoder passwordEncoder;
    private final AccountRepository accountRepository;

    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Override
    @Transactional
    public void applyCartCode(String accountCode, String cartCode) {

        Account account = getByAccountCode(accountCode);
        account.setCartCode(cartCode);

    }

    @Override
    @Transactional
    public void applyDepositCode(String accountCode, String depositCode) {

        Account account = getByAccountCode(accountCode);
        account.setDepositCode(depositCode);

    }

    @Override
    @Transactional
    public Account create(CreateAccountRequest request) {


        Optional<Account> accountOptional = accountRepository.findByEmail(request.email());

        if ( accountOptional.isPresent() ) {
            throw new IllegalArgumentException("이미 존재하는 회원입니다.");
        }

        Account account = Account.builder()
                .username(request.username())
                .password(passwordEncoder.encode(request.password()))
                .email(request.email())
                .build();

        account = accountRepository.save(account);

        AccountCreatedEvent accountCreatedEvent = new AccountCreatedEvent(account.getCode());

        kafkaTemplate.send(accountEventsTopicName, accountCreatedEvent);

        return account;

    }

    @Override
    @Transactional(readOnly = true)
    public Account getByUsername(String username) {
        return accountRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("해당 회원은 존재하지 않습니다."));
    }

    @Override
    @Transactional(readOnly = true)
    public Account getByAccountCode(String accountCode) {
        return accountRepository.findByCode(accountCode)
                .orElseThrow(() -> new IllegalArgumentException("해당 회원은 존재하지 않습니다."));
    }

    @Override
    @Transactional
    public void deleteByCode(String code) {
        Account findAccount = getByAccountCode(code);
        accountRepository.delete(findAccount);
    }

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Account account = getByUsername(username);

        return AuthenticationMapper.toDetails(account);
    }

}
