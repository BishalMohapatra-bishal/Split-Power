package com.SplitPower.split_power.service.impl;

import com.SplitPower.split_power.dtos.BillResponse;
import com.SplitPower.split_power.dtos.GenerateBillRequest;
import com.SplitPower.split_power.entity.Bill;
import com.SplitPower.split_power.entity.Consumer;
import com.SplitPower.split_power.entity.ConsumerDetails;
import com.SplitPower.split_power.exception.BillNotFoundException;
import com.SplitPower.split_power.exception.ConsumerNotFoundException;
import com.SplitPower.split_power.repository.BillRepository;
import com.SplitPower.split_power.repository.ConsumerRepository;
import com.SplitPower.split_power.service.IBillService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BillServiceImpl implements IBillService {

    private static final BigDecimal HUNDRED = BigDecimal.valueOf(100);
    private static final BigDecimal SLAB_50_LIMIT = BigDecimal.valueOf(50);
    private static final BigDecimal SLAB_200_LIMIT = BigDecimal.valueOf(200);
    private static final BigDecimal SLAB_400_LIMIT = BigDecimal.valueOf(400);

    private static final BigDecimal RATE_UP_TO_50 = new BigDecimal("2.90");
    private static final BigDecimal RATE_UP_TO_200 = new BigDecimal("4.70");
    private static final BigDecimal RATE_UP_TO_400 = new BigDecimal("5.70");
    private static final BigDecimal RATE_ABOVE_400 = new BigDecimal("6.10");

    private final ConsumerRepository consumerRepository;
    private final BillRepository billRepository;

    @Override
    @Transactional
    public BillResponse generateBill(Long consumerId, GenerateBillRequest request) {
        Consumer consumer = findConsumerOrThrow(consumerId);

        if (billRepository.existsByConsumerIdAndBillingPeriod(consumerId, request.billPeriod())) {
            throw new IllegalArgumentException(
                    "Bill already exists for consumer " + consumerId + " in period " + request.billPeriod()
            );
        }

        BigDecimal prevUnits = scale2(request.prevMonthUnit());
        BigDecimal currentUnits = scale2(request.currentMonthUnit());

        if (currentUnits.compareTo(prevUnits) < 0) {
            throw new IllegalArgumentException("Current month units cannot be less than previous month units");
        }

        BigDecimal unitsConsumed = scale2(currentUnits.subtract(prevUnits));

        ConsumerDetails details = consumer.getConsumerDetails();
        BigDecimal signedExtraUnits = scale2(details != null ? details.getExtraFixedUnits() : null);
        BigDecimal meterRent = scale2(details != null ? details.getMeterRentCharge() : null);
        BigDecimal demandCharge = scale2(details != null ? details.getDemandCharge() : null);
        BigDecimal dutyPercentage = scale2(details != null ? details.getDutyPercentage() : null);

        BigDecimal netBillableUnits = calculateNetBillableUnits(unitsConsumed, signedExtraUnits);
        BigDecimal energyCharge = calculateEnergyCharge(netBillableUnits);
        BigDecimal dutyAmount = calculateDutyAmount(energyCharge, dutyPercentage);
        BigDecimal totalAmount = scale2(
                energyCharge
                        .add(meterRent)
                        .add(demandCharge)
                        .add(dutyAmount)
        );

        Bill bill = new Bill();
        bill.setConsumer(consumer);
        bill.setBillingPeriod(request.billPeriod());
        bill.setPrevMonthUnits(prevUnits);
        bill.setCurrentMonthUnits(currentUnits);
        bill.setUnitsConsumed(unitsConsumed);
        bill.setExtraUnits(signedExtraUnits);
        bill.setEnergyCharge(energyCharge);
        bill.setMeterRent(meterRent);
        bill.setDemandCharge(demandCharge);
        bill.setDutyPercentage(dutyPercentage);
        bill.setDutyAmount(dutyAmount);
        bill.setTotalAmount(totalAmount);

        Bill saved = billRepository.save(bill);
        return toBillResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BillResponse> getBillsByConsumerId(Long consumerId) {
        findConsumerOrThrow(consumerId);
        return billRepository.findByConsumerIdOrderByBillingPeriodDesc(consumerId)
                .stream()
                .map(this::toBillResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public BillResponse getBillById(Long consumerId, Long billId) {
        Bill bill = findBillForConsumerOrThrow(consumerId, billId);
        return toBillResponse(bill);
    }

    @Override
    @Transactional
    public void deleteBill(Long consumerId, Long billId) {
        Bill bill = findBillForConsumerOrThrow(consumerId, billId);
        billRepository.delete(bill);
    }

    private Consumer findConsumerOrThrow(Long consumerId) {
        return consumerRepository.findById(consumerId)
                .orElseThrow(() -> new ConsumerNotFoundException("Consumer not found with id: " + consumerId));
    }

    private Bill findBillForConsumerOrThrow(Long consumerId, Long billId) {
        return billRepository.findByIdAndConsumerId(billId, consumerId)
                .orElseThrow(() -> new BillNotFoundException(
                        "Bill " + billId + " not found for consumer " + consumerId
                ));
    }

    private BigDecimal calculateNetBillableUnits(BigDecimal unitsConsumed, BigDecimal signedExtraUnits) {
        BigDecimal netUnits = unitsConsumed.add(signedExtraUnits);
        if (netUnits.compareTo(BigDecimal.ZERO) < 0) {
            return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        }
        return scale2(netUnits);
    }

    private BigDecimal calculateEnergyCharge(BigDecimal netUnits) {
        BigDecimal rate;
        if (netUnits.compareTo(SLAB_50_LIMIT) <= 0) {
            rate = RATE_UP_TO_50;
        } else if (netUnits.compareTo(SLAB_200_LIMIT) <= 0) {
            rate = RATE_UP_TO_200;
        } else if (netUnits.compareTo(SLAB_400_LIMIT) <= 0) {
            rate = RATE_UP_TO_400;
        } else {
            rate = RATE_ABOVE_400;
        }
        return scale2(netUnits.multiply(rate));
    }

    private BigDecimal calculateDutyAmount(BigDecimal energyCharge, BigDecimal dutyPercentage) {
        return scale2(
                energyCharge
                        .multiply(dutyPercentage)
                        .divide(HUNDRED, 4, RoundingMode.HALF_UP)
        );
    }

    private BigDecimal scale2(BigDecimal value) {
        return (value != null ? value : BigDecimal.ZERO).setScale(2, RoundingMode.HALF_UP);
    }

    public BillResponse toBillResponse(Bill bill) {
        Consumer consumer = bill.getConsumer();
        return new BillResponse(
                bill.getId(),
                consumer != null ? consumer.getId() : null,
                consumer != null ? consumer.getConsumerName() : null,
                bill.getBillingPeriod(),
                scale2(bill.getPrevMonthUnits()),
                scale2(bill.getCurrentMonthUnits()),
                scale2(bill.getUnitsConsumed()),
                scale2(bill.getExtraUnits()),
                scale2(bill.getEnergyCharge()),
                scale2(bill.getMeterRent()),
                scale2(bill.getDemandCharge()),
                scale2(bill.getDutyPercentage()),
                scale2(bill.getDutyAmount()),
                scale2(bill.getTotalAmount())
        );
    }
}