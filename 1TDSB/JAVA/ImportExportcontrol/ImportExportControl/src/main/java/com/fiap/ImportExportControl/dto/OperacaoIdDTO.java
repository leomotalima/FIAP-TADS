package com.fiap.ImportExportControl.dto;

public class OperacaoIdDTO {

    private String codigo;
    private String empresa;

    // Construtor
    public OperacaoIdDTO(String codigo, String empresa) {
        this.codigo = codigo;
        this.empresa = empresa;
    }

    // Construtor vazio
    public OperacaoIdDTO() {
    }

    // Getters e Setters

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }
}