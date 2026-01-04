package io.dnlwjtud.ecommerce.domain.settlements.service;

import io.dnlwjtud.ecommerce.domain.settlements.model.entity.Settlement;
import io.dnlwjtud.ecommerce.domain.settlements.model.vo.SettlementStatus;

import java.util.List;

public interface SettlementService {

    List<Settlement> prepare(String dateStr);
    List<Settlement> process(String dateStr);

    boolean isProcessable(SettlementStatus status);

}
