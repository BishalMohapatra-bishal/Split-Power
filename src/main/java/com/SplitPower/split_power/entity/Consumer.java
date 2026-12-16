package com.SplitPower.split_power.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Consumer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String consumerName;

    // Current active settings shown on the card & edited via "Edit" button
    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "consumer_details_id", nullable = false)
    private ConsumerDetails consumerDetails;

    // All historical bills shown under "Previous Months' Bills"
    @OneToMany(mappedBy = "consumer", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("billingPeriod DESC")
    private List<Bill> bills = new ArrayList<>();

    public void addBill(Bill bill) {
        bills.add(bill);
        bill.setConsumer(this);
    }
}
