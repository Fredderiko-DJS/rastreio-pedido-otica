package com.example.appotica.exception;

/**
 * Exceção lançada quando os dados de uma ordem de serviço não atendem
 * às regras de validação do aplicativo.
 */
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
