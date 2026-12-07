package com.example.jonta3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.jonta3.models.Cliente;

import java.util.ArrayList;
import java.util.List;

public class ClienteAdapter extends RecyclerView.Adapter<ClienteAdapter.ClienteHolder> {

    private final List<Cliente> dados = new ArrayList<>();

    public ClienteAdapter(List<Cliente> iniciais) {
        dados.addAll(iniciais);
    }

    public void atualizar(List<Cliente> novos) {
        dados.clear();
        dados.addAll(novos);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ClienteHolder onCreateViewHolder(@NonNull ViewGroup pai, int tipo) {
        View v = LayoutInflater.from(pai.getContext())
                .inflate(R.layout.item_cliente, pai, false);
        return new ClienteHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ClienteHolder h, int posicao) {
        Cliente c = dados.get(posicao);
        h.tvNome.setText("⚔ #" + c.getId() + " - " + c.getNome());
        h.tvTelefone.setText("Corvo: " + c.getTelefone());
    }

    @Override
    public int getItemCount() {
        return dados.size();
    }

    static class ClienteHolder extends RecyclerView.ViewHolder {
        final TextView tvNome, tvTelefone;

        ClienteHolder(View itemView) {
            super(itemView);
            tvNome = itemView.findViewById(R.id.tvNome);
            tvTelefone = itemView.findViewById(R.id.tvTelefone);
        }
    }
}