package com.SplitPower.split_power.controller;

import com.SplitPower.split_power.dtos.BillResponse;
import com.SplitPower.split_power.dtos.GenerateBillRequest;
import com.SplitPower.split_power.service.IBillService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/bill")
public class BillController {

    private final IBillService billService;

    @PostMapping("/{consumerId}")
    public ResponseEntity<BillResponse> generateBill(
            @PathVariable Long consumerId, @Valid @RequestBody GenerateBillRequest request) {

        BillResponse response = billService.generateBill(consumerId, request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{consumerId}")
    public ResponseEntity<List<BillResponse>> getBillsByConsumerId(@PathVariable Long consumerId) {

        return ResponseEntity.ok(billService.getBillsByConsumerId(consumerId));
    }

    @GetMapping("/{consumerid}/{billid}")
    public ResponseEntity<BillResponse> getBillById(@PathVariable Long consumerid, @PathVariable Long billid) {
        return ResponseEntity.ok(billService.getBillById(consumerid, billid));
    }

    @DeleteMapping("/{consumerId}/{billId}")
    public ResponseEntity<Void> deleteBill(@PathVariable Long consumerId,@PathVariable Long billId) {
        billService.deleteBill(consumerId, billId);
        return ResponseEntity.noContent().build();
    }
}
