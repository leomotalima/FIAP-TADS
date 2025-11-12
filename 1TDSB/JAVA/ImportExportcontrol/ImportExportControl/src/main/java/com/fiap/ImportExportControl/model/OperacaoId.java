package com.fiap.ImportExportControl.model;

import java.io.Serializable;
import java.util.Objects;

// Classe auxiliar para representar a chave primária composta da entidade OperacaoComercial
// Ela deve implementar Serializable e sobrescrever equals() e hashCode()
public class OperacaoId implements Serializable {

    // Parte 1 da chave composta: código da operação
    private String codigoOperacao;

    // Parte 2 da chave composta: CNPJ da empresa (chave estrangeira da entidade Empresa)
    private String empresa;

    // Construtor padrão obrigatório para JPA
    public OperacaoId() {}

    // Construtor com parâmetros
    public OperacaoId(String codigo, String cnpj) {
        this.codigoOperacao = codigo;
        this.empresa = cnpj;
    }

    // Método equals sobrescrito para garantir comparação correta de objetos com chave composta
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof OperacaoId)) return false;
        OperacaoId that = (OperacaoId) o;
        return Objects.equals(codigoOperacao, that.codigoOperacao) &&
               Objects.equals(empresa, that.empresa);
    }

    // Método hashCode necessário para funcionar corretamente em estruturas como HashMap
    @Override
    public int hashCode() {
        return Objects.hash(codigoOperacao, empresa);
    }

    // Getters e Setters

    public String getCodigoOperacao() {
        return codigoOperacao;
    }

    public void setCodigoOperacao(String codigoOperacao) {
        this.codigoOperacao = codigoOperacao;
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }
}