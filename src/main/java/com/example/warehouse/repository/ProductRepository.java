package com.example.warehouse.repository;

import com.example.warehouse.entity.Product;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    boolean existsByArticleIgnoreCase(String article);

    boolean existsByArticleIgnoreCaseAndIdNot(String article, Long id);

    Optional<Product> findByArticleIgnoreCase(String article);

    @EntityGraph(attributePaths = "category")
    List<Product> findAllByOrderByNameAsc();

    @EntityGraph(attributePaths = "category")
    List<Product> findByActiveTrueOrderByNameAsc();

    @EntityGraph(attributePaths = "category")
    @Query("select p from Product p where p.id = :id")
    Optional<Product> findWithCategoryById(@Param("id") Long id);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select p from Product p join fetch p.category where p.id = :id")
    Optional<Product> findByIdForUpdate(@Param("id") Long id);

    @Query("""
            select p from Product p
            join fetch p.category c
            where p.active = true
              and (:categoryId is null or c.id = :categoryId)
              and (:pattern is null
                   or lower(p.name) like :pattern
                   or lower(p.article) like :pattern
                   or lower(c.name) like :pattern)
              and (:availability = 'ALL'
                   or (:availability = 'IN_STOCK' and p.quantity > 0)
                   or (:availability = 'OUT_OF_STOCK' and p.quantity = 0))
            order by lower(p.name), p.id
            """)
    List<Product> search(@Param("pattern") String pattern,
                         @Param("categoryId") Long categoryId,
                         @Param("availability") String availability);
}
