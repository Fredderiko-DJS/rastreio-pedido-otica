package com.example.appotica.exception;

public class DadosInvalidosException extends Exception {

    /**
     * cria a excecão com a mensagem explicando o problema na validação.
     *
     * @param mensagem descrição do erro encontrado
     */
    public DadosInvalidosException(String mensagem){
        super(mensagem);
    }
}
