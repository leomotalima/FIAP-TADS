package com.fiap.ImportExportControl.model;

import jakarta.persistence.Embeddable;
import lombok.NoArgsConstructor;
import java.io.Serializable;

@Embeddable // Indica que esta classe será incorporada em outra entidade (ex: Empresa)
@NoArgsConstructor // Gera um construtor sem argumentos (necessário para JPA)
public class Endereco implements Serializable {

    // Nome da rua do endereço
    private String rua;

    // Cidade onde a empresa está localizada
    private String cidade;

    // Estado onde a empresa está localizada
    private String estado;

    // Código postal (CEP) do endereço
    private String cep;

    // Getters e Setters

    public String getRua() {
        return rua;
    }

    public void setRua(String rua) {
        this.rua = rua;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }
}