package com.reis.demo.products.dto.request;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ProductRequest {

    private String nome;
    private double tamanho;
    private BigDecimal preco;
    private String color;
    private String marca;
    private String categoria;
}
