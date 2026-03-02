package com.gmg.barberflow.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "SERVICOS")
public class Servico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank @NotNull
    private String nome_servico;

    @NotBlank @NotNull
    private double preco;
    private int duracao;

    public Long getId() {
        return id;
    }

    public String getNome_servico() {
        return nome_servico;
    }

    public double getPreco() {
        return preco;
    }

    public int getDuracao() {
        return duracao;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNome_servico(String nome_servico) {
        this.nome_servico = nome_servico;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }
}
