package com.example.jonta3;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import com.example.jonta3.models.ClienteValidador;
import com.example.jonta3.models.DadosInvalidosException;

import org.junit.Test;

/**
 * Testes unitários JUnit para validar as regras de negócio de {@link ClienteValidador},
 * vinculados aos requisitos funcionais do sistema.
 */
public class ClienteValidadorTest {

    /**
     * Ligado ao RF06 (Validação de Nome Obrigatório).
     */
    @Test
    public void deveLancarExcecaoQuandoNomeForVazio() {
        DadosInvalidosException ex = assertThrows(
                DadosInvalidosException.class,
                () -> ClienteValidador.validar("", "75999998888")
        );
        assertEquals("O aventureiro precisa declarar um nome antes de selar o pacto!", ex.getMessage());
    }

    /**
     * Ligado ao RF06 (Validação de Tamanho Mínimo do Nome).
     */
    @Test
    public void deveLancarExcecaoQuandoNomeTiverMenosDeTresLetras() {
        DadosInvalidosException ex = assertThrows(
                DadosInvalidosException.class,
                () -> ClienteValidador.validar("Al", "75999998888")
        );
        assertEquals("O nome do viajante deve ter pelo menos 3 letras.", ex.getMessage());
    }

    /**
     * Ligado ao RF06 (Validação de Quantidade Mínima de Dígitos no Telefone).
     */
    @Test
    public void deveLancarExcecaoQuandoTelefoneTiverMenosDeOitoDigitos() {
        DadosInvalidosException ex = assertThrows(
                DadosInvalidosException.class,
                () -> ClienteValidador.validar("Aragorn", "(75) 1234-5")
        );
        assertEquals("O contato do mensageiro está curto demais (mínimo 8 dígitos).", ex.getMessage());
    }

    /**
     * Ligado ao RF01 e RF04 (Validação bem-sucedida para cadastro e edição).
     */
    @Test
    public void deveValidarComSucessoQuandoDadosForemValidos() throws DadosInvalidosException {
        ClienteValidador.validar("Geralt de Rivia", "(75) 99876-5432");
    }
}