package io.dnlwjtud.ecommerce.domain.settlements.model.entity;

import io.dnlwjtud.base.model.persistence.BaseEntity;
import io.dnlwjtud.ecommerce.domain.settlements.model.vo.SettlementStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Settlement extends BaseEntity {

    private String buyerCode;
    private String sellerCode;

    private String orderItemCode;

    @Enumerated(EnumType.STRING)
    private SettlementStatus settlementStatus = SettlementStatus.SETTLEMENT_CREATED;

    private LocalDateTime settlementDate;

    private Double settlementRate;

    private Long totalAmount;

    private Long settlementAmount;

    private Long settlementBalance;

    @Builder
    public Settlement(String buyerCode, String sellerCode, String orderItemCode, LocalDateTime settlementDate, Double settlementRate, Long totalAmount) {
        this.buyerCode = buyerCode;
        this.sellerCode = sellerCode;
        this.orderItemCode = orderItemCode;
        this.settlementDate = settlementDate;
        this.settlementRate = settlementRate;
        this.totalAmount = totalAmount;
    }

    public void process() {
        this.settlementStatus = SettlementStatus.SETTLEMENT_PROCESSING;
    }

    public void done() {
        this.settlementStatus = SettlementStatus.SETTLEMENT_SUCCESS;
        this.settlementDate = LocalDateTime.now();
    }

    public void fail() {
        this.settlementStatus = SettlementStatus.SETTLEMENT_FAILED;
    }

    private long calcSettlementAmount() {
        return (long) this.totalAmount - calcSettlementBalance();
    }

    private long calcSettlementBalance() {
        return (long) (this.totalAmount * this.settlementRate);
    }

    public void applySettlementPolicy() {
        this.settlementBalance = calcSettlementBalance();
        this.settlementAmount = calcSettlementAmount();
    }

}
