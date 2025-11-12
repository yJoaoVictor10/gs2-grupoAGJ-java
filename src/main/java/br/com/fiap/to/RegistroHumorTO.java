package br.com.fiap.to;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;


public class RegistroHumorTO {
    private Long id_registro;

    @NotNull
    @PastOrPresent
    private LocalDate data_registro;

    @NotNull
    @Positive
    private int nivel_humor;

    @NotNull
    @Positive
    private int nivel_estresse;

    @NotNull
    private String observacao;

    @NotNull
    @Positive
    private Long empregado_id_empregado;

    public RegistroHumorTO(){

    }

    public RegistroHumorTO(Long id_registro, LocalDate data_registro, int nivel_humor, int nivel_estresse, String observacao, Long empregado_id_empregado) {
        this.id_registro = id_registro;
        this.data_registro = data_registro;
        this.nivel_humor = nivel_humor;
        this.nivel_estresse = nivel_estresse;
        this.observacao = observacao;
        this.empregado_id_empregado = empregado_id_empregado;
    }

    public Long getId_registro() {
        return id_registro;
    }

    public void setId_registro(Long id_registro) {
        this.id_registro = id_registro;
    }


    public LocalDate getData_registro() {
        return data_registro;
    }

    public void setData_registro(LocalDate data_registro) {
        this.data_registro = data_registro;
    }

    public int getNivel_humor() {
        return nivel_humor;
    }

    public void setNivel_humor(int nivel_humor) {
        this.nivel_humor = nivel_humor;
    }

    public int getNivel_estresse() {
        return nivel_estresse;
    }

    public void setNivel_estresse(int nivel_estresse) {
        this.nivel_estresse = nivel_estresse;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public Long getEmpregado_id_empregado() {
        return empregado_id_empregado;
    }

    public void setEmpregado_id_empregado(Long empregado_id_empregado) {
        this.empregado_id_empregado = empregado_id_empregado;
    }
}
