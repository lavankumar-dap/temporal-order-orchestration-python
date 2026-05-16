package com.lavan.temporal.order;

import io.temporal.client.WorkflowClient;
import io.temporal.client.WorkflowOptions;
import io.temporal.serviceclient.WorkflowServiceStubs;

public class StarterApp {

    public static void main(String[] args) {
        WorkflowServiceStubs service = WorkflowServiceStubs.newLocalServiceStubs();
        WorkflowClient client = WorkflowClient.newInstance(service);

        String orderId = "ORD-" + System.currentTimeMillis();
        double amount = 120.50;

        OrderWorkflow workflow = client.newWorkflowStub(
                OrderWorkflow.class,
                WorkflowOptions.newBuilder()
                        .setTaskQueue(WorkerApp.TASK_QUEUE)
                        .setWorkflowId(orderId)
                        .build()
        );

        WorkflowClient.start(workflow::processOrder, orderId, amount);

        // Simulate external payment approval
        workflow.updatePaymentStatus("APPROVED");

        System.out.println("Started workflow " + orderId + " and signaled APPROVED");
    }
}
