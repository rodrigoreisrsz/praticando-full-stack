package com.reis.demo.user.service;

import com.reis.demo.user.dto.request.UserLoginRequest;
import com.reis.demo.user.dto.request.UserRequest;
import com.reis.demo.user.dto.response.UserResponse;
import com.reis.demo.user.entities.User;
import com.reis.demo.user.repository.UserRepository;
import com.reis.demo.user.security.UserJWT;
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
        String emailFormatado = user.getEmail().trim().toLowerCase();

        if(repository.existsByEmail(emailFormatado)){
            throw new IllegalArgumentException("Este e-mail já está sendo usado.");
        }



        String name = user.getName();
        String password = passwordEncoder.encode(user.getPassword());
        User usuario = new User(name, password, emailFormatado);
        User usuarioCreate = repository.save(usuario);
        String jwtToken = tokenService.generateToken(usuarioCreate);
        return new UserResponse(usuarioCreate, jwtToken);

    }
    public UserResponse login (@Valid UserLoginRequest user) {

            UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(user.getEmail(), user.getPassword());
            Authentication authentication = authenticationManager.authenticate(token);

            User userLogin = (User) authentication.getPrincipal();
        String jwt = null;
        if (userLogin != null) {
            jwt = tokenService.generateToken(userLogin);
        }


        return new UserResponse(userLogin, jwt);

    }

    }
