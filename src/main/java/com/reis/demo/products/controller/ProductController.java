package com.reis.demo.products.controller;


import com.reis.demo.products.dto.request.ProductRequest;
import com.reis.demo.products.dto.response.ProductResponse;
import com.reis.demo.products.entity.Product;
import com.reis.demo.products.service.ProductService;
import com.reis.demo.user.security.UserJWT;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProductController {
    @Autowired
    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }
    @GetMapping
    public List<Product> listAll(@AuthenticationPrincipal UserJWT userAuthenticated){
        return service.listAll(userAuthenticated.getUser());
    }

    @PostMapping
    public ResponseEntity<Product> create(
            @RequestBody @Valid ProductRequest productRequest,
            @AuthenticationPrincipal UserJWT userAuthenticated) {
        Product response = service.create(
                userAuthenticated.getUser(),
                productRequest

        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
