package com.example.jonta3.repositories;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/**
 * Classe auxiliar responsável pela criação e atualização
 * do banco de dados SQLite local do aplicativo.
 */
public class DBHelper extends SQLiteOpenHelper {

    /**
     * Inicializa o gerenciador do banco de dados.
     *
     * @param context Contexto da aplicação.
     */
    public DBHelper(Context context) {
        super(context, "clientes.db", null, 1);
    }

    /**
     * Cria a tabela na primeira execução do banco de dados.
     *
     * @param db Instância do banco de dados SQLite.
     */
    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE cliente ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "nome TEXT NOT NULL,"
                + "telefone TEXT NOT NULL)");
    }

    /**
     * Atualiza o esquema do banco de dados quando a versão é incrementada.
     *
     * @param db     Instância do banco de dados SQLite.
     * @param antiga Número da versão anterior do banco.
     * @param nova   Número da nova versão do banco.
     */
    @Override
    public void onUpgrade(SQLiteDatabase db, int antiga, int nova) {
        db.execSQL("DROP TABLE IF EXISTS cliente");
        onCreate(db);
    }
}