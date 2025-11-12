package com.fiap.ImportExportControl.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.fiap.ImportExportControl.model.Empresa;

import java.util.List;

// Interface de repositório para a entidade Empresa, estendendo JpaRepository para operações CRUD básicas.
public interface EmpresaRepository extends JpaRepository<Empresa, String> {
    
    // Método automático do Spring Data JPA para buscar uma empresa pelo seu CNPJ.
    Empresa findByCnpj(String cnpj);
    
    // Método customizado utilizando JPQL para buscar empresas pelo nome.
    @Query("SELECT e FROM Empresa e WHERE e.nome LIKE %:nome%")
    List<Empresa> buscarPorNome(@Param("nome") String nome);
    
    // Método customizado utilizando SQL nativo para buscar empresas por país.
    @Query(value = "SELECT * FROM empresa e WHERE e.pais = :pais", nativeQuery = true)
    List<Empresa> buscarPorPais(@Param("pais") String pais);
}