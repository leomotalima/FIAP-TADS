package com.fiap.ImportExportControl.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.fiap.ImportExportControl.model.Transporte;
import com.fiap.ImportExportControl.service.TransporteService;

@RestController
@RequestMapping("/transportes") // Define a URL base para os endpoints relacionados a transportes.
public class TransporteController {

    // Serviço responsável pela lógica de negócio dos transportes.
    @Autowired
    private TransporteService transporteService;

    // Método HTTP POST para criar um novo transporte.
    @PostMapping
    public ResponseEntity<Transporte> criarTransporte(@RequestBody Transporte transporte) {
        // Chama o serviço para criar o transporte e retorna a resposta com o transporte criado.
        return ResponseEntity.ok(transporteService.criarTransporte(transporte));
    }

    // Método HTTP GET para listar todos os transportes com suporte à paginação.


    // Método HTTP GET para buscar um transporte específico pelo ID.
    @GetMapping("/{id}")
    public ResponseEntity<Transporte> buscarTransporte(@PathVariable Long id) {
        // Chama o serviço para buscar o transporte pelo ID.
        return ResponseEntity.ok(transporteService.buscarTransportePorId(id));
    }

    // Método HTTP PUT para atualizar um transporte existente.
    @PutMapping("/{id}")
    public ResponseEntity<Transporte> atualizarTransporte(
            @PathVariable Long id,
            @RequestBody Transporte transporteAtualizado) {

        // Chama o serviço para atualizar o transporte e retorna como resposta.
        Transporte transporte = transporteService.atualizarTransporte(id, transporteAtualizado);
        return ResponseEntity.ok(transporte);
    }

    // Método HTTP DELETE para deletar um transporte específico pelo ID.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarTransporte(@PathVariable Long id) {
        // Chama o serviço para deletar o transporte.
        transporteService.deletarTransporte(id);
        return ResponseEntity.noContent().build();
    }
}