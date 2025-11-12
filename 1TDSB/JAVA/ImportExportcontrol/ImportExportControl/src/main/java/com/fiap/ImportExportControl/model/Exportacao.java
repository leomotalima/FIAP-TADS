package com.fiap.ImportExportControl.model;

import jakarta.persistence.Entity;

@Entity // Indica que a classe Exportacao é uma entidade JPA mapeada para uma tabela
public class Exportacao extends OperacaoComercial {
    
    // Local de destino final da exportação
    private String destinoFinal;

    // Termo comercial internacional (Incoterm), define responsabilidades entre exportador e importador
    private String incoterm;

    // Getters e setters (opcional, mas recomendável caso não use Lombok)

    public String getDestinoFinal() {
        return destinoFinal;
    }

    public void setDestinoFinal(String destinoFinal) {
        this.destinoFinal = destinoFinal;
    }

    public String getIncoterm() {
        return incoterm;
    }

    public void setIncoterm(String incoterm) {
        this.incoterm = incoterm;
    }
}