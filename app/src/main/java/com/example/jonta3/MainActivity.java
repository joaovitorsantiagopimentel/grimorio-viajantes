package com.example.jonta3;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.jonta3.models.ClienteValidador;
import com.example.jonta3.models.DadosInvalidosException;
import com.example.jonta3.repositories.ClienteDAO;

/**
 * Tela principal do aplicativo responsável pelo cadastro de novos viajantes
 * e pela listagem dos registros salvos no banco de dados.
 */
public class MainActivity extends AppCompatActivity {

    private EditText editNome;
    private EditText telefone;
    private Button btnSalvar;
    private TextView txtMensagemPacto;
    private ClienteAdapter adapter;
    private ClienteDAO dao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        dao = new ClienteDAO(this);
        editNome = findViewById(R.id.editNome);
        telefone = findViewById(R.id.telefone);
        btnSalvar = findViewById(R.id.btnSalvar);
        txtMensagemPacto = findViewById(R.id.txtMensagemPacto);

        // Configura o RecyclerView e a navegação por Intent explícita para a tela de detalhes
        RecyclerView rv = findViewById(R.id.rvClientes);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ClienteAdapter(dao.listar(), cliente -> {
            Intent intent = new Intent(MainActivity.this, DetalhesActivity.class);
            intent.putExtra("CLIENTE_ID", cliente.getId());
            startActivity(intent);
        });
        rv.setAdapter(adapter);

        btnSalvar.setOnClickListener(v -> salvarNovoViajante());
    }

    /**
     * Valida os campos digitados e persiste o novo viajante no banco de dados.
     */
    private void salvarNovoViajante() {
        String nome = editNome.getText().toString();
        String tel = telefone.getText().toString();

        try {
            ClienteValidador.validar(nome, tel);

            boolean salvou = dao.adicionar(nome.trim(), tel.trim());
            if (salvou) {
                adapter.atualizar(dao.listar());
                exibirFeedback("⚔ Pacto selado! Viajante registrado. ⚔", "#D4AF37", Toast.LENGTH_SHORT);
                editNome.setText("");
                telefone.setText("");
                Log.d("LISTA", "Total: " + dao.listar().size());
            } else {
                exibirFeedback("† Falha ao gravar no grimório (erro no banco). †", "#B22222", Toast.LENGTH_LONG);
            }
        } catch (DadosInvalidosException e) {
            exibirFeedback("† " + e.getMessage() + " †", "#B22222", Toast.LENGTH_LONG);
        }
    }

    /**
     * Exibe mensagem de feedback tanto no TextView do altar quanto em um Toast.
     */
    private void exibirFeedback(String mensagem, String corHex, int duracaoToast) {
        txtMensagemPacto.setTextColor(Color.parseColor(corHex));
        txtMensagemPacto.setText(mensagem);
        txtMensagemPacto.setVisibility(View.VISIBLE);
        Toast.makeText(this, mensagem.replace("† ", "").replace(" †", ""), duracaoToast).show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Recarrega a lista ao retornar da tela de detalhes (após edição ou exclusão)
        adapter.atualizar(dao.listar());
    }
}