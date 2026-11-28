package com.reis.demo.controller;

import com.reis.demo.dto.request.UserLoginRequest;
import com.reis.demo.dto.request.UserRequest;
import com.reis.demo.dto.response.UserResponse;
import com.reis.demo.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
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
        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<UserResponse>login(@RequestBody @Valid UserLoginRequest userLoginRequest) {
        UserResponse response = service.login(userLoginRequest);
        return ResponseEntity.ok(response);
    }

}



