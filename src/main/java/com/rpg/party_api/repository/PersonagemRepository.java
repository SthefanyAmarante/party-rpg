package com.rpg.party_api.repository;

import com.rpg.party_api.entity.Personagem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonagemRepository
        extends JpaRepository<Personagem, Long>{
}
