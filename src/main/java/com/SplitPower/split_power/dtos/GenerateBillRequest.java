package com.SplitPower.split_power.dtos;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.YearMonth;

public record GenerateBillRequest(

        @NotNull(message = "Billing period is required")
        YearMonth billPeriod,

        @NotNull(message = "Previous month is required")
        @DecimalMin(value = "0,00", message = "Previous month unit cannot be negative")
        @Digits(integer = 8, fraction = 2)
        BigDecimal prevMonthUnit,

        @NotNull(message = "Current month is required")
        @DecimalMin(value = "0.00", message = "Current month cannot be negative")
        @Digits(integer = 8, fraction = 2)
        BigDecimal currentMonthUnit
) {
}
