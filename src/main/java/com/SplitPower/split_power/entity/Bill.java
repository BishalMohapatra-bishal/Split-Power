package com.SplitPower.split_power.entity;

import com.SplitPower.split_power.mapper.YearMonthAttributeConverter;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.YearMonth;

@Entity
@Table(uniqueConstraints = {
        @UniqueConstraint(columnNames = {"consumer_id", "billing_period"})
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Bill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Convert(converter = YearMonthAttributeConverter.class)
    @Column(name = "billing_period", length = 7, nullable = false)
    private YearMonth billingPeriod;

    // Meter readings
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal prevMonthUnits;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal currentMonthUnits;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal unitsConsumed; // e.g., 50

    // charges for the time of calculation
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal meterRent;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal demandCharge;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal dutyPercentage;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal extraUnits;

    @Column(name = "energy_charge", nullable = false, precision = 10, scale = 2)
    private BigDecimal energyCharge;

    @Column(name = "duty_amount", nullable = false, precision = 10, scale = 2)
    private BigDecimal dutyAmount;

    // Final Total bill
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal totalAmount;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "consumer_id", nullable = false)
    private Consumer consumer;
}

