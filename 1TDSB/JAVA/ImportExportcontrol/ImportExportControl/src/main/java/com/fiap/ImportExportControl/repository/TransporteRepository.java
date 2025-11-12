package com.fiap.ImportExportControl.repository;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.fiap.ImportExportControl.model.Transporte;

//Interface de repositório para a entidade Transporte
public interface TransporteRepository extends JpaRepository<Transporte, Long> {

}