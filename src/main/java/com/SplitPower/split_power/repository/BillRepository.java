package com.SplitPower.split_power.repository;

import com.SplitPower.split_power.entity.Bill;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.YearMonth;
import java.util.List;
import java.util.Optional;

public interface BillRepository extends JpaRepository<Bill, Long> {

    boolean existsByConsumerIdAndBillingPeriod(Long consumerId, YearMonth billingPeriod);

    List<Bill> findAllByConsumerIdOrderByBillingPeriodDesc(Long consumerId);

    Optional<Bill> findByIdAndConsumerId(Long id, Long consumerId);

    List<Bill> findByConsumerIdOrderByBillingPeriodDesc(Long consumerId);

}
