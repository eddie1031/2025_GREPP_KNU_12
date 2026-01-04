package io.dnlwjtud.accountservice.service.handler;

import io.dnlwjtud.accountservice.service.AccountService;
import io.dnlwjtud.core.commands.NotifyAccountCreateFailedAlertCommand;
import io.dnlwjtud.core.commands.NotifyCreatedAccountAlertCommand;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@KafkaListener(topics = {
        "${accounts.commands.topic.name}"
})
@RequiredArgsConstructor
public class AccountCommandHandler {

    private final AccountService accountService;

    @KafkaHandler
    public void handleCommand(@Payload NotifyCreatedAccountAlertCommand command) {

        // 여기서 이메일을 보내는 등의 추가 작업을 수행해 볼 수 있음

        String target = command.accountCode();

        log.info("@@ 새로운 계정이 생성되었습니다 : {}", target);

    }

    @KafkaHandler
    public void handleCommand(@Payload NotifyAccountCreateFailedAlertCommand command) {

        accountService.deleteByCode(command.accountCode());

        // 여기서 이메일을 보내는 등의 추가 작업을 수행해 볼 수 있음

        String target = command.accountCode();

        log.info("@@ 계정 생성에 실패하였습니다. : {}", target);
    }


}
