package com.example.jonta3;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import com.example.jonta3.models.ClienteValidador;
import com.example.jonta3.models.DadosInvalidosException;

import org.junit.Test;

public class ClienteValidadorTest {

    // Ligado ao RF01 / Regra de Validação de Nome Obrigatório
    @Test
    public void deveLancarExcecaoQuandoNomeForVazio() {
        DadosInvalidosException ex = assertThrows(
                DadosInvalidosException.class,
                () -> ClienteValidador.validar("", "75999998888")
        );
        assertEquals("O aventureiro precisa declarar um nome antes de selar o pacto!", ex.getMessage());
    }

    // Ligado ao RF02 / Regra de Tamanho Mínimo do Nome
    public void deveLancarExcecaoQuandoNomeTiverMenosDeTresLetras() {
        DadosInvalidosException ex = assertThrows(
                DadosInvalidosException.class,
                () -> ClienteValidador.validar("Al", "75999998888")
        );
        assertEquals("O nome do viajante deve ter pelo menos 3 letras.", ex.getMessage());
    }

    // Ligado ao RF03 / Regra de Quantidade Mínima de Dígitos no Telefone
    @Test
    public void deveLancarExcecaoQuandoTelefoneTiverMenosDeOitoDigitos() {
        DadosInvalidosException ex = assertThrows(
                DadosInvalidosException.class,
                () -> ClienteValidador.validar("Aragorn", "(75) 1234-5")
        );
        assertEquals("O contato do mensageiro está curto demais (mínimo 8 dígitos).", ex.getMessage());
    }

    @Test
    public void deveValidarComSucessoQuandoDadosForemValidos() throws DadosInvalidosException {
        ClienteValidador.validar("Geralt de Rivia", "(75) 99876-5432");
    }
}
