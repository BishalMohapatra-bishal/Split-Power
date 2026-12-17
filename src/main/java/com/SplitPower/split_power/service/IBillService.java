package com.SplitPower.split_power.service;

import com.SplitPower.split_power.dtos.BillResponse;
import com.SplitPower.split_power.dtos.GenerateBillRequest;

import java.util.List;

public interface IBillService {

    BillResponse generateBill(Long consumerId, GenerateBillRequest request);

    List<BillResponse> getBillsByConsumerId(Long consumerId);

    BillResponse getBillById(Long consumerId, Long billId);

    void deleteBill(Long consumerId, Long billId);
}
