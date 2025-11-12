package com.fiap.ImportExportControl.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity // Indica que essa classe é uma entidade JPA
@Inheritance(strategy = InheritanceType.JOINED) // Define herança no banco com uma tabela para cada subclasse (JOINED)
@IdClass(OperacaoId.class) // Define que a chave primária composta é mapeada pela classe OperacaoId
public abstract class OperacaoComercial {

  @Id // Parte 1 da chave composta: código da operação
  private String codigoOperacao;

  @Id // Parte 2 da chave composta: empresa relacionada
  @ManyToOne // Muitas operações podem estar associadas a uma empresa
  @JoinColumn(name = "empresa_cnpj") // Nome da coluna de chave estrangeira
  private Empresa empresa;

  // Data de registro da operação comercial (importação ou exportação)
  private LocalDate dataRegistro;

  // Valor total da operação comercial
  private BigDecimal valorTotal;

  // Lista de transportes associados à operação
  @OneToMany(mappedBy = "operacao", cascade = CascadeType.ALL)
  private List<Transporte> transportes = new ArrayList<>();

  // Lista de documentos associados à operação
  @OneToMany(mappedBy = "operacao", cascade = CascadeType.ALL)
  private List<Documento> documentos = new ArrayList<>();

  // Getters e setters

  public String getCodigoOperacao() {
    return codigoOperacao;
  }

  public void setCodigoOperacao(String codigoOperacao) {
    this.codigoOperacao = codigoOperacao;
  }

  public Empresa getEmpresa() {
    return empresa;
  }

  public void setEmpresa(Empresa empresa) {
    this.empresa = empresa;
  }

  public LocalDate getDataRegistro() {
    return dataRegistro;
  }

  public void setDataRegistro(LocalDate dataRegistro) {
    this.dataRegistro = dataRegistro;
  }

  public BigDecimal getValorTotal() {
    return valorTotal;
  }

  public void setValorTotal(BigDecimal valorTotal) {
    this.valorTotal = valorTotal;
  }

  public List<Transporte> getTransportes() {
    return transportes;
  }

  public void setTransportes(List<Transporte> transportes) {
    this.transportes = transportes;
  }

  public List<Documento> getDocumentos() {
    return documentos;
  }

  public void setDocumentos(List<Documento> documentos) {
    this.documentos = documentos;
  }
}