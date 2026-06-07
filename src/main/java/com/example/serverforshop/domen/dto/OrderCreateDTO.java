package com.example.serverforshop.domen.dto;

import lombok.Data;

import java.util.List;

@Data
public class OrderCreateDTO {
    private long number;
    private List<Long> list_products_id;
}
