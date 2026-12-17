package com.SplitPower.split_power.service.impl;

import com.SplitPower.split_power.dtos.ConsumerDetailsRequest;
import com.SplitPower.split_power.dtos.ConsumerResponse;
import com.SplitPower.split_power.dtos.CreateConsumerRequest;
import com.SplitPower.split_power.service.IConsumerService;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

public class ConsumerServiceImpl implements IConsumerService {
    @Override
    public ConsumerResponse createConsumer(CreateConsumerRequest consumerRequest,
                                           ConsumerDetailsRequest detailsRequest) {
        return null;
    }

    @Override
    public ConsumerResponse updateConsumerDetails(Long consumerId, ConsumerDetailsRequest detailsRequest) {
        return null;
    }

    @Override
    public ConsumerResponse getConsumerById(Long consumerId) {
        return null;
    }

    @Override
    public List<ConsumerResponse> getAllConsumers() {
        return List.of();
    }

    @Override
    public void deleteConsumer(Long consumerId) {

    }

    public BigDecimal toSignedExtraUnits(
            BigDecimal extraFixedUnits,
            ConsumerDetailsRequest.ExtraUnitOperation operation) {

        BigDecimal magnitude = (extraFixedUnits != null)
                ? extraFixedUnits.abs().setScale(2, RoundingMode.HALF_UP)
                : BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);

        ConsumerDetailsRequest.ExtraUnitOperation resolvedOp =
                (operation != null) ? operation : ConsumerDetailsRequest.ExtraUnitOperation.ADD;

        return switch (resolvedOp) {
            case ADD -> magnitude;
            case SUBTRACT -> magnitude.compareTo(BigDecimal.ZERO) == 0
                    ? magnitude
                    : magnitude.negate();
        };
    }
}
