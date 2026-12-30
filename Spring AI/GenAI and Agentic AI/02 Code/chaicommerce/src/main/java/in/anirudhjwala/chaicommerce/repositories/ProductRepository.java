package in.anirudhjwala.chaicommerce.repositories;

import in.anirudhjwala.chaicommerce.entities.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<ProductEntity, Long> {

    List<ProductEntity> findByTitle(String title);

    List<ProductEntity> findByQuantityAndPrice(Integer quantity, BigDecimal price);

    List<ProductEntity> findByQuantityGreaterThanAndPriceLessThan(Integer quantity, BigDecimal price);

    List<ProductEntity> findByTitleLike(String title);

    Optional<ProductEntity> findByTitleAndPrice(String title, BigDecimal price);

    @Query("""
        SELECT p
        FROM ProductEntity p
        WHERE p.title = :title
        AND p.price = :price
    """)
    Optional<ProductEntity> findProduct(String title, BigDecimal price);

    // Sorting
    List<ProductEntity> findAllByOrderByPriceDesc();

}
