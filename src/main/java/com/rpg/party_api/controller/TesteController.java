package com.rpg.party_api.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/teste")
@Tag(name = "Teste", description = "Endpoints para validação da API")
public class TesteController {

    @GetMapping
    @Operation(summary = "Verifica se a API está online")
    public String status() {
        return "API rodando com sucesso!";
    }
}
