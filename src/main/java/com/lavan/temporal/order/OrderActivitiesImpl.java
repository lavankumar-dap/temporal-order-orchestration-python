package com.lavan.temporal.order;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class OrderActivitiesImpl implements OrderActivities {
    private static final Logger log = LoggerFactory.getLogger(OrderActivitiesImpl.class);

    @Override
    public void reserveInventory(String orderId) {
        log.info("Reserving inventory for order {}", orderId);
    }

    @Override
    public void chargePayment(String orderId, double amount) {
        log.info("Charging payment for order {} amount {}", orderId, amount);
        // Simulate occasional failure to demonstrate retry behavior
        if (amount > 9999) {
            throw new RuntimeException("Simulated payment gateway failure (amount too large)");
        }
    }

    @Override
    public void shipOrder(String orderId) {
        log.info("Shipping order {}", orderId);
    }

    @Override
    public void refundPayment(String orderId, double amount) {
        log.info("Refunding payment for order {} amount {}", orderId, amount);
    }
}
