package org.example.ex4;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository repository;

    public ProductController(ProductRepository repository) {
        this.repository = repository;
    }

    // List all products
    @GetMapping
    public List<Product> list() {
        return repository.findAll();
    }

    // Get one
    @GetMapping("/{id}")
    public ResponseEntity<Product> getOne(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Create new product
    @PostMapping
    public ResponseEntity<Product> create(@RequestBody Product p) {
        if (p.getName() == null || p.getPrice() == null) {
            return ResponseEntity.badRequest().build();
        }
        Product saved = repository.save(new Product(p.getName(), p.getPrice()));
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // PUT - full update: client must provide name and price. If missing -> 400. If id not found -> 404.
    @PutMapping("/{id}")
    public ResponseEntity<Product> replace(@PathVariable Long id, @RequestBody Product p) {
        if (p.getName() == null || p.getPrice() == null) {
            return ResponseEntity.badRequest().build();
        }
        Optional<Product> existing = repository.findById(id);
        if (existing.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Product prod = existing.get();
        prod.setName(p.getName());
        prod.setPrice(p.getPrice());
        repository.save(prod);
        return ResponseEntity.ok(prod);
    }

    // PATCH - partial update: client can send {"price":12000} or {"name":"..."}
    @PatchMapping("/{id}")
    public ResponseEntity<Product> update(@PathVariable Long id, @RequestBody Map<String, Object> updates) {
        Optional<Product> existing = repository.findById(id);
        if (existing.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Product prod = existing.get();
        if (updates.containsKey("name")) {
            Object nameVal = updates.get("name");
            if (nameVal == null) {
                prod.setName(null);
            } else {
                prod.setName(nameVal.toString());
            }
        }
        if (updates.containsKey("price")) {
            Object priceVal = updates.get("price");
            if (priceVal == null) {
                prod.setPrice(null);
            } else if (priceVal instanceof Number) {
                prod.setPrice(((Number) priceVal).longValue());
            } else {
                try {
                    prod.setPrice(Long.parseLong(priceVal.toString()));
                } catch (NumberFormatException e) {
                    return ResponseEntity.badRequest().build();
                }
            }
        }
        repository.save(prod);
        return ResponseEntity.ok(prod);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        Optional<Product> existing = repository.findById(id);
        if (existing.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

