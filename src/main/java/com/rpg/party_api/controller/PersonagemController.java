package com.rpg.party_api.controller;

import com.rpg.party_api.dto.PersonagemRequest;
import com.rpg.party_api.entity.Personagem;
import com.rpg.party_api.service.PersonagemService;
import jakarta.validation.Valid;
import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/rpg-party/personagens")
@Tag(name = "Personagens", description = "Gerenciamento dos personagens")

public class PersonagemController {

    private final PersonagemService service;
    public PersonagemController(PersonagemService service){
        this.service = service;
    }

    @PostMapping
    @Operation(summary = "Cadastra um novo personagem")
    public ResponseEntity<Personagem> cadastrar(
          @Valid  @RequestBody PersonagemRequest dados){
        Personagem personagemSalvo = service.cadastrar(dados);
        return ResponseEntity.status(HttpStatus.CREATED).body(personagemSalvo);
    }
    @GetMapping
    @Operation(summary = "Lista todos os personagens cadastrados")
    public ResponseEntity<List<Personagem>> listarTodos(){
        List<Personagem> personagens = service.listarTodos();

        return ResponseEntity.ok(personagens);
    }



    @GetMapping("/{id}")
    @Operation(summary = "Busca Personagem por id")
    public ResponseEntity<Personagem> buscaPorId(
            @PathVariable("id") Long id){
             Personagem personagem = service.buscarPorId(id);

        return ResponseEntity.ok(personagem);
    }


}
