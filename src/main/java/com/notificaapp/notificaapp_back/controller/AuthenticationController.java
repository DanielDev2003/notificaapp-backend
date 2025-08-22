package com.notificaapp.notificaapp_back.controller;

import com.notificaapp.notificaapp_back.exceptions.InvalidCredentialsException;
import com.notificaapp.notificaapp_back.exceptions.UserAlreadyExistsException;
import com.notificaapp.notificaapp_back.infra.security.TokenService;
import com.notificaapp.notificaapp_back.model.dto.*;
import com.notificaapp.notificaapp_back.model.entity.User;
import com.notificaapp.notificaapp_back.model.enums.UserRole;
import com.notificaapp.notificaapp_back.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("auth")
public class AuthenticationController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TokenService tokenService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody @Valid AuthenticationDto data){
        try {

            UsernamePasswordAuthenticationToken usernamePassword = new UsernamePasswordAuthenticationToken(data.email(), data.password());
            Authentication auth = this.authenticationManager.authenticate(usernamePassword);

            User user = (User) auth.getPrincipal();
            var token = tokenService.generateToken(user);

            UserLoginDto userLoginDto = new UserLoginDto(user.getId(), user.getUsername(), user.getEmail(), user.getCity(), user.getRole());

            return  ResponseEntity.ok(new LoginResponseDto(token, userLoginDto));

        } catch (Exception e) {
            throw new InvalidCredentialsException("invalid email or passwords.");
        }

    }

    //EndPoint para registrar com qualquer role, apenas ADMIN pode utilizar esse endpoint
    @PostMapping("/register/prefecture")
    public ResponseEntity<RegisterResponseDto> register(@RequestBody @Valid RegisterDto data){

        if(this.userRepository.findByEmail(data.email()) != null) {
            throw new UserAlreadyExistsException("Email " + data.email() + " already in use.");
        }

        String encryptedPassword = new BCryptPasswordEncoder().encode(data.password());

        User newUser = new User(data.username(), encryptedPassword, data.email(), data.city(), data.role());
        RegisterResponseDto registerResponseDto = new RegisterResponseDto(data.email(), data.username(), data.city(), data.role());
        this.userRepository.save(newUser);

        return ResponseEntity.ok(registerResponseDto);
    }

    @PostMapping("/register/user")
    public ResponseEntity<RegisterResponseDto> registerUser(@RequestBody @Valid RegisterUserDto data){

        if(this.userRepository.findByEmail(data.email()) != null){
            throw new UserAlreadyExistsException("Email " + data.email() + " already in use.");
        }
        String encryptedPassword = new BCryptPasswordEncoder().encode(data.password());

        User newUser = new User(data.username(), encryptedPassword, data.email(), data.city(), UserRole.USER);
        RegisterResponseDto registerResponseDto = new RegisterResponseDto(data.email(), data.username(), data.city(), UserRole.USER);
        this.userRepository.save(newUser);

        return ResponseEntity.ok(registerResponseDto);
    }

}
