package br.com.fiap.to;

import jakarta.validation.constraints.*;
import org.hibernate.validator.constraints.br.CPF;

public class EmpregadoTO {
    private Long id_empregado;

    @NotBlank
    private String nome;

    @CPF
    @NotNull
    private String cpf;

    @Email
    @NotNull
    private String email;

    @NotNull
    private String senha;

    @NotNull
    private String tipo_colaborador;

    @NotNull
    @PositiveOrZero
    private Long id_departamento;

    public EmpregadoTO(){

    }

    public EmpregadoTO(Long id_empregado, String nome, String cpf, String email, String senha, String tipo_colaborador, Long id_departamento) {
        this.id_empregado = id_empregado;
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.senha = senha;
        this.tipo_colaborador = tipo_colaborador;
        this.id_departamento = id_departamento;
    }

    public Long getId_empregado() {
        return id_empregado;
    }

    public void setId_empregado(Long id_empregado) {
        this.id_empregado = id_empregado;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getTipo_colaborador() {
        return tipo_colaborador;
    }

    public void setTipo_colaborador(String tipo_colaborador) {
        this.tipo_colaborador = tipo_colaborador;
    }

    public Long getId_departamento() {
        return id_departamento;
    }

    public void setId_departamento(Long id_departamento) {
        this.id_departamento = id_departamento;
    }
}
