package com.rpg.party_api.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class PersonagemRequest {
    @NotBlank(message = "O nome do personagem é obrigatorio")
    private String nome;

    @NotNull(message = "A idade do personagem é obrigatoria")
    @Min(value = 0 , message = "A idade do personagem não pode ser um numero negativo")
    private Integer idade;


    @Min(value = 0 , message = "O love do personagem não pode ser um numero negativo")
    private Integer love;

    @NotBlank(message = "A alma do personagem é obrigatoria")
    private String alma;


    @Min(value = 0 , message = "Habilidades com a alma não pode ser um numero negativo")
    private Integer habilidadesAlma;

    @Min(value = 0 , message = "Intelecto não pode ser um numero negativo")
    private Integer intelecto;

    @Min(value = 0 , message = "Força não pode ser um numero negativo")
    private Integer forca;

    @Min(value = 0 , message = "Agilidade não pode ser um numero negativo")
    private Integer agilidade;

    @Min(value = 0 , message = "Resistencia não pode ser um numero negativo")
    private Integer resistencia;

    @Min(value = 0 , message = "Carisma não pode ser um numero negativo")
    private Integer carisma;


    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getLove() {
        return love;
    }

    public void setLove(Integer love) {
        this.love = love;
    }

    public String getAlma() {
        return alma;
    }

    public void setAlma(String alma) {
        this.alma = alma;
    }

    public Integer getIdade() {
        return idade;
    }

    public void setIdade(Integer idade) {
        this.idade = idade;
    }

    public Integer getHabilidadesAlma() {
        return habilidadesAlma;
    }

    public void setHabilidadesAlma(Integer habilidadesAlma) {
        this.habilidadesAlma = habilidadesAlma;
    }

    public Integer getIntelecto() {
        return intelecto;
    }

    public void setIntelecto(Integer intelecto) {
        this.intelecto = intelecto;
    }

    public Integer getForca() {
        return forca;
    }

    public void setForca(Integer forca) {
        this.forca = forca;
    }

    public Integer getAgilidade() {
        return agilidade;
    }

    public void setAgilidade(Integer agilidade) {
        this.agilidade = agilidade;
    }

    public Integer getResistencia() {
        return resistencia;
    }

    public void setResistencia(Integer resistencia) {
        this.resistencia = resistencia;
    }

    public Integer getCarisma() {
        return carisma;
    }

    public void setCarisma(Integer carisma) {
        this.carisma = carisma;
    }
}
