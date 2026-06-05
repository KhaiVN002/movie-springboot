package com.movieapp.backend_springboot.services.payment;

import com.movieapp.backend_springboot.dtos.internal.PaymentCreationRequest;
import com.movieapp.backend_springboot.dtos.internal.PaymentCallbackResult;
import com.movieapp.backend_springboot.dtos.internal.PaymentInitResult;

import java.util.Map;

public class MomoPaymentStrategy implements PaymentStrategy{
    @Override
    public PaymentInitResult processPayment(PaymentCreationRequest request) {
        return null;
    }

    @Override
    public PaymentCallbackResult handleCallback(Map<String, String> params) {
        return null;
    }

    @Override
    public Byte getId() {
        return 1;
    }

    @Override
    public String getName() {
        return "Momo";
    }
}
