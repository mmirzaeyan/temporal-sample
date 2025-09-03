package com.example.payment;

import com.example.shared.PaymentActivities;
import io.temporal.spring.boot.ActivityImpl;
import org.springframework.stereotype.Component;

@Component
public class PaymentActivitiesImpl implements PaymentActivities {
    @Override
    public void chargeCustomer(String orderId) {
        System.out.println("Salaaaammmm");
        throw new UnsupportedOperationException("Not supported yet.");
        //System.out.println("💰 Customer charged for " + orderId);
    }

    @Override
    public void refundCustomer(String orderId) {
        System.out.println("↩️ Customer refunded for " + orderId);
    }
}
