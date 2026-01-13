package com.login.sistemaLogin.controler;

import com.login.sistemaLogin.DTO.UserDto;
import com.login.sistemaLogin.entity.User;
import com.login.sistemaLogin.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @RequestMapping("/addUser")
    @PostMapping
    public ResponseEntity<String> addUser(@RequestBody UserDto userDto){

        User user = userService.addUser(
                userDto.getNome(),
                userDto.getEmail(),
                userDto.getSenha()
        );

        if (user == null){
            return ResponseEntity.status(499).body("Email já cadastrado");
        }

        return ResponseEntity.ok("Email Cadastrado com sucesso");


    }

}
