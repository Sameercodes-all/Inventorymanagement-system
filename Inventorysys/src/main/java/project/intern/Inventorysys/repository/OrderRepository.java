package project.intern.Inventorysys.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import project.intern.Inventorysys.models.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {}
