package com.example.commission;

import java.math.BigDecimal;

public interface CommissionService {

    /**
     * Calcula la comisión para un monto de ventas dado.
     *
     * @param salesAmount monto total de ventas (no negativo)
     * @return comisión calculada, redondeada a 2 decimales
     * @throws IllegalArgumentException si salesAmount es negativo o null
     */
    BigDecimal calculateCommission(BigDecimal salesAmount);
}
