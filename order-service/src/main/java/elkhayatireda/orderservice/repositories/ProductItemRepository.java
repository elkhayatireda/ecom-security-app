package elkhayatireda.orderservice.repositories;

import elkhayatireda.orderservice.entities.ProductItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductItemRepository extends JpaRepository<ProductItem, Long> {}
