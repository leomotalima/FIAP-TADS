package com.fiap.ImportExportControl.service;

import java.util.List;
import java.util.stream.Collectors;

import com.fiap.ImportExportControl.dto.EmpresaDTO;
import com.fiap.ImportExportControl.model.Documento;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.fiap.ImportExportControl.model.Empresa;
import com.fiap.ImportExportControl.repository.EmpresaRepository;

@Service // Indica que esta classe é um serviço gerenciado pelo Spring.
public class EmpresaService {

    // Injeta a dependência do repositório de Empresa.
    @Autowired
    private EmpresaRepository empresaRepository;

    // Salva uma nova empresa no banco de dados.
    public Empresa criarEmpresa(Empresa empresa) {
        return empresaRepository.save(empresa);
    }

    // Retorna a lista de todas as empresas cadastradas.
    public Page<EmpresaDTO> listarEmpresas(Pageable pageable) {
        Page<Empresa> empresasPage = empresaRepository.findAll(pageable);
        List<EmpresaDTO> empresaDTOs = empresasPage.stream()
                .map(empresa -> new EmpresaDTO(empresa.getCnpj(), empresa.getNome(), empresa.getPais()))
                .collect(Collectors.toList());

        return new PageImpl<>(empresaDTOs, pageable, empresasPage.getTotalElements());
    }

    // Busca uma empresa pelo CNPJ.
    public Empresa buscarEmpresaPorCnpj(String cnpj) {
        return empresaRepository.findById(cnpj)
                .orElseThrow(() -> new RuntimeException("Empresa não encontrada"));
    }

    // Deleta uma empresa com base no CNPJ.
    public void deletarEmpresa(String cnpj) {
        Empresa empresa = buscarEmpresaPorCnpj(cnpj);
        empresaRepository.delete(empresa);
    }

    public Empresa atualizarEmpresa(Empresa empresa) { return empresaRepository.save(empresa); }

}