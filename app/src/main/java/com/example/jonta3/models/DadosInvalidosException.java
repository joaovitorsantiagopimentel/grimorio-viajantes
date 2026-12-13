package com.example.jonta3.models;

/**
 * Exceção  lançada quando os dados informados pelo usuário
 * não atendem às regras de validação do sistema.
 */
public class DadosInvalidosException extends Exception {

    /**
     * Constrói uma nova exceção com a mensagem do erro de validação.
     *
     * @param mensagem Descrição do motivo pelo qual os dados são inválidos.
     */
    public DadosInvalidosException(String mensagem) {
        super(mensagem);
    }
}