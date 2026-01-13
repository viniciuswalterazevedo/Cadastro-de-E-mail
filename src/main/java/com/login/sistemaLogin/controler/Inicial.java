package com.login.sistemaLogin.controler;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class Inicial {

    @GetMapping
    public String inicial(){
        return "Bem-Vindo | Dev por Vinicius Walter";
    }

}
