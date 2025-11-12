package com.fiap.ImportExportControl.dto;

import java.time.LocalDate;

public class TransporteDTO {

    private Long id;
    private String tipo;
    private LocalDate dataEmbarque;
    private String origem;
    private String destino;
    private String operacaoCodigo;
    private String operacaoEmpresa;

    // Construtor
    public TransporteDTO(Long id, String tipo, LocalDate dataEmbarque, String origem, String destino, String operacaoCodigo, String operacaoEmpresa) {
        this.id = id;
        this.tipo = tipo;
        this.dataEmbarque = dataEmbarque;
        this.origem = origem;
        this.destino = destino;
        this.operacaoCodigo = operacaoCodigo;
        this.operacaoEmpresa = operacaoEmpresa;
    }

    // Construtor vazio
    public TransporteDTO() {
    }

    // Getters e Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public LocalDate getDataEmbarque() {
        return dataEmbarque;
    }

    public void setDataEmbarque(LocalDate dataEmbarque) {
        this.dataEmbarque = dataEmbarque;
    }

    public String getOrigem() {
        return origem;
    }

    public void setOrigem(String origem) {
        this.origem = origem;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public String getOperacaoCodigo() {
        return operacaoCodigo;
    }

    public void setOperacaoCodigo(String operacaoCodigo) {
        this.operacaoCodigo = operacaoCodigo;
    }

    public String getOperacaoEmpresa() {
        return operacaoEmpresa;
    }

    public void setOperacaoEmpresa(String operacaoEmpresa) {
        this.operacaoEmpresa = operacaoEmpresa;
    }
}