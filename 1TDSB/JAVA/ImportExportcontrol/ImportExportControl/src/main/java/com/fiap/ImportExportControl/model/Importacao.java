package com.fiap.ImportExportControl.model;

import jakarta.persistence.Entity;

@Entity // Define que esta classe é uma entidade JPA mapeada para uma tabela no banco de dados
public class Importacao extends OperacaoComercial {
    
    // Local de origem da carga importada
    private String origemCarga;

    // País de origem da importação
    private String paisOrigem;

    // Getters e setters (recomendado caso não utilize Lombok)

    public String getOrigemCarga() {
        return origemCarga;
    }

    public void setOrigemCarga(String origemCarga) {
        this.origemCarga = origemCarga;
    }

    public String getPaisOrigem() {
        return paisOrigem;
    }

    public void setPaisOrigem(String paisOrigem) {
        this.paisOrigem = paisOrigem;
    }
}