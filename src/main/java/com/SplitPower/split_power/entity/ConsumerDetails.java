package com.SplitPower.split_power.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ConsumerDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal meterRentCharge = BigDecimal.ZERO;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal demandCharge = BigDecimal.ZERO;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal dutyPercentage = BigDecimal.ZERO; // e.g., 4.00 for 4%

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal extraFixedUnits = BigDecimal.ZERO; // e.g., 5.00 or -10.00
}
