package com.example.inventory;

import io.temporal.client.WorkflowClient;
import io.temporal.worker.Worker;
import io.temporal.worker.WorkerFactory;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class InventoryWorker {

    private final WorkflowClient client;
    private final InventoryActivitiesImpl impl;

    public InventoryWorker(WorkflowClient client, InventoryActivitiesImpl impl) {
        this.client = client;
        this.impl = impl;
    }

    @PostConstruct
    public void start() {
        WorkerFactory factory = WorkerFactory.newInstance(client);
        Worker worker = factory.newWorker("INVENTORY_TASK_QUEUE");
        worker.registerActivitiesImplementations(impl);
        factory.start();
    }
}
