//package com.SplitPower.split_power.entity;
//
//import jakarta.persistence.*;
//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//
//import java.util.Set;
//
//@Entity
//@Data
//@AllArgsConstructor
//@NoArgsConstructor
//public class ConsumerCard {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @OneToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "consumer_id", nullable = false)
//    private Consumer consumer;
//
////    @OneToMany
////    @JoinColumn(name = "bill_id", nullable = false)
////    private Set<Bill> bill;
//
//    @OneToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "calculation_id", nullable = false)
//    private Calculation calculation;
//
//    @OneToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "consumerDetails_id", nullable = false)
//    private ConsumerDetails consumerDetails;
//}
//

//NO NEED