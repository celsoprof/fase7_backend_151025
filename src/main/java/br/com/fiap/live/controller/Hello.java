package br.com.fiap.live.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/hello")
public class Hello {

    @GetMapping
    public String dizerOi(){
        return "Olá pessoal da FIAP!!";
    }

    @GetMapping("/hello")
    public String sayHello(){
        return "Hello FIAP guys!!";
    }

}
