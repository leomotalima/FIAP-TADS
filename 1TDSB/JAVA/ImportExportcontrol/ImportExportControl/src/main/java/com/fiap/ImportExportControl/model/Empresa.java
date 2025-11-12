package com.fiap.ImportExportControl.model;

// Importações para anotações JPA, Lombok e serialização
import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Entity // Define que a classe Empresa é uma entidade JPA
@Data // Gera automaticamente getters, setters, equals, hashCode e toString
@NoArgsConstructor // Gera um construtor sem argumentos (necessário para o JPA)
public class Empresa implements Serializable {

    @Id // Define o campo 'cnpj' como chave primária da entidade
    private String cnpj;

    private String nome; // Nome da empresa
    
    private String pais; // País onde a empresa está localizada

    @Embedded // Define que o campo 'endereco' é um objeto embutido (do tipo Endereco)
    private Endereco endereco;

    // Getters e setters manuais (já gerados automaticamente pelo Lombok, mas mantidos aqui)
    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }
}