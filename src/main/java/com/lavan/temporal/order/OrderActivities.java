package com.lavan.temporal.order;

import io.temporal.activity.ActivityInterface;
import io.temporal.activity.ActivityMethod;

@ActivityInterface
public interface OrderActivities {

    @ActivityMethod
    void reserveInventory(String orderId);

    @ActivityMethod
    void chargePayment(String orderId, double amount);

    @ActivityMethod
    void shipOrder(String orderId);

    @ActivityMethod
    void refundPayment(String orderId, double amount);
}
