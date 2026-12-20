package com.api.docker.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class MensagemController {

    @GetMapping("/mensagem")
    public Map<String, String> mensagem() {
        return Map.of("mensagem", "API executando com sucesso!");
    }
}