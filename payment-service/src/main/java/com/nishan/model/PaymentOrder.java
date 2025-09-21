package com.nishan.model;

import com.nishan.domain.PaymentMethod;
import com.nishan.domain.PaymentOrderStatus;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class PaymentOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false)
    private Long amount;

    @Column(nullable = false)
    private PaymentOrderStatus paymentOrderStatus = PaymentOrderStatus.PENDING;

    @Column(nullable = false)
    private PaymentMethod paymentMethod;

    private String PaymentLinkId;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false)
    private Long salonId;
}
