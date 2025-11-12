package com.fiap.ImportExportControl.exception;


@SuppressWarnings("serial")
public class DadosInvalidosException extends RuntimeException {

	 // Construtor para criar uma instância da exceção com uma mensagem de erro.
    // A mensagem descreve a razão pela qual a exceção foi lançada.
    public DadosInvalidosException(String mensagem) {
        super(mensagem);  // Chama o construtor da superclasse (RuntimeException) passando a mensagem de erro.
    }
}

