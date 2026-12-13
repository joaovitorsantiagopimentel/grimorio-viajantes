package com.example.jonta3.models;

/**
 * Classe de modelo que representa um Viajante (Cliente) registrado no grimório.
 */
public class Cliente {
    private final int id;
    private final String nome;
    private final String telefone;

    /**
     * Construtor completo da entidade Cliente.
     *
     * @param id       Identificador único no banco de dados.
     * @param nome     Nome do aventureiro/viajante.
     * @param telefone Contato do mensageiro (telefone).
     */
    public Cliente(int id, String nome, String telefone) {
        this.id = id;
        this.nome = nome;
        this.telefone = telefone;
    }

    /**
     * Obtém o identificador único do viajante.
     *
     * @return ID do registro.
     */
    public int getId() {
        return id;
    }

    /**
     * Obtém o nome do viajante.
     *
     * @return Nome cadastrado.
     */
    public String getNome() {
        return nome;
    }

    /**
     * Obtém o telefone de contato do viajante.
     *
     * @return Telefone cadastrado.
     */
    public String getTelefone() {
        return telefone;
    }
}