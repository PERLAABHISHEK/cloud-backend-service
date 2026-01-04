package com.example.backend.service;
import com.example.backend.model.Item;
import com.example.backend.repository.ItemRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class ItemService {
private final ItemRepository repo;
public ItemService(ItemRepository repo) {
this.repo = repo;
}
public Item create(Item item) {
return repo.save(item);
}
public List<Item> getAll() {
return repo.findAll();
}
}