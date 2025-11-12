package com.fiap.ImportExportControl.repository;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.fiap.ImportExportControl.model.Documento;

    //Interface de repositório para a entidade Documento
public interface DocumentoRepository extends JpaRepository<Documento, Long> {
    
    // Método automático do Spring Data JPA (já existente)
    List<Documento> findByOperacaoIdCodigoOperacao(Pageable pageable);

    // Método usando @Query (JPQL)
    @Query("SELECT d FROM Documento d WHERE d.operacao.id.codigoOperacao = :codigoOperacao")
    List<Documento> buscarPorCodigoOperacao(@Param("codigoOperacao") String codigoOperacao);

    // Método usando @Query com nativeQuery = true (SQL nativo)
    @Query(value = "SELECT * FROM documento d WHERE d.codigo_operacao = :codigoOperacao", nativeQuery = true)
    List<Documento> buscarPorCodigoOperacaoNative(@Param("codigoOperacao") String codigoOperacao);
}