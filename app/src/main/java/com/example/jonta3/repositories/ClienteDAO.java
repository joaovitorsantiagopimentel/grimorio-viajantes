package com.example.jonta3.repositories;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.example.jonta3.models.Cliente;

import java.util.ArrayList;
import java.util.List;

/**
 * Objeto de Acesso a Dados (DAO) responsável pelas operações CRUD da entidade
 * no banco de dados SQLite, garantindo consultas parametrizadas e tratamento de falhas.
 */
public class ClienteDAO {
    private static final String TAG = "ClienteDAO";
    private final DBHelper helper;

    /**
     * Construtor do DAO que inicializa a conexão com o  DBHelper.
     *
     * @param context Contexto da aplicação ou Activity.
     */
    public ClienteDAO(Context context) {
        helper = new DBHelper(context);
    }

    /**
     * Insere um novo viajante no banco de dados SQLite.
     *
     * @param nome     Nome previamente validado do viajante.
     * @param telefone Telefone previamente validado do viajante.
     * @return {@code true} se o registro foi inserido com sucesso; {@code false} em caso de erro no banco.
     */
    public boolean adicionar(String nome, String telefone) {
        SQLiteDatabase db = null;
        try {
            ContentValues v = new ContentValues();
            v.put("nome", nome);
            v.put("telefone", telefone);

            db = helper.getWritableDatabase();
            long resultado = db.insertOrThrow("cliente", null, v);
            return resultado != -1;
        } catch (SQLException e) {
            Log.e(TAG, "Erro ao inserir viajante no banco: " + e.getMessage(), e);
            return false;
        } finally {
            if (db != null && db.isOpen()) {
                db.close();
            }
        }
    }

    /**
     * Consulta e retorna todos os viajantes cadastrados, ordenados alfabeticamente pelo nome.
     *
     * @return Lista de objetos {@link Cliente}. Retorna uma lista vazia se não houver registros ou ocorrer falha.
     */
    public List<Cliente> listar() {
        List<Cliente> lista = new ArrayList<>();
        SQLiteDatabase db = null;
        Cursor c = null;
        try {
            db = helper.getReadableDatabase();
            c = db.rawQuery("SELECT id, nome, telefone FROM cliente ORDER BY nome", null);

            while (c.moveToNext()) {
                lista.add(new Cliente(c.getInt(0), c.getString(1), c.getString(2)));
            }
        } catch (Exception e) {
            Log.e(TAG, "Erro ao listar viajantes: " + e.getMessage(), e);
        } finally {
            if (c != null) {
                c.close();
            }
            if (db != null && db.isOpen()) {
                db.close();
            }
        }
        return lista;
    }

    /**
     * Busca um viajante específico pelo seu identificador único (chave primária).
     *
     * @param id Identificador único do viajante.
     * @return Objeto {@link Cliente} encontrado, ou {@code null} caso não exista ou ocorra falha.
     */
    public Cliente buscarPorId(int id) {
        SQLiteDatabase db = null;
        Cursor c = null;
        try {
            db = helper.getReadableDatabase();
            c = db.rawQuery(
                    "SELECT id, nome, telefone FROM cliente WHERE id = ?",
                    new String[]{String.valueOf(id)}
            );
            if (c.moveToFirst()) {
                return new Cliente(c.getInt(0), c.getString(1), c.getString(2));
            }
        } catch (SQLException e) {
            Log.e(TAG, "Erro ao buscar viajante por ID (" + id + "): " + e.getMessage(), e);
        } finally {
            if (c != null) {
                c.close();
            }
            if (db != null && db.isOpen()) {
                db.close();
            }
        }
        return null;
    }

    /**
     * Atualiza os dados (nome e telefone) de um viajante já cadastrado.
     *
     * @param id       Identificador do viajante a ser atualizado.
     * @param nome     Novo nome previamente validado.
     * @param telefone Novo telefone previamente validado.
     * @return {@code true} se ao menos um registro foi atualizado; {@code false} em caso de falha.
     */
    public boolean atualizar(int id, String nome, String telefone) {
        SQLiteDatabase db = null;
        try {
            ContentValues v = new ContentValues();
            v.put("nome", nome);
            v.put("telefone", telefone);

            db = helper.getWritableDatabase();
            int linhasAfetadas = db.update(
                    "cliente",
                    v,
                    "id = ?",
                    new String[]{String.valueOf(id)}
            );
            return linhasAfetadas > 0;
        } catch (SQLException e) {
            Log.e(TAG, "Erro ao atualizar viajante ID (" + id + "): " + e.getMessage(), e);
            return false;
        } finally {
            if (db != null && db.isOpen()) {
                db.close();
            }
        }
    }

    /**
     * Remove permanentemente um viajante do banco de dados pelo seu identificador.
     *
     * @param id Identificador do viajante a ser excluído.
     * @return {@code true} se o registro foi excluído com sucesso; {@code false} em caso de falha.
     */
    public boolean excluir(int id) {
        SQLiteDatabase db = null;
        try {
            db = helper.getWritableDatabase();
            int linhasExcluidas = db.delete(
                    "cliente",
                    "id = ?",
                    new String[]{String.valueOf(id)}
            );
            return linhasExcluidas > 0;
        } catch (SQLException e) {
            Log.e(TAG, "Erro ao excluir viajante ID (" + id + "): " + e.getMessage(), e);
            return false;
        } finally {
            if (db != null && db.isOpen()) {
                db.close();
            }
        }
    }
}