package org.example.ex3.Repository;

import org.example.ex3.enitity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}