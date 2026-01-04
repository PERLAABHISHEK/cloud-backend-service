package com.example.backend.controller;
import com.example.backend.model.Item;
import com.example.backend.service.ItemService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/items")
public class ItemController {
private final ItemService service;
public ItemController(ItemService service) {
this.service = service;
}
@PostMapping
public Item create(@Valid @RequestBody Item item) {
return service.create(item);
}
@GetMapping
public List<Item> getAll() {
return service.getAll();
}
}