package com.example.serverforshop.repository;

import com.example.serverforshop.domen.entities.Category;
import com.example.serverforshop.domen.entities.Product;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    @Query(nativeQuery = true, value = "SELECT p FROM products p WHERE p.price = :price")
    public List<Product> findAllByPrice(@Param("price") Integer price);

    @Query(nativeQuery = true, value = "SELECT p FROM products p WHERE p.category_id = :category")
    public List<Product> findAllByCategory(@Param("category") Category category);

//    @Query(value = "UPDATE products SET category_id = NULL WHERE category_id = :category")
    @Modifying
    @Transactional
    @Query(value = "UPDATE Product p SET p.category = NULL WHERE p.category = :category")
    int setCategoryByCategory(@Param("category") Category category);

    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "DELETE FROM order_item WHERE product_id = :productId")
    int deleteLinks(@Param("productId") Long productId);
}