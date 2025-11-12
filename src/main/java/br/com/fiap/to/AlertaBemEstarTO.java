package br.com.fiap.to;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

public class AlertaBemEstarTO {
    private Long id_alerta;

    @NotNull
    private String tipo_alerta;

    @NotNull
    private String descricao_alerta;

    @NotNull
    private String nivel_risco;

    @NotNull
    @PastOrPresent
    private LocalDate data_geracao;

    @NotNull
    @Positive
    private Long empregado_id_empregado;

    public AlertaBemEstarTO(){

    }

    public AlertaBemEstarTO(Long id_alerta, String tipo_alerta, String descricao_alerta, String nivel_risco, LocalDate data_geracao, Long empregado_id_empregado) {
        this.id_alerta = id_alerta;
        this.tipo_alerta = tipo_alerta;
        this.descricao_alerta = descricao_alerta;
        this.nivel_risco = nivel_risco;
        this.data_geracao = data_geracao;
        this.empregado_id_empregado = empregado_id_empregado;
    }

    public Long getId_alerta() {
        return id_alerta;
    }

    public void setId_alerta(Long id_alerta) {
        this.id_alerta = id_alerta;
    }

    public String getTipo_alerta() {
        return tipo_alerta;
    }

    public void setTipo_alerta(String tipo_alerta) {
        this.tipo_alerta = tipo_alerta;
    }

    public String getDescricao_alerta() {
        return descricao_alerta;
    }

    public void setDescricao_alerta(String descricao_alerta) {
        this.descricao_alerta = descricao_alerta;
    }

    public String getNivel_risco() {
        return nivel_risco;
    }

    public void setNivel_risco(String nivel_risco) {
        this.nivel_risco = nivel_risco;
    }

    public LocalDate getData_geracao() {
        return data_geracao;
    }

    public void setData_geracao(LocalDate data_geracao) {
        this.data_geracao = data_geracao;
    }

    public Long getEmpregado_id_empregado() {
        return empregado_id_empregado;
    }

    public void setEmpregado_id_empregado(Long empregado_id_empregado) {
        this.empregado_id_empregado = empregado_id_empregado;
    }
}
