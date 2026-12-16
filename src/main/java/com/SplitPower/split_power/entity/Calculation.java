//package com.SplitPower.split_power.entity;
//
//import jakarta.persistence.*;
//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//
//import java.math.BigDecimal;
//import java.time.YearMonth;
//
//@Entity
//@Data
//@AllArgsConstructor
//@NoArgsConstructor
//public class Calculation {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @Column(nullable = false)
//    private YearMonth monthYear;
//
//    @Column(nullable = false, precision = 10, scale = 2)
//    private BigDecimal prevMonthUnit = BigDecimal.ZERO;
//
//    @Column(nullable = false, precision = 10, scale = 2)
//    private BigDecimal currentMonthUnits = BigDecimal.ZERO;
//
//    @Column(nullable = false, precision = 10, scale = 2)
//    private BigDecimal totalUnitsConsumed = BigDecimal.ZERO;
//}
//  NO NEED