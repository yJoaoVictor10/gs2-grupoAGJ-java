package br.com.fiap.to;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public class DepartamentoTO {
    private Long id_departamento;

    @NotBlank
    private String nome_departamento;

    @NotNull
    private String descricao;

    @NotNull
    @PositiveOrZero
    private int quantidade_colaboradores;

    public DepartamentoTO(){

    }

    public DepartamentoTO(Long id_departamento, String nome_departamento, String descricao, int quantidade_colaboradores) {
        this.id_departamento = id_departamento;
        this.nome_departamento = nome_departamento;
        this.descricao = descricao;
        this.quantidade_colaboradores = quantidade_colaboradores;
    }

    public Long getId_departamento() {
        return id_departamento;
    }

    public void setId_departamento(Long id_departamento) {
        this.id_departamento = id_departamento;
    }

    public String getNome_departamento() {
        return nome_departamento;
    }

    public void setNome_departamento(String nome_departamento) {
        this.nome_departamento = nome_departamento;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public int getQuantidade_colaboradores() {
        return quantidade_colaboradores;
    }

    public void setQuantidade_colaboradores(int quantidade_colaboradores) {
        this.quantidade_colaboradores = quantidade_colaboradores;
    }
}
