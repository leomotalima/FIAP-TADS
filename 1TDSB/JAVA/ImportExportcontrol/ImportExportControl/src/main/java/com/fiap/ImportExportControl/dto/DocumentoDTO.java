package com.fiap.ImportExportControl.dto;

import java.time.LocalDate;

public class DocumentoDTO {

    private Long id;
    private String nome;
    private String tipo;
    private LocalDate dataEmissao;
    private Long operacaoId; // Utilizando o ID da operação, em vez de um objeto completo.

    // Getters e Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public LocalDate getDataEmissao() {
        return dataEmissao;
    }

    public void setDataEmissao(LocalDate dataEmissao) {
        this.dataEmissao = dataEmissao;
    }

    public Long getOperacaoId() {
        return operacaoId;
    }

    public void setOperacaoId(Long operacaoId) {
        this.operacaoId = operacaoId;
    }
}