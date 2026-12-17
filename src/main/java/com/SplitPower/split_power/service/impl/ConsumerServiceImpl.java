package com.SplitPower.split_power.service.impl;

import com.SplitPower.split_power.dtos.ConsumerDetailsRequest;
import com.SplitPower.split_power.dtos.ConsumerResponse;
import com.SplitPower.split_power.dtos.CreateConsumerRequest;
import com.SplitPower.split_power.service.IConsumerService;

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
}
