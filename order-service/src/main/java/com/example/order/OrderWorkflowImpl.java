package com.example.order;

import com.example.shared.InventoryActivities;
import com.example.shared.OrderWorkflow;
import com.example.shared.PaymentActivities;
import io.temporal.activity.ActivityOptions;
import io.temporal.common.RetryOptions;
import io.temporal.workflow.Saga;
import io.temporal.workflow.Workflow;

import java.time.Duration;


public class OrderWorkflowImpl implements OrderWorkflow {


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
    public void placeOrder(String orderId) {
        Saga saga = new Saga(new Saga.Options.Builder().setParallelCompensation(false).build());
        try {

  /*          // تعریف child workflow
            RollbackOrderWorkflow rollbackWorkflow = Workflow.newChildWorkflowStub(
                    RollbackOrderWorkflow.class,
                    ChildWorkflowOptions.newBuilder()
                            .setWorkflowId("rollback-" + orderId)
                            .setTaskQueue("ORDER_TASK_QUEUE")
                            .build()
            );

            // ۵ دقیقه صبر کن
            Workflow.sleep(Duration.ofMinutes(5));

            // بعد از ۵ دقیقه rollback شروع بشه
            rollbackWorkflow.rollbackOrder(orderId);*/



            inventory.reserveInventory(orderId);
            saga.addCompensation(inventory::cancelInventory, orderId);

            payment.chargeCustomer(orderId);
            saga.addCompensation(payment::refundCustomer, orderId);


        } catch (Exception e) {
            saga.compensate();
            throw e;
        }
    }
}
