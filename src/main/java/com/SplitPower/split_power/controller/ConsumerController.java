package com.SplitPower.split_power.controller;

import com.SplitPower.split_power.dtos.ConsumerDetailsRequest;
import com.SplitPower.split_power.dtos.ConsumerResponse;
import com.SplitPower.split_power.dtos.CreateConsumerAndDetailsRequest;
import com.SplitPower.split_power.service.IConsumerService;
import com.SplitPower.split_power.service.impl.ConsumerServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/consumer")
public class ConsumerController {
    private final IConsumerService consumerService;

    @PostMapping
    public ResponseEntity<ConsumerResponse> createConsumer(
            @Valid @RequestBody CreateConsumerAndDetailsRequest request) {

        ConsumerResponse createdResponse = consumerService.createConsumer(
                request.consumerReq(), request.detailsReq());

        return ResponseEntity.status(HttpStatus.CREATED).body(createdResponse);
    }

    @PutMapping("/{consumerId}")
    public ResponseEntity<ConsumerResponse> updateConsumer(@PathVariable Long consumerId,
                                                           @Valid @RequestBody ConsumerDetailsRequest request) {
        return ResponseEntity.ok(consumerService.updateConsumerDetails(consumerId, request));
    }

    @GetMapping("/{consumerId}")
    public ResponseEntity<ConsumerResponse> getConsumerById(@PathVariable Long consumerId) {
        return ResponseEntity.ok(consumerService.getConsumerById(consumerId));
    }

    @GetMapping
    public ResponseEntity<List<ConsumerResponse>> getAllConsumer() {
        return ResponseEntity.ok(consumerService.getAllConsumers());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteConsumer(@PathVariable Long id) {
        consumerService.deleteConsumerById(id);
        return ResponseEntity.noContent().build();
    }
}
