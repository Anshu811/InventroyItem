package com.example.inventoryitemcrud;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/items")
public class InventoryItemController {

    private final InventoryItemRepository repository;

    // Constructor Injection
    public InventoryItemController(InventoryItemRepository repository) {
        this.repository = repository;
    }

    // 👉 GET all items
    @GetMapping
    public List<InventoryItem> getAllItems() {
        return repository.findAll();
    }

    // 👉 GET item by id
    @GetMapping("/{id}")
    public InventoryItem getItemById(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    // 👉 POST - add new item
    @PostMapping
    public InventoryItem addItem(@RequestBody InventoryItem item) {
        return repository.save(item);
    }

    // 👉 PUT - update item
    @PutMapping("/{id}")
    public InventoryItem updateItem(@PathVariable Long id,
                                    @RequestBody InventoryItem updatedItem) {

        return repository.findById(id).map(item -> {
            item.setItemName(updatedItem.getItemName());
            item.setQuantity(updatedItem.getQuantity());
            return repository.save(item);
        }).orElse(null);
    }

    // 👉 DELETE item
    @DeleteMapping("/{id}")
    public String deleteItem(@PathVariable Long id) {
        repository.deleteById(id);
        return "Item deleted successfully";
    }
}
