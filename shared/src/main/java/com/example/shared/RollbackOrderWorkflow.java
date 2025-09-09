package com.example.shared;

import io.temporal.workflow.WorkflowInterface;
import io.temporal.workflow.WorkflowMethod;

@WorkflowInterface
public interface RollbackOrderWorkflow {

    @WorkflowMethod
    void rollbackOrder(String orderId);
}
