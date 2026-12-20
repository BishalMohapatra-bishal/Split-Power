package com.SplitPower.split_power.service.impl;

import com.SplitPower.split_power.dtos.BillResponse;
import com.SplitPower.split_power.dtos.ConsumerDetailsRequest;
import com.SplitPower.split_power.dtos.ConsumerResponse;
import com.SplitPower.split_power.dtos.CreateConsumerRequest;
import com.SplitPower.split_power.entity.Consumer;
import com.SplitPower.split_power.entity.ConsumerDetails;
import com.SplitPower.split_power.exception.ConsumerAlreadyExistException;
import com.SplitPower.split_power.exception.ConsumerNotFoundException;
import com.SplitPower.split_power.repository.ConsumerRepository;
import com.SplitPower.split_power.service.IConsumerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
@Service
@RequiredArgsConstructor
public class ConsumerServiceImpl implements IConsumerService {

    private final ConsumerRepository consumerRepository;

    @Override
    @Transactional
    public ConsumerResponse createConsumer(
            CreateConsumerRequest consumerReq,
            ConsumerDetailsRequest detailsReq) {

        if (consumerRepository.existsByConsumerNameIgnoreCase(consumerReq.consumerName().trim())) {
            throw new ConsumerAlreadyExistException("Consumer already exists with name: " +
                    consumerReq.consumerName());
        }

        BigDecimal signedExtraUnits = toSignedExtraUnits(
                detailsReq.extraFixedUnits(),
                detailsReq.extraUnitOperation()
        );

        ConsumerDetails details = new ConsumerDetails();
        details.setMeterRentCharge(detailsReq.meterRentCharge());
        details.setDemandCharge(detailsReq.demandCharge());
        details.setDutyPercentage(detailsReq.dutyPercentage());
        details.setExtraFixedUnits(signedExtraUnits);

        Consumer consumer = new Consumer();
        consumer.setConsumerName(consumerReq.consumerName().trim());
        consumer.setConsumerDetails(details);

        Consumer saved = consumerRepository.save(consumer);
        return toConsumerResponse(saved, List.of());
    }

    @Override
    @Transactional
    public ConsumerResponse updateConsumerDetails(
            Long consumerId,
            ConsumerDetailsRequest detailsRequest) {

        Consumer consumer = consumerRepository.findById(consumerId)
                .orElseThrow(() -> new ConsumerNotFoundException("No consumer found with id: " + consumerId));

        ConsumerDetails details = consumer.getConsumerDetails();
        if (details == null) {
            details = new ConsumerDetails();
            consumer.setConsumerDetails(details);
        }

        BigDecimal signedExtraUnits = toSignedExtraUnits(
                detailsRequest.extraFixedUnits(),
                detailsRequest.extraUnitOperation()
        );

        details.setMeterRentCharge(scale2(detailsRequest.meterRentCharge()));
        details.setDemandCharge(scale2(detailsRequest.demandCharge()));
        details.setDutyPercentage(scale2(detailsRequest.dutyPercentage()));
        details.setExtraFixedUnits(signedExtraUnits);

        Consumer saved = consumerRepository.save(consumer);
        return toConsumerResponse(saved, List.of());
    }

    @Override
    @Transactional(readOnly = true)
    public ConsumerResponse getConsumerById(Long consumerId) {
        Consumer dbConsumer = consumerRepository.findById(consumerId)
                .orElseThrow(() -> new ConsumerNotFoundException("No consumer found with id: " + consumerId));
        return toConsumerResponse(dbConsumer, List.of());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ConsumerResponse> getAllConsumers() {
        List<Consumer> consumerList = consumerRepository.findAll();
        return consumerList.stream().map(con -> toConsumerResponse(con, List.of())).toList();
    }

    @Override
    public void deleteConsumerById(Long consumerId) {
        Consumer dbConsumer = consumerRepository.findById(consumerId)
                .orElseThrow(() -> new ConsumerNotFoundException("No consumer found with id: " + consumerId));
        consumerRepository.delete(dbConsumer);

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

    public record ExtraUnitDisplay(
            ConsumerDetailsRequest.ExtraUnitOperation operation,
            BigDecimal magnitude
    ) {}

    public ExtraUnitDisplay fromSignedExtraUnits(BigDecimal signedExtraUnits) {
        BigDecimal value = (signedExtraUnits != null)
                ? signedExtraUnits.setScale(2, RoundingMode.HALF_UP)
                : BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);

        if (value.compareTo(BigDecimal.ZERO) < 0) {
            return new ExtraUnitDisplay(
                    ConsumerDetailsRequest.ExtraUnitOperation.SUBTRACT,
                    value.abs()
            );
        }

        return new ExtraUnitDisplay(
                ConsumerDetailsRequest.ExtraUnitOperation.ADD,
                value
        );
    }

    public ConsumerResponse toConsumerResponse(Consumer consumer, List<BillResponse> billResponses) {
        if (consumer == null) {
            return null;
        }

        ConsumerDetails details = consumer.getConsumerDetails();

        BigDecimal meterRent = scale2(details != null ? details.getMeterRentCharge() : null);
        BigDecimal demandCharge = scale2(details != null ? details.getDemandCharge() : null);
        BigDecimal dutyPercentage = scale2(details != null ? details.getDutyPercentage() : null);
        BigDecimal signedExtraUnits = scale2(details != null ? details.getExtraFixedUnits() : null);

        ExtraUnitDisplay extraDisplay = fromSignedExtraUnits(signedExtraUnits);

        return new ConsumerResponse(
                consumer.getId(),
                consumer.getConsumerName(),
                meterRent,
                demandCharge,
                dutyPercentage,
                signedExtraUnits,
                extraDisplay.operation(),
                extraDisplay.magnitude(),
                billResponses != null ? billResponses : List.of()
        );
    }

    private BigDecimal scale2(BigDecimal value) {
        return (value != null ? value : BigDecimal.ZERO).setScale(2, RoundingMode.HALF_UP);
    }

}
