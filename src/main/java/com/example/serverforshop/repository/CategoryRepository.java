package com.example.serverforshop.repository;

import com.example.serverforshop.domen.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {

}
