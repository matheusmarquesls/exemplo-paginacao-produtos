package sptech.school.store.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sptech.school.store.entity.Product;

public interface ProductRepository  extends JpaRepository<Product, Long> {
}
