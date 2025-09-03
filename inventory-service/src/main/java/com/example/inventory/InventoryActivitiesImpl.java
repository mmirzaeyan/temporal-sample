package com.example.inventory;

import com.example.shared.InventoryActivities;
import io.temporal.spring.boot.ActivityImpl;
import org.springframework.stereotype.Component;

@Component
public class InventoryActivitiesImpl implements InventoryActivities {
    @Override
    public void reserveInventory(String orderId) {
        System.out.println("✅ Inventory reserved for " + orderId);
    }

    @Override
    public void cancelInventory(String orderId) {
        System.out.println("↩️ Inventory canceled for " + orderId);
    }
}
