package com.inventory.controller;

import com.inventory.model.Item;
import com.inventory.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/items")
public class ItemController {

    @Autowired
    private ItemRepository itemRepository;

    private final String uploadDir = System.getProperty("user.dir") + "/uploads";

    // GET all items
    @GetMapping("/all")
    public List<Item> getAllItems() {
        return itemRepository.findAll();
    }

    // POST new item with image
    @PostMapping("/add")
    public Item addItem(@RequestParam String name,
                        @RequestParam double price,
                        @RequestParam int quantity,
                        @RequestParam("image") MultipartFile file) throws IOException {

        // Create uploads folder if it doesn't exist
        File folder = new File(uploadDir);
        if (!folder.exists()) folder.mkdir();

        // Save file
        String filePath = uploadDir + "/" + file.getOriginalFilename();
        file.transferTo(new File(filePath));

        // Save item with imageUrl
        Item item = new Item(name, price, quantity, "/uploads/" + file.getOriginalFilename());
        return itemRepository.save(item);
    }
}
