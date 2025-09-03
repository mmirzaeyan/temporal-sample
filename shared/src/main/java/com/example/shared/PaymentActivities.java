package com.example.shared;

import io.temporal.activity.ActivityInterface;
import io.temporal.activity.ActivityMethod;

@ActivityInterface
public interface PaymentActivities {

    @ActivityMethod(name = "chargeCustomer")
    void chargeCustomer(String orderId);

    @ActivityMethod(name = "refundCustomer")
    void refundCustomer(String orderId);
}
