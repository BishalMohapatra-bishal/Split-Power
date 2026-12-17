package com.SplitPower.split_power.dtos;

import java.math.BigDecimal;
import java.util.List;

public record ConsumerResponse(

        Long id,
        String consumerName,

        BigDecimal meterRentCharge,
        BigDecimal demandCharge,
        BigDecimal dutyPercentage,

        BigDecimal extraFixedUnit,

        ConsumerDetailsRequest.ExtraUnitOperation extraUnitOperation,
        BigDecimal extraUnits,

        List<BillResponse> bill
) {
}
