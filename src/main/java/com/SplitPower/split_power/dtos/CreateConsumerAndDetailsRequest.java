package com.SplitPower.split_power.dtos;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public record CreateConsumerAndDetailsRequest(

        @NotNull
        @Valid
        CreateConsumerRequest consumerReq,

        @NotNull
        @Valid
        ConsumerDetailsRequest detailsReq
) {


}
