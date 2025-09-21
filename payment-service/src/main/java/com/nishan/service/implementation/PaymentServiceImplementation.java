package com.nishan.service.implementation;

import com.nishan.domain.PaymentMethod;
import com.nishan.dto.PaymentLinkResponseDTO;
import com.nishan.model.PaymentOrder;
import com.nishan.service.PaymentService;
import com.razorpay.PaymentLink;

public class PaymentServiceImplementation implements PaymentService {

    @Override
    public PaymentLinkResponseDTO createOrder(UserDTO user, BookingDTO booking, PaymentMethod paymentMethod) {
        return null;
    }

    @Override
    public PaymentOrder getPaymentOrderById(Long id) {
        return null;
    }

    @Override
    public PaymentOrder getPaymentOrderByPaymentId(String paymentId) {
        return null;
    }

    @Override
    public PaymentLink createRazorpayPaymentLink(UserDTO user, Long amount, Long orderId) {
        return null;
    }

    @Override
    public String createStripePaymentLink(UserDTO user, Long amount, Long orderId) {
        return null;
    }
}
