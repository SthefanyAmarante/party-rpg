package com.rpg.party_api.exception;

public class PersonagemNotFindException
extends RuntimeException{
    public PersonagemNotFindException(Long id){
        super("Personagem de Id:"+id +"não encontrado");
    }
}
