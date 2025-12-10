package com.example.commission;

import java.math.BigDecimal;

public class DefaultCommissionRateProvider implements CommissionRateProvider {

    private static final BigDecimal ONE_THOUSAND = new BigDecimal("1000");
    private static final BigDecimal FIVE_THOUSAND = new BigDecimal("5000");

    @Override
    public BigDecimal getRateFor(BigDecimal salesAmount) {
        if (salesAmount.compareTo(ONE_THOUSAND) <= 0) {
            return new BigDecimal("0.01");   // 1%
        } else if (salesAmount.compareTo(FIVE_THOUSAND) <= 0) {
            return new BigDecimal("0.015");  // 1.5%
        } else {
            return new BigDecimal("0.02");   // 2%
        }
    }
}
