package com.SplitPower.split_power.dtos;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record ConsumerDetailsRequest(
        @NotNull(message = "Meter rent charge is required")
        @DecimalMin(value = "0.00", message = "Meter rent charge cannot be negative")
        @Digits(integer = 8, fraction = 2)
        BigDecimal meterRentCharge,

        @NotNull(message = "Demand charge is required")
        @DecimalMin(value = "0.00", message = "Demand charge cannot be negative")
        @Digits(integer = 8, fraction = 2)
        BigDecimal demandCharge,

        @NotNull(message = "Duty percentage is required")
        @DecimalMin(value = "0.00", message = "Duty percentage cannot be negative")
        @DecimalMax(value = "100.00", message = "Duty percentage cannot exceed 100.00")
        @Digits(integer = 3, fraction = 2)
        BigDecimal dutyPercentage,

        @NotNull(message = "Extra unit operation is required")
        ExtraUnitOperation extraUnitOperation,

        @NotNull(message = "Extra fixed units value is required")
        @DecimalMin(value = "0.00", message = "Extra fixed units magnitude cannot be negative")
        @Digits(integer = 8, fraction = 2)
        BigDecimal extraFixedUnits
) {
    public enum ExtraUnitOperation {
        ADD,
        SUBTRACT
    }

    // Compact constructor
    public ConsumerDetailsRequest {
        if (extraUnitOperation == null) {
            extraUnitOperation = ExtraUnitOperation.ADD;
        }
    }
}
