package elkhayatireda.inventoryservice.repository;

import elkhayatireda.inventoryservice.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, String> {}
