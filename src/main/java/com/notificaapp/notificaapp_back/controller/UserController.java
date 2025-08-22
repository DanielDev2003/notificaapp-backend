package com.notificaapp.notificaapp_back.controller;

import com.notificaapp.notificaapp_back.model.entity.User;
import com.notificaapp.notificaapp_back.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    UserService userService;

    @GetMapping
    public ResponseEntity<List<User>> findAll(){
        return ResponseEntity.ok(userService.findAll());
    }

    @GetMapping("{id}")
    public ResponseEntity<User> findById(@PathVariable @Valid Long id){
        User user = userService.findById(id);

        return ResponseEntity.ok(user);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<?> deleteById(@PathVariable @Valid Long id){
        userService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
