package com.example.serverforshop.domen.dto;

import com.example.serverforshop.domen.entities.Category;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
public class ProductCreateDTO {
    private String name;
    private Integer price;
    private Integer amount;
    private Long category_id;
}
