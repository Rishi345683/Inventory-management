package com.inventory.controller;

import com.inventory.model.CartItem;
import com.inventory.model.Item;
import com.inventory.repository.ItemRepository;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/cart")
public class CartController {

    private final ItemRepository itemRepository;
    private final List<CartItem> cart = new ArrayList<>();  // temporary in-memory cart

    public CartController(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    // Add an item to cart
    @PostMapping("/add")
    public String addToCart(@RequestParam Long itemId, @RequestParam int quantity) {
        Item item = itemRepository.findById(itemId).orElse(null);
        if (item == null) return "Item not found!";
        if (item.getQuantity() < quantity) return "Not enough stock!";

        // Reduce stock
        item.setQuantity(item.getQuantity() - quantity);
        itemRepository.save(item);

        // Add to cart
        CartItem cartItem = new CartItem(item.getId(), item.getName(), item.getPrice(), quantity);
        cart.add(cartItem);

        return "Added to cart successfully!";
    }

    // Get all cart items
    @GetMapping("/all")
    public List<CartItem> getCart() {
        return cart;
    }

    // Optional: Remove an item from cart
    @DeleteMapping("/remove")
    public String removeFromCart(@RequestParam Long itemId) {
        CartItem toRemove = null;
        for (CartItem ci : cart) {
            if (ci.getItemId().equals(itemId)) {
                toRemove = ci;
                break;
            }
        }
        if (toRemove != null) {
            // Add back quantity to stock
            Item item = itemRepository.findById(itemId).orElse(null);
            if (item != null) {
                item.setQuantity(item.getQuantity() + toRemove.getQuantity());
                itemRepository.save(item);
            }

            cart.remove(toRemove);
            return "Removed from cart successfully!";
        }
        return "Item not found in cart!";
    }
}

