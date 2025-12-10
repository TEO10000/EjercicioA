package com.example.commission;

import java.math.BigDecimal;

public interface CommissionRateProvider {

    /**
     * Devuelve el porcentaje de comisión para el monto dado.
     * Ejemplo: 0.01 para 1%, 0.015 para 1.5%, etc.
     */
    BigDecimal getRateFor(BigDecimal salesAmount);
}
