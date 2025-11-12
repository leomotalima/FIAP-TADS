package com.fiap.ImportExportControl.controller;

import com.fiap.ImportExportControl.dto.EmpresaDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.fiap.ImportExportControl.model.Empresa;
import com.fiap.ImportExportControl.service.EmpresaService;

@RestController
@RequestMapping("/empresas") // Define a URL base para os endpoints relacionados a empresas.
public class EmpresaController {

    // Serviço responsável pela lógica de negócio das empresas.
    @Autowired
    private EmpresaService empresaService;

    // Método HTTP POST para criar uma nova empresa.
    @PostMapping
    public ResponseEntity<Empresa> criarEmpresa(@RequestBody Empresa empresa) {
        // Chama o serviço para criar a empresa e retorna a resposta com a empresa criada.
        return ResponseEntity.ok(empresaService.criarEmpresa(empresa));
    }

    // Método HTTP GET para listar todas as empresas com suporte à paginação.
    @GetMapping
    public ResponseEntity<Page<EmpresaDTO>> listarEmpresas(Pageable pageable) {
        // Chama o serviço para listar as empresas e retorna a página de resultados.
        return ResponseEntity.ok(empresaService.listarEmpresas(pageable));
    }

    // Método HTTP GET para buscar uma empresa específica pelo CNPJ.
    @GetMapping("/{cnpj}")
    public ResponseEntity<Empresa> buscarEmpresa(@PathVariable String cnpj) {
        // Chama o serviço para buscar a empresa pelo CNPJ.
        return ResponseEntity.ok(empresaService.buscarEmpresaPorCnpj(cnpj));
    }

    // Método HTTP PUT para atualizar uma empresa existente.
    @PutMapping("/{cnpj}")
    public ResponseEntity<Empresa> atualizarEmpresa(
            @PathVariable String cnpj,
            @RequestBody Empresa empresaAtualizada) {

        // Chama o serviço para atualizar a empresa e retorna como resposta.
        //empresaAtualizada.setCnpj(cnpj);
        Empresa empresa = empresaService.atualizarEmpresa(empresaAtualizada);
        return ResponseEntity.ok(empresa);
    }

    // Método HTTP DELETE para deletar uma empresa específica pelo CNPJ.
    @DeleteMapping("/{cnpj}")
    public ResponseEntity<Void> deletarEmpresa(@PathVariable String cnpj) {
        // Chama o serviço para deletar a empresa.
        empresaService.deletarEmpresa(cnpj);
        return ResponseEntity.noContent().build();
    }
}