package com.SplitPower.split_power.service.impl;

import com.SplitPower.split_power.dtos.BillResponse;
import com.SplitPower.split_power.dtos.GenerateBillRequest;
import com.SplitPower.split_power.service.IBillService;

import java.util.List;

public class BillServiceImpl implements IBillService {
    @Override
    public BillResponse generateBill(Long consumerId, GenerateBillRequest request) {
        return null;
    }

    @Override
    public List<BillResponse> getBillsByConsumerId(Long consumerId) {
        return List.of();
    }

    @Override
    public BillResponse getBillById(Long consumerId, Long billId) {
        return null;
    }

    @Override
    public void deleteBill(Long consumerId, Long billId) {

    }
}
