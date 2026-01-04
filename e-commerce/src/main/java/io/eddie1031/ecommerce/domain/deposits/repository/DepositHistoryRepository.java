package io.dnlwjtud.ecommerce.domain.deposits.repository;

import io.dnlwjtud.ecommerce.domain.deposits.model.entity.DepositHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepositHistoryRepository extends JpaRepository<DepositHistory, Long> {
}
