package com.SplitPower.split_power.repository;

import com.SplitPower.split_power.entity.Consumer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ConsumerRepository extends JpaRepository<Consumer, Long> {

    boolean existsByConsumerNameIgnoreCase(String consumerName);

    Optional<Consumer> findByConsumerNameIgnoreCase(String consumerName);
}
