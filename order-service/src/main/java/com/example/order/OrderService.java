package com.example.order;

import com.example.shared.OrderWorkflow;
import com.example.shared.RollbackOrderWorkflow;
import io.temporal.client.WorkflowClient;
import io.temporal.client.WorkflowOptions;
import io.temporal.client.WorkflowStub;
import io.temporal.common.RetryOptions;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private final WorkflowClient client;

    public OrderService(WorkflowClient client) {
        this.client = client;
    }

    public void startOrder(String orderId) {
        OrderWorkflow workflow = client.newWorkflowStub(
                OrderWorkflow.class,
                WorkflowOptions.newBuilder()
                        .setTaskQueue("ORDER_TASK_QUEUE")
                        .setWorkflowId("order-" + orderId)
                        .build()
        );

        workflow.placeOrder(orderId);


        throw new RuntimeException();
      /*  RollbackOrderWorkflow rollbackWorkflow = client.newWorkflowStub(
                RollbackOrderWorkflow.class,
                WorkflowOptions.newBuilder()
                        .setTaskQueue("ORDER_TASK_QUEUE")
                        .setWorkflowId("order-" + orderId)
                        .build()
        );

        rollbackWorkflow.rollbackOrder(orderId);*/
    }
}
