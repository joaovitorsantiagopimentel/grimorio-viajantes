package com.example.jonta3.repositories; // mesmo pacote do DbHelper

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.jonta3.models.Cliente;

import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {
    private final DBHelper helper;

    public ClienteDAO(Context context) {
        helper = new DBHelper(context);
    }

    public void adicionar(String nome, String telefone) {
        ContentValues v = new ContentValues();
        v.put("nome", nome);
        v.put("telefone", telefone);

        SQLiteDatabase db = helper.getWritableDatabase();
        db.insert("cliente", null, v);
        db.close();
    }

    public List<Cliente> listar() {
        List<Cliente> lista = new ArrayList<>();
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor c = db.rawQuery(
                "SELECT id, nome, telefone FROM cliente ORDER BY nome", null);

        while (c.moveToNext()) {
            lista.add(new Cliente(c.getInt(0), c.getString(1), c.getString(2)));
        }
        c.close();
        db.close();
        return lista;
    }
}