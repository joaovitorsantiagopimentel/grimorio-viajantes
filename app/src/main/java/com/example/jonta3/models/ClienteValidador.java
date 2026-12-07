package com.example.jonta3.models;


public class ClienteValidador {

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