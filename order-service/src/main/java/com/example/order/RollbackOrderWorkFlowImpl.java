package com.example.order;


import com.example.shared.InventoryActivities;
import com.example.shared.PaymentActivities;
import com.example.shared.RollbackOrderWorkflow;
import io.temporal.activity.ActivityOptions;
import io.temporal.common.RetryOptions;
import io.temporal.workflow.Saga;
import io.temporal.workflow.Workflow;

import java.time.Duration;

public class RollbackOrderWorkFlowImpl implements RollbackOrderWorkflow {

    private final InventoryActivities inventory =
            Workflow.newActivityStub(InventoryActivities.class,
                    ActivityOptions.newBuilder()
                            .setTaskQueue("INVENTORY_TASK_QUEUE")
                            .setStartToCloseTimeout(Duration.ofSeconds(10))
                            .setRetryOptions(RetryOptions.newBuilder()
                                    .setMaximumAttempts(1)
                                    .build())
                            .build());

    private final PaymentActivities payment =
            Workflow.newActivityStub(PaymentActivities.class,
                    ActivityOptions.newBuilder()
                            .setTaskQueue("PAYMENT_TASK_QUEUE")
                            .setStartToCloseTimeout(Duration.ofSeconds(10))
                            .setRetryOptions(RetryOptions.newBuilder()
                                    .setMaximumAttempts(1)
                                    .setDoNotRetry(UnsupportedOperationException.class.getName())
                                    .build())
                            .build());

    @Override
    public void rollbackOrder(String orderId) {
        Saga saga = new Saga(new Saga.Options.Builder().setParallelCompensation(false).build());
        try {
            inventory.cancelInventory(orderId);
            payment.refundCustomer(orderId);
        } catch (Exception e) {
            saga.compensate();
            throw e;
        }
    }
}
