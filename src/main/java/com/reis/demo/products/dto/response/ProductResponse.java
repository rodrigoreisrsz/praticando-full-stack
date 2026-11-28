package com.reis.demo.products.dto.response;

import java.math.BigDecimal;

public class ProductResponse {

    private String nome;
    private double tamanho;
    private BigDecimal preco;
    private String color;
    private String marca;
    private String categoria;

    public ProductResponse(String nome, double tamanho, BigDecimal preco, String color, String marca, String categoria) {
        this.nome = nome;
        this.tamanho = tamanho;
        this.preco = preco;
        this.color = color;
        this.marca = marca;
        this.categoria = categoria;
    }
}
