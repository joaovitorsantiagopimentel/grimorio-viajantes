package com.example.jonta3.repositories;

import com.example.jonta3.models.Cliente;

import java.util.ArrayList;
import java.util.List;

public class ClienteRepositorio {
    private final List<Cliente> lista = new ArrayList<>();
    private int proximoID = 1;

    public void adicionar(String nome, String telefone){
        lista.add(new Cliente(proximoID++, nome, telefone));
    }

    public List<Cliente> listar(){
        return new ArrayList<>(lista);
    }
}
