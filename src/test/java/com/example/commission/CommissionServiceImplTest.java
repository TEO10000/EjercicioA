package com.example.commission;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.math.BigDecimal;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class CommissionServiceImplTest {

    @Mock
    private CommissionRateProvider rateProvider;

    @InjectMocks
    private CommissionServiceImpl commissionService;

    @Test
    @DisplayName("Debe lanzar excepción si el monto es negativo")
    void negativeAmountThrowsException() {
        BigDecimal negative = new BigDecimal("-1");

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> commissionService.calculateCommission(negative));

        assertTrue(ex.getMessage().toLowerCase().contains("negative"));
    }

    @Test
    @DisplayName("Debe lanzar excepción si el monto es null")
    void nullAmountThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> commissionService.calculateCommission(null));
    }

    @Test
    @DisplayName("Límite inferior: 0 usa la tasa del proveedor")
    void boundaryAtZero() {
        BigDecimal amount = BigDecimal.ZERO;
        when(rateProvider.getRateFor(amount)).thenReturn(new BigDecimal("0.01"));

        BigDecimal result = commissionService.calculateCommission(amount);

        assertEquals(new BigDecimal("0.00"), result);
        verify(rateProvider).getRateFor(amount);
    }

    @Test
    @DisplayName("Límite: 1000")
    void boundaryAtOneThousand() {
        BigDecimal amount = new BigDecimal("1000");
        when(rateProvider.getRateFor(amount)).thenReturn(new BigDecimal("0.01"));

        BigDecimal result = commissionService.calculateCommission(amount);

        assertEquals(new BigDecimal("10.00"), result); // 1000 * 0.01
        verify(rateProvider).getRateFor(amount);
    }

    @Test
    @DisplayName("Justo encima de 1000")
    void justAboveOneThousand() {
        BigDecimal amount = new BigDecimal("1000.01");
        when(rateProvider.getRateFor(amount)).thenReturn(new BigDecimal("0.015"));

        BigDecimal result = commissionService.calculateCommission(amount);

        // 1000.01 * 0.015 = 15.00015 → 15.00
        assertEquals(new BigDecimal("15.00"), result);
        verify(rateProvider).getRateFor(amount);
    }

    @Test
    @DisplayName("Límite: 5000")
    void boundaryAtFiveThousand() {
        BigDecimal amount = new BigDecimal("5000");
        when(rateProvider.getRateFor(amount)).thenReturn(new BigDecimal("0.015"));

        BigDecimal result = commissionService.calculateCommission(amount);

        assertEquals(new BigDecimal("75.00"), result); // 5000 * 0.015
        verify(rateProvider).getRateFor(amount);
    }

    @Test
    @DisplayName("Justo encima de 5000")
    void justAboveFiveThousand() {
        BigDecimal amount = new BigDecimal("5000.01");
        when(rateProvider.getRateFor(amount)).thenReturn(new BigDecimal("0.02"));

        BigDecimal result = commissionService.calculateCommission(amount);

        // 5000.01 * 0.02 = 100.0002 → 100.00
        assertEquals(new BigDecimal("100.00"), result);
        verify(rateProvider).getRateFor(amount);
    }

    @Test
    @DisplayName("Redondeo HALF_UP a 2 decimales")
    void roundingHalfUp() {
        BigDecimal amount = new BigDecimal("333.33");
        when(rateProvider.getRateFor(amount)).thenReturn(new BigDecimal("0.015"));

        BigDecimal result = commissionService.calculateCommission(amount);

        // 333.33 * 0.015 = 4.99995 → 5.00
        assertEquals(new BigDecimal("5.00"), result);
        verify(rateProvider).getRateFor(amount);
    }
}
