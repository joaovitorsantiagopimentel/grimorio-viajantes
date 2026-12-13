package com.example.jonta3.models;

/**
 * Classe responsável por validar os dados de entrada de um viajante
 * antes da criação ou atualização no banco de dados.
 */
public class ClienteValidador {

    /**
     * Valida o nome e o telefone informados para o cadastro ou edição de um viajante.
     *
     * @param nome     Nome do aventureiro/viajante.
     * @param telefone Número de contato (Corvo ou Mensageiro).
     * @throws DadosInvalidosException Caso o nome seja nulo, vazio, tenha menos de 3 caracteres,
     *                                 ou caso o telefone seja nulo, vazio ou possua menos de 8 dígitos numéricos.
     */
    public static void validar(String nome, String telefone) throws DadosInvalidosException {
        if (nome == null || nome.trim().isEmpty()) {
            throw new DadosInvalidosException("O aventureiro precisa declarar um nome antes de selar o pacto!");
        }

        if (nome.trim().length() < 3) {
            throw new DadosInvalidosException("O nome do viajante deve ter pelo menos 3 letras.");
        }

        if (telefone == null || telefone.trim().isEmpty()) {
            throw new DadosInvalidosException("Informe o código do Corvo ou Mensageiro!");
        }

        String apenasNumeros = telefone.replaceAll("[^0-9]", "");

        if (apenasNumeros.length() < 8) {
            throw new DadosInvalidosException("O contato do mensageiro está curto demais (mínimo 8 dígitos).");
        }
    }
}