package com.fiap.ImportExportControl.controller;

import com.fiap.ImportExportControl.model.OperacaoComercial;
import com.fiap.ImportExportControl.service.OperacaoComercialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/operacao-comercial")
public class OperacaoComercialController {

    private final OperacaoComercialService operacaoComercialService;

    @Autowired
    public OperacaoComercialController(OperacaoComercialService operacaoComercialService) {
        this.operacaoComercialService = operacaoComercialService;
    }

    // Criar uma nova OperacaoComercial
    @PostMapping
    public ResponseEntity<OperacaoComercial> criarOperacao(@RequestBody OperacaoComercial operacaoComercial) {
        OperacaoComercial novaOperacao = operacaoComercialService.criarOperacao(operacaoComercial);
        return new ResponseEntity<>(novaOperacao, HttpStatus.CREATED);
    }

    // Listar todas as OperacoesComerciais
    @GetMapping
    public ResponseEntity<List<OperacaoComercial>> listarOperacoes() {
        List<OperacaoComercial> operacoes = operacaoComercialService.listarOperacoes();
        return new ResponseEntity<>(operacoes, HttpStatus.OK);
    }

    // Buscar uma OperacaoComercial por código
    @GetMapping("/{codigoOperacao}")
    public ResponseEntity<OperacaoComercial> buscarOperacao(@PathVariable String codigoOperacao) {
        Optional<OperacaoComercial> operacao = operacaoComercialService.buscarOperacaoPorCodigo(codigoOperacao);
        return operacao.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Atualizar uma OperacaoComercial
    @PutMapping("/{codigoOperacao}")
    public ResponseEntity<OperacaoComercial> atualizarOperacao(
            @PathVariable String codigoOperacao,
            @RequestBody OperacaoComercial operacaoComercial) {
        OperacaoComercial operacaoAtualizada = operacaoComercialService.atualizarOperacao(codigoOperacao, operacaoComercial);
        return (operacaoAtualizada != null) ?
                new ResponseEntity<>(operacaoAtualizada, HttpStatus.OK) :
                ResponseEntity.notFound().build();
    }

    // Deletar uma OperacaoComercial
    @DeleteMapping("/{codigoOperacao}")
    public ResponseEntity<Void> deletarOperacao(@PathVariable String codigoOperacao) {
        boolean sucesso = operacaoComercialService.deletarOperacao(codigoOperacao);
        return sucesso ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
