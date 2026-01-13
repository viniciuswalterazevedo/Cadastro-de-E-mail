package com.login.sistemaLogin.service;

import com.login.sistemaLogin.entity.User;
import com.login.sistemaLogin.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User addUser(String nome, String email, String senha){

        if (userRepository.existsByEmail(email)){
            return null;
        }

        User user = new User();

        user.setNome(nome);
        user.setEmail(email);
        user.setSenha(senha);

        return userRepository.save(user);

    }

}
