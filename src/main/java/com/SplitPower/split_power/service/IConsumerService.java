package com.SplitPower.split_power.service;

import com.SplitPower.split_power.dtos.ConsumerDetailsRequest;
import com.SplitPower.split_power.dtos.ConsumerResponse;
import com.SplitPower.split_power.dtos.CreateConsumerRequest;

import java.util.List;

public interface IConsumerService {

    ConsumerResponse createConsumer(CreateConsumerRequest consumerRequest, ConsumerDetailsRequest detailsRequest);

    ConsumerResponse updateConsumerDetails(Long consumerId, ConsumerDetailsRequest detailsRequest);

    ConsumerResponse getConsumerById(Long consumerId);

    List<ConsumerResponse> getAllConsumers();

    void deleteConsumerById(Long consumerId);
}
