package com.example.minha_api;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
@RequestMapping("/sensor")

public class SensorController {
    private static List <String> dados = new ArrayList<>();

    @PostMapping("/dados")

    public String receberDados(@RequestBody String dado) {
        dados.add(dado);
        
        System.out.print("Dados recebidos: "+dados);
        
        return "Dados recebido com sucesso";
    }

    @GetMapping("/dados")
    public List<String> listarDados() {
        return dados;
    }    
}
