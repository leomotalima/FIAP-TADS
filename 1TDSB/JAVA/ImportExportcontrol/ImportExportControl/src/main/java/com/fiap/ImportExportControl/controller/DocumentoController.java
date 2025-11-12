package com.fiap.ImportExportControl.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.fiap.ImportExportControl.model.Documento;
import com.fiap.ImportExportControl.service.DocumentoService;

@RestController
@RequestMapping("/documentos") // Define a URL base para os endpoints relacionados a documentos.
public class DocumentoController {

    // Serviço responsável pela lógica de negócio dos documentos.
    @Autowired
    private DocumentoService documentoService;

    // Método HTTP POST para criar um novo documento.
    @PostMapping
    public ResponseEntity<Documento> criarDocumento(@RequestBody Documento documento) {
        // Chama o serviço para criar o documento e retorna a resposta com o documento criado.
        return ResponseEntity.ok(documentoService.criarDocumento(documento));
    }

    // Método HTTP GET para listar todos os documentos com suporte à paginação.
//    @GetMapping
//    public ResponseEntity<List<Documento>> listarDocumentos(Pageable pageable) {
//        // Chama o serviço para listar os documentos e retorna a página de resultados.
//        return ResponseEntity.ok(documentoService.listarDocumentosPorOperacao(pageable));
//    }

    // Método HTTP GET para buscar um documento específico pelo ID.
    @GetMapping("/{id}")
    public ResponseEntity<Documento> buscarDocumento(@PathVariable Long id) {
        // Chama o serviço para buscar o documento pelo ID.
        return ResponseEntity.ok(documentoService.buscarDocumentoPorId(id));
    }

    // Método HTTP PUT para atualizar um documento existente.
    @PutMapping("/{id}")
    public ResponseEntity<Documento> atualizarDocumento(
            @PathVariable Long id,
            @RequestBody Documento documentoAtualizado) {

        // Chama o serviço para atualizar o documento e retorna como resposta.
        documentoAtualizado.setId(id);
        Documento documento = documentoService.atualizarDocumento(documentoAtualizado);
        return ResponseEntity.ok(documento);
    }

    // Método HTTP DELETE para deletar um documento específico pelo ID.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarDocumento(@PathVariable Long id) {
        // Chama o serviço para deletar o documento.
        documentoService.deletarDocumento(id);
        return ResponseEntity.noContent().build();
    }
}