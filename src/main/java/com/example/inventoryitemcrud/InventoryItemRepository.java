package com.example.inventoryitemcrud;

import com.example.inventoryitemcrud.InventoryItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryItemRepository extends JpaRepository<InventoryItem, Long> {
}
