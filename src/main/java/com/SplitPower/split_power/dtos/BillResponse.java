package com.SplitPower.split_power.dtos;

import java.math.BigDecimal;
import java.time.YearMonth;

public record BillResponse(

        Long id,
        Long consumerId,
        String consumerName,
        YearMonth billingPeriod,

        BigDecimal prevMonthUnits,
        BigDecimal currentMonthUnits,
        BigDecimal unitsConsumed,
        BigDecimal extraUnits,

        BigDecimal energyCharge,
        BigDecimal meterRent,
        BigDecimal demandCharge,
        BigDecimal dutyPercentage,
        BigDecimal dutyAmount,
        BigDecimal totalAmount
) {
}
