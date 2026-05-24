package springboot.demo_ss07.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import springboot.demo_ss07.entity.Product;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findBySku(String sku);

    @Modifying
    @Query("UPDATE Product p SET p.quantity = p.quantity + :amount WHERE p.sku = :sku")
    int updateStock(@Param("sku") String sku, @Param("amount") int amount);

    @Modifying
    @Query("UPDATE Product p SET p.quantity = p.quantity - :amount WHERE p.sku = :sku AND p.quantity >= :amount")
    int decreaseStock(@Param("sku") String sku, @Param("amount") int amount);
}
