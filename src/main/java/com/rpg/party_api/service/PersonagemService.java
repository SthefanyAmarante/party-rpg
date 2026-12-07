package com.rpg.party_api.service;

import com.rpg.party_api.dto.PersonagemRequest;
import com.rpg.party_api.repository.PersonagemRepository;
import com.rpg.party_api.entity.Personagem;
import java.util.List;

import org.springframework.stereotype.Service;

import com.rpg.party_api.exception.PersonagemNotFindException;
@Service
public class PersonagemService {
    private final PersonagemRepository repository;
    public PersonagemService(PersonagemRepository repository){
        this.repository = repository;
    }

    public Personagem cadastrar(PersonagemRequest dados){
        Personagem personagem = new Personagem(
        dados.getNome(),
                dados.getIdade(),
                dados.getLove(),
                dados.getAlma(),
                dados.getHabilidadesAlma(),
                dados.getIntelecto(),
                dados.getForca(),
                dados.getAgilidade(),
                dados.getResistencia(),
                dados.getCarisma()
        );
return repository.save(personagem);
    }
    public List<Personagem> listarTodos(){
        return repository.findAll();
    }
   public Personagem buscarPorId(Long id){
        return repository.findById(id).orElseThrow(() -> new PersonagemNotFindException(id));

   }

}
