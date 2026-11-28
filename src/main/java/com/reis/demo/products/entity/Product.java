package com.reis.demo.products.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Setter
@Getter
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private double tamanho;
    private BigDecimal preco;
    private String color;
    private String marca;
    private String categoria;


    public Product(){}

    public Product(String nome, double tamanho, BigDecimal preco, String color, String marca, String categoria) {
        this.nome = nome;
        this.tamanho = tamanho;
        this.preco = preco;
        this.color = color;
        this.marca = marca;
        this.categoria = categoria;
    }
}
