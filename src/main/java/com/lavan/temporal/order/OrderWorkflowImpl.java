package com.lavan.temporal.order;

import io.temporal.activity.ActivityOptions;
import io.temporal.common.RetryOptions;
import io.temporal.workflow.Workflow;

import java.time.Duration;

public class OrderWorkflowImpl implements OrderWorkflow {

    private String paymentStatus = "PENDING";

    private final OrderActivities activities = Workflow.newActivityStub(
            OrderActivities.class,
            ActivityOptions.newBuilder()
                    .setStartToCloseTimeout(Duration.ofSeconds(10))
                    .setRetryOptions(RetryOptions.newBuilder()
                            .setInitialInterval(Duration.ofSeconds(1))
                            .setMaximumAttempts(3)
                            .build())
                    .build()
    );

    @Override
    public String processOrder(String orderId, double amount) {
        Workflow.getLogger(OrderWorkflowImpl.class).info("Start processOrder orderId={} amount={}", orderId, amount);

        activities.reserveInventory(orderId);
        activities.chargePayment(orderId, amount);

        // Wait for an external system to signal APPROVED/DECLINED
        Workflow.await(() -> !"PENDING".equals(paymentStatus));

        if ("APPROVED".equalsIgnoreCase(paymentStatus)) {
            activities.shipOrder(orderId);
            return "COMPLETED";
        } else {
            activities.refundPayment(orderId, amount);
            return "CANCELLED";
        }
    }

    @Override
    public void updatePaymentStatus(String status) {
        Workflow.getLogger(OrderWorkflowImpl.class).info("Payment status signal: {}", status);
        this.paymentStatus = status;
    }
}
