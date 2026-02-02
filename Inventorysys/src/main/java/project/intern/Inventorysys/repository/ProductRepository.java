package project.intern.Inventorysys.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import project.intern.Inventorysys.models.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {}

