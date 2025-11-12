package com.fiap.ImportExportControl.exception;


@SuppressWarnings("serial")
public class RecursoNaoEncontradoException extends RuntimeException {

    // Construtor que recebe uma mensagem descrevendo o erro ocorrido.
    // @param mensagem Mensagem explicativa sobre o recurso não encontrado.
    public RecursoNaoEncontradoException(String mensagem) {
        super(mensagem);  // Chama o construtor da superclasse RuntimeException passando a mensagem.
    }
}