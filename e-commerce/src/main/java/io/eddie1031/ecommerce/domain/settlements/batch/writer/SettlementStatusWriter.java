package io.dnlwjtud.ecommerce.domain.settlements.batch.writer;

import io.dnlwjtud.ecommerce.domain.settlements.model.entity.Settlement;
import io.dnlwjtud.ecommerce.domain.settlements.repository.SettlementRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class SettlementStatusWriter  implements ItemWriter<Settlement> {

    private final SettlementRepository settlementRepository;

    @Override
    public void write(Chunk<? extends Settlement> chunk) throws Exception {

        settlementRepository.saveAll(chunk.getItems());
        settlementRepository.flush();

    }

}
