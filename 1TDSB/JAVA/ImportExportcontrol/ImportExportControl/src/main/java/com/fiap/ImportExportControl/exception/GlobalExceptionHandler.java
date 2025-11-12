package com.fiap.ImportExportControl.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Tratador de exceção para o caso de 'Recurso Não Encontrado'.
    // Retorna uma resposta personalizada com status HTTP 404 (Not Found).
    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ResponseEntity<ErroDetalhado> handleRecursoNaoEncontrado(RecursoNaoEncontradoException ex) {
        ErroDetalhado erro = new ErroDetalhado(
            HttpStatus.NOT_FOUND.value(),
            ex.getMessage(),
            LocalDateTime.now()
        );
        return new ResponseEntity<>(erro, HttpStatus.NOT_FOUND);
    }

    // Tratador de exceção para o caso de dados inválidos.
    // Retorna uma resposta personalizada com status HTTP 400 (Bad Request).
    @ExceptionHandler(DadosInvalidosException.class)
    public ResponseEntity<ErroDetalhado> handleDadosInvalidos(DadosInvalidosException ex) {
        ErroDetalhado erro = new ErroDetalhado(
            HttpStatus.BAD_REQUEST.value(),
            ex.getMessage(),
            LocalDateTime.now()
        );
        return new ResponseEntity<>(erro, HttpStatus.BAD_REQUEST);
    }

    // Tratador genérico para capturar exceções não tratadas e retornar uma resposta
    // personalizada com status HTTP 500 (Internal Server Error).
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErroDetalhado> handleException(Exception ex) {
        ErroDetalhado erro = new ErroDetalhado(
            HttpStatus.INTERNAL_SERVER_ERROR.value(),
            "Ocorreu um erro inesperado: " + ex.getMessage(),
            LocalDateTime.now()
        );
        return new ResponseEntity<>(erro, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    // Classe interna para encapsular a estrutura de resposta de erro detalhado.
    // A resposta contém o status HTTP, a mensagem de erro e o timestamp do erro.
    public static class ErroDetalhado {
        private int status;  // Status HTTP do erro
        private String mensagem;  // Mensagem de erro
        private LocalDateTime timestamp;  // Hora do erro

        // Construtor para inicializar os atributos do erro detalhado
        public ErroDetalhado(int status, String mensagem, LocalDateTime timestamp) {
            this.status = status;
            this.mensagem = mensagem;
            this.timestamp = timestamp;
        }

        public int getStatus() {
            return status;
        }

        public void setStatus(int status) {
            this.status = status;
        }

        public String getMensagem() {
            return mensagem;
        }

        public void setMensagem(String mensagem) {
            this.mensagem = mensagem;
        }

        public LocalDateTime getTimestamp() {
            return timestamp;
        }

        public void setTimestamp(LocalDateTime timestamp) {
            this.timestamp = timestamp;
        }
    }
}