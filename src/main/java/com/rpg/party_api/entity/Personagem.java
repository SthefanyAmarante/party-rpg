
package com.rpg.party_api.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "personagens")
public class Personagem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nome;


    @Column
    private Integer love;

    @Column(nullable = false, length = 100)
    private String alma;

    @Column(nullable = false)
    private Integer idade;

    @Column
    private Integer habilidadesAlma;

    @Column
    private Integer intelecto;

    @Column
    private Integer forca;

    @Column
    private Integer agilidade;

    @Column
    private Integer resistencia;

    @Column
    private Integer carisma;

    protected Personagem() {
    }

    public Personagem(
            String nome,
            Integer idade,
            Integer love,
            String alma,
            Integer habilidadesAlma,
            Integer intelecto,
            Integer forca,
            Integer agilidade,
            Integer resistencia,
            Integer carisma
    ) {
        this.nome = nome;
        this.idade = idade;
        this.love = love;
        this.alma = alma;
        this.habilidadesAlma = habilidadesAlma;
        this.intelecto = intelecto;
        this.forca = forca;
        this.agilidade = agilidade;
        this.resistencia = resistencia;
        this.carisma = carisma;
    }

    // GETTERS E SETTERS

    public Long getId() {
        return id;
    }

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
