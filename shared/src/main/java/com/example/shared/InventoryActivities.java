package com.example.shared;

import io.temporal.activity.ActivityInterface;
import io.temporal.activity.ActivityMethod;

@ActivityInterface
public interface InventoryActivities {

    @ActivityMethod(name = "reserveInventory")
    void reserveInventory(String orderId);

    @ActivityMethod(name = "cancelInventory")
    void cancelInventory(String orderId);
}
