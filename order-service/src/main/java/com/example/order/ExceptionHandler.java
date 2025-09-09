package com.example.order;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ControllerAdvice;

@ControllerAdvice
public class ExceptionHandler {

    @Autowired
    private ManageWorkFlowRollback manageWorkFlowRollback;

    @org.springframework.web.bind.annotation.ExceptionHandler(Exception.class)
    public void handleException(Exception ex) {
        manageWorkFlowRollback.workflowChecking("12");
    }
}
