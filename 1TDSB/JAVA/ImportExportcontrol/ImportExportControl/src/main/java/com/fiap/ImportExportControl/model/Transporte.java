package com.fiap.ImportExportControl.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import lombok.Data;

@Entity // Define que esta classe é uma entidade JPA e será mapeada para uma tabela no banco de dados.
@Data // Geração automática de getters, setters, toString, equals e hashCode com Lombok.
public class Transporte {

    @Id // Define o campo 'id' como a chave primária da tabela.
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Geração automática do ID pelo banco.
    private Long id;

    private String tipo; // Tipo de transporte: navio, avião, rodoviário.

    @Column(name = "data_embarque") // Especifica o nome da coluna no banco para dataEmbarque.
    private LocalDate dataEmbarque; // Data de embarque da carga.

    private String origem; // Local de origem do transporte.
    private String destino; // Local de destino do transporte.

    @ManyToOne // Muitos transportes podem estar associados a uma mesma operação comercial.
    @JoinColumns({ // Mapeia os dois campos da chave composta da operação comercial.
        @JoinColumn(name = "codigo_operacao", referencedColumnName = "codigoOperacao"),
        @JoinColumn(name = "empresa_cnpj", referencedColumnName = "empresa_cnpj")
    })
    private OperacaoComercial operacao; // Associação com a operação de importação ou exportação.

    // Getters e setters (necessários mesmo com Lombok caso precise de lógica adicional)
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

    public OperacaoComercial getOperacao() {
        return operacao;
    }

    public void setOperacao(OperacaoComercial operacao) {
        this.operacao = operacao;
    }
}