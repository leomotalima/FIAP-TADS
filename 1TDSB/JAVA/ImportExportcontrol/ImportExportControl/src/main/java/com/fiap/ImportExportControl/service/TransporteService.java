package com.fiap.ImportExportControl.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.fiap.ImportExportControl.model.Transporte;
import com.fiap.ImportExportControl.repository.TransporteRepository;

@Service // Indica que esta classe é um serviço gerenciado pelo Spring.
public class TransporteService {

    // Injeta a dependência do repositório de Transporte.
    @Autowired
    private TransporteRepository transporteRepository;

    // Cria e salva um novo transporte no banco de dados.
    public Transporte criarTransporte(Transporte transporte) {
        return transporteRepository.save(transporte);
    }

    // Lista todos os transportes associados a uma operação específica.


	public Transporte buscarTransportePorId(Long idTransporte) {
		// TODO Auto-generated method stub
		return transporteRepository.findById(idTransporte).orElseThrow();
	}

	public Transporte atualizarTransporte(Long id, Transporte transporteAtualizado) {
		// TODO Auto-generated method stub
		return null;
	}

	public void deletarTransporte(Long id) {
		// TODO Auto-generated method stub
		
	}
}