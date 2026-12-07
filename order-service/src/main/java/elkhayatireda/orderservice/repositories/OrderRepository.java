package elkhayatireda.orderservice.repositories;

import elkhayatireda.orderservice.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, String> {}
