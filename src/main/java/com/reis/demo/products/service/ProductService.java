package com.reis.demo.products.service;

import com.reis.demo.products.dto.request.ProductRequest;
import com.reis.demo.products.entity.Product;
import com.reis.demo.products.repository.ProductRepository;
import com.reis.demo.user.entities.User;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> listAll(User user){
        return repository.findAll();
    }
    public Product create(User user, @Valid ProductRequest productRequest){
         String nome = productRequest.getNome();
         double tamanho = productRequest.getTamanho();
         BigDecimal preco = productRequest.getPreco();
         String color = productRequest.getColor();
         String marca = productRequest.getMarca();
         String categoria = productRequest.getCategoria();

         Product product = new Product(nome, tamanho, preco, color, marca, categoria);
         Product productCreated = repository.save(product);
         return productCreated;
    }
}
