package com.nishan.service;

import com.nishan.domain.PaymentMethod;
import com.nishan.dto.PaymentLinkResponseDTO;
import com.nishan.model.PaymentOrder;
import com.razorpay.PaymentLink;
import org.springframework.stereotype.Service;

@Service
public interface PaymentService {
    PaymentLinkResponseDTO createOrder(UserDTO user, BookingDTO booking, PaymentMethod paymentMethod);

    PaymentOrder getPaymentOrderById(Long id);

    PaymentOrder getPaymentOrderByPaymentId(String paymentId);

    PaymentLink createRazorpayPaymentLink(UserDTO user,
                                          Long amount,
                                          Long orderId);

    String createStripePaymentLink(UserDTO user,
                                   Long amount,
                                   Long orderId);

}
