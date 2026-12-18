package com.SplitPower.split_power.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateConsumerRequest(

    @NotBlank(message = "name cannot be blank")
    @Size(min = 5, max = 50, message = "The name mist be in between 20 to 50")
    String consumerName
) {
}
