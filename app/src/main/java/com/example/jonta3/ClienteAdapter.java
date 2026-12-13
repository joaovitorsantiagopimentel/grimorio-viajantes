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

/**
 * Adapter responsável por vincular a lista de objetos {@link Cliente}
 * aos itens visuais do {@link RecyclerView}.
 */
public class ClienteAdapter extends RecyclerView.Adapter<ClienteAdapter.ClienteHolder> {

    /**
     * Interface de callback para tratar o clique em um item da lista.
     */
    public interface OnItemClickListener {
        void onItemClick(Cliente cliente);
    }

    private final List<Cliente> dados = new ArrayList<>();
    private final OnItemClickListener listener;

    /**
     * Inicializa o adapter com a lista inicial de viajantes e o ouvinte de clique.
     *
     * @param iniciais Lista inicial carregada do banco.
     * @param listener Ação executada ao tocar em um item.
     */
    public ClienteAdapter(List<Cliente> iniciais, OnItemClickListener listener) {
        this.dados.addAll(iniciais);
        this.listener = listener;
    }

    /**
     * Atualiza os dados exibidos na lista e notifica o RecyclerView para redesenhar os itens.
     *
     * @param novos Nova lista de viajantes.
     */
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

        h.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(c);
            }
        });
    }

    @Override
    public int getItemCount() {
        return dados.size();
    }

    /**
     * ViewHolder que mantém as referências das views de cada item da lista.
     */
    static class ClienteHolder extends RecyclerView.ViewHolder {
        final TextView tvNome, tvTelefone;

        ClienteHolder(View itemView) {
            super(itemView);
            tvNome = itemView.findViewById(R.id.tvNome);
            tvTelefone = itemView.findViewById(R.id.tvTelefone);
        }
    }
}