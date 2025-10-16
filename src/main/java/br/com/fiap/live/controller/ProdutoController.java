package br.com.fiap.live.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/produtos")
public class ProdutoController {

    @GetMapping("/mouse")
    public String getProduto(){
        return "Mouse sem fio";
    }

    @GetMapping("/listarProdutos")
    public List<String> getListaProduto(){
        return List.of("Mouse sem fio", "Teclado", "Monitor");
    }

}
