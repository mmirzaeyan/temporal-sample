package com.example.order;

import io.temporal.client.WorkflowClient;
import io.temporal.worker.Worker;
import io.temporal.worker.WorkerFactory;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class OrderWorker {
    private final WorkflowClient client;

    public OrderWorker(WorkflowClient client) {
        this.client = client;
    }

    @PostConstruct
    public void start() {
        WorkerFactory factory = WorkerFactory.newInstance(client);
        Worker worker = factory.newWorker("ORDER_TASK_QUEUE");
        worker.registerWorkflowImplementationTypes(OrderWorkflowImpl.class);
        worker.registerWorkflowImplementationTypes(RollbackOrderWorkFlowImpl.class);
        factory.start();
    }
}
