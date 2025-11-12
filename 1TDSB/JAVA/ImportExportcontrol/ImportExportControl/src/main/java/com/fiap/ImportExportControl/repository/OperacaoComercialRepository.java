package com.fiap.ImportExportControl.repository;

import com.fiap.ImportExportControl.model.OperacaoComercial;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OperacaoComercialRepository extends JpaRepository<OperacaoComercial, String> {
    // Aqui você pode adicionar métodos personalizados, se necessário
}
