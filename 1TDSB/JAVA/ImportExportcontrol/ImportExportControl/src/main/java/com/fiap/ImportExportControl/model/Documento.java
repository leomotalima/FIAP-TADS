package com.fiap.ImportExportControl.model;

// Importações necessárias para anotações JPA e manipulação de datas
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
import java.time.LocalDate;
import lombok.Data;

@Entity // Indica que essa classe é uma entidade JPA, mapeada para uma tabela no banco de dados
@Data // Anotação do Lombok para gerar automaticamente getters, setters, equals, hashCode e toString
public class Documento {

    @Id // Identifica o atributo como chave primária
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Geração automática do ID pelo banco de dados
    private Long id;

    // Tipo do documento, como Invoice (fatura), Packing List (lista de embalagem) ou BL (Conhecimento de Embarque)
    private String tipo;

    // Nome do documento
    private String nome;

    // Data de emissão do documento
    private LocalDate dataEmissao;

    // Relacionamento muitos-para-um com a entidade OperacaoComercial
    // Usa chave composta (codigoOperacao + empresa_cnpj) como referência
    @ManyToOne
    @JoinColumns({
        @JoinColumn(name = "codigo_operacao", referencedColumnName = "codigoOperacao"),
        @JoinColumn(name = "empresa_cnpj", referencedColumnName = "empresa_cnpj")
    })
    private OperacaoComercial operacao;

    // Getters e setters manuais (apesar de já serem gerados automaticamente pelo @Data do Lombok)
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

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDate getDataEmissao() {
        return dataEmissao;
    }

    public void setDataEmissao(LocalDate dataEmissao) {
        this.dataEmissao = dataEmissao;
    }

    public OperacaoComercial getOperacao() {
        return operacao;
    }

    public void setOperacao(OperacaoComercial operacao) {
        this.operacao = operacao;
    }
}