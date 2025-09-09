package com.example.order;

import com.example.shared.RollbackOrderWorkflow;
import io.temporal.api.enums.v1.WorkflowExecutionStatus;
import io.temporal.api.workflow.v1.WorkflowExecutionInfo;
import io.temporal.api.workflowservice.v1.DescribeWorkflowExecutionRequest;
import io.temporal.api.workflowservice.v1.DescribeWorkflowExecutionResponse;
import io.temporal.client.WorkflowClient;
import io.temporal.client.WorkflowOptions;
import io.temporal.serviceclient.WorkflowServiceStubs;
import org.springframework.stereotype.Component;

@Component
public class ManageWorkFlowRollback {

    private final WorkflowServiceStubs service;
    private final WorkflowClient workflowClient;

    public ManageWorkFlowRollback(WorkflowServiceStubs service, WorkflowClient workflowClient) {
        this.service = service;
        this.workflowClient = workflowClient;
    }

    public void workflowChecking(String modelId) {

        String workflowId = modelId;

        // توصیف workflow
        DescribeWorkflowExecutionRequest request = DescribeWorkflowExecutionRequest.newBuilder()
                .setNamespace("default")
                .setExecution(io.temporal.api.common.v1.WorkflowExecution.newBuilder()
                        .setWorkflowId("order-" + modelId)
                        .build())
                .build();

        DescribeWorkflowExecutionResponse response =
                service.blockingStub().describeWorkflowExecution(request);

        WorkflowExecutionInfo info = response.getWorkflowExecutionInfo();
        WorkflowExecutionStatus status = info.getStatus();

        if (status == WorkflowExecutionStatus.WORKFLOW_EXECUTION_STATUS_COMPLETED) {
            RollbackOrderWorkflow rollbackWorkflow = workflowClient.newWorkflowStub(
                    RollbackOrderWorkflow.class,
                    WorkflowOptions.newBuilder()
                            .setTaskQueue("ORDER_TASK_QUEUE")
                            .setWorkflowId("order-" + modelId)
                            .build()
            );

            rollbackWorkflow.rollbackOrder(modelId);
        } else {
            System.out.println("Workflow status: " + status.name());
        }


    }
}
