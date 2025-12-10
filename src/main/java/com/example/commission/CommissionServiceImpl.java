package com.example.commission;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class CommissionServiceImpl implements CommissionService {

    private final CommissionRateProvider rateProvider;

    public CommissionServiceImpl(CommissionRateProvider rateProvider) {
        this.rateProvider = Objects.requireNonNull(rateProvider);
    }

    @Override
    public BigDecimal calculateCommission(BigDecimal salesAmount) {
        if (salesAmount == null) {
            throw new IllegalArgumentException("salesAmount cannot be null");
        }
        if (salesAmount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("salesAmount cannot be negative");
        }

        BigDecimal rate = rateProvider.getRateFor(salesAmount);
        BigDecimal commission = salesAmount.multiply(rate);

        // Redondear a 2 decimales, HALF_UP (estilo monetario)
        return commission.setScale(2, RoundingMode.HALF_UP);
    }
}
