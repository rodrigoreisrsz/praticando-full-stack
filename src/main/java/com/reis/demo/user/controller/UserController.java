package com.reis.demo.user.controller;

import com.reis.demo.user.dto.request.UserLoginRequest;
import com.reis.demo.user.dto.request.UserRequest;
import com.reis.demo.user.dto.response.UserResponse;
import com.reis.demo.user.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService service;

    @PostMapping("/cadastro")
    public ResponseEntity<UserResponse> cadastrar(@RequestBody @Valid UserRequest userCreate){
        UserResponse response = service.cadastrar(userCreate);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<UserResponse>login(@RequestBody @Valid UserLoginRequest userLoginRequest) {
        UserResponse response = service.login(userLoginRequest);
        return ResponseEntity.ok(response);
    }

}



