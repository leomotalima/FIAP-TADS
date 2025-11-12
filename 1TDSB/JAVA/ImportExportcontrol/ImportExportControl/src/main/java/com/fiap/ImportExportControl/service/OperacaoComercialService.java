package com.fiap.ImportExportControl.service;

import com.fiap.ImportExportControl.model.OperacaoComercial;
import com.fiap.ImportExportControl.repository.OperacaoComercialRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service // Indica que esta classe é um serviço gerenciado pelo Spring.
public class OperacaoComercialService {

    private final OperacaoComercialRepository operacaoComercialRepository;

    @Autowired
    public OperacaoComercialService(OperacaoComercialRepository operacaoComercialRepository) {
        this.operacaoComercialRepository = operacaoComercialRepository;
    }

    // Criar uma nova OperacaoComercial
    public OperacaoComercial criarOperacao(OperacaoComercial operacaoComercial) {
        return operacaoComercialRepository.save(operacaoComercial);
    }

    // Buscar todas as OperacoesComerciais
    public List<OperacaoComercial> listarOperacoes() {
        return operacaoComercialRepository.findAll();
    }

    // Buscar uma OperacaoComercial por código
    public Optional<OperacaoComercial> buscarOperacaoPorCodigo(String codigoOperacao) {
        return operacaoComercialRepository.findById(codigoOperacao);
    }

    // Atualizar uma OperacaoComercial
    public OperacaoComercial atualizarOperacao(String codigoOperacao, OperacaoComercial operacaoComercial) {
        if (operacaoComercialRepository.existsById(codigoOperacao)) {
            operacaoComercial.setCodigoOperacao(codigoOperacao);
            return operacaoComercialRepository.save(operacaoComercial);
        }
        return null; // ou lançar uma exceção customizada
    }

    // Deletar uma OperacaoComercial
    public boolean deletarOperacao(String codigoOperacao) {
        if (operacaoComercialRepository.existsById(codigoOperacao)) {
            operacaoComercialRepository.deleteById(codigoOperacao);
            return true;
        }
        return false;
    }
}
