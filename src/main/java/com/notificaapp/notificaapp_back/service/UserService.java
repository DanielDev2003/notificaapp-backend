package com.notificaapp.notificaapp_back.service;

import com.notificaapp.notificaapp_back.exceptions.ResourceNotFoundException;
import com.notificaapp.notificaapp_back.model.entity.User;
import com.notificaapp.notificaapp_back.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;

    public List<User> findAll(){
        return  userRepository.findAll();
    }

    public User findById(Long id){
        return userRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("User not found"));
    }

    public void deleteById(Long id){

        if(!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("User not found");
        }

        userRepository.deleteById(id);
    }

}
