package com.fiap.ImportExportControl.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.fiap.ImportExportControl.model.Documento;
import com.fiap.ImportExportControl.repository.DocumentoRepository;

@Service // Indica que esta classe é um serviço gerenciado pelo Spring.
public class DocumentoService {

    // Injeta a dependência do repositório de Documento, para acessar operações do banco de dados.
    @Autowired
    private DocumentoRepository documentoRepository;

    // Método para criar e salvar um novo documento no banco de dados.
    public Documento criarDocumento(Documento documento) {
        return documentoRepository.save(documento); // Chama o método save do repositório.
    }

    // Método para buscar todos os documentos com paginação.
    public Page<Documento> findAll(Pageable pageable) {
        return documentoRepository.findAll(pageable); // Retorna os documentos de acordo com a página solicitada.
    }

    // Método para atualizar um documento já existente no banco.
    public Documento atualizarDocumento(Documento documento) {
        return documentoRepository.save(documento); // Chama o método save para atualizar o documento.
    }

    // Método para deletar um documento do banco de dados pelo ID.
    public void deletarDocumento(Long id) {
        documentoRepository.deleteById(id); // Chama o método deleteById do repositório para excluir o documento.
    }

    // Método para buscar um documento pelo seu ID.
    public Documento buscarDocumentoPorId(Long id) {
        return documentoRepository.findById(id).get(); // Busca o documento pelo ID. O método get() assume que o documento existe.
    }
}