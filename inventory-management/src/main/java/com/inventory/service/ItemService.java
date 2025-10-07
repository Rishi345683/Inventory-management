package com.inventory.service;

import com.inventory.model.Item;
import com.inventory.repository.ItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ItemService {

    private final ItemRepository itemRepository;

    public ItemService(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    // Get all items
    public List<Item> getAllItems() {
        return itemRepository.findAll();
    }

    // Get item by ID
    public Optional<Item> getItemById(Long id) {
        return itemRepository.findById(id);
    }

    // Add or update item
    public Item saveItem(Item item) {
        return itemRepository.save(item);
    }

    // Delete item
    public void deleteItem(Long id) {
        itemRepository.deleteById(id);
    }
    public List<Item> saveAllItems(List<Item> items) {
        return itemRepository.saveAll(items);
    }
}
