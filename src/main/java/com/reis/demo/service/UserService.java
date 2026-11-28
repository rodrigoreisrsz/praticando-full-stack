package com.reis.demo.service;

import com.reis.demo.dto.request.UserLoginRequest;
import com.reis.demo.dto.request.UserRequest;
import com.reis.demo.dto.response.UserResponse;
import com.reis.demo.entities.User;
import com.reis.demo.repository.UserRepository;
import com.reis.demo.security.UserJWT;
import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import jakarta.validation.Valid;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;
    private PasswordEncoder passwordEncoder;
    private AuthenticationManager authenticationManager;
    private final TokenService tokenService;


    public UserService(UserRepository repository, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager,  TokenService tokenService) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.tokenService = tokenService;

    }

    public UserResponse cadastrar(@Valid UserRequest user){

        String name = user.getName();
        String password = passwordEncoder.encode(user.getPassword());
        String email =  user.getEmail();

        User usuario = new User(name, password, email);
        User usuarioCreate = repository.save(usuario);
        String jwtToken = tokenService.generateToken(usuarioCreate);
        return new UserResponse(usuarioCreate, jwtToken);

    }
    public UserResponse login (@Valid UserLoginRequest user) {
        try {
            UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(user.getEmail(), user.getPassword());
            Authentication authentication = authenticationManager.authenticate(token);

            User userLogin = (User) authentication.getPrincipal();
            String jwt = tokenService.generateToken(userLogin);


            return new UserResponse(userLogin, jwt);
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Erro aqui");
        }
        return null;
    }

    }
