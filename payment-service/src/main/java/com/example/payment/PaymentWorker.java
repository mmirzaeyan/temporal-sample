package com.example.payment;

import io.temporal.client.WorkflowClient;
import io.temporal.worker.Worker;
import io.temporal.worker.WorkerFactory;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class PaymentWorker {

    private final WorkflowClient client;
    private final PaymentActivitiesImpl impl;

    public PaymentWorker(WorkflowClient client, PaymentActivitiesImpl impl) {
        this.client = client;
        this.impl = impl;
    }

    @PostConstruct
    public void start() {
        WorkerFactory factory = WorkerFactory.newInstance(client);
        Worker worker = factory.newWorker("PAYMENT_TASK_QUEUE");
        worker.registerActivitiesImplementations(impl);
        factory.start();
    }
}
