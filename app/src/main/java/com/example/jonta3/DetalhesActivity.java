package com.example.jonta3;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.jonta3.models.Cliente;
import com.example.jonta3.models.ClienteValidador;
import com.example.jonta3.models.DadosInvalidosException;
import com.example.jonta3.repositories.ClienteDAO;

/**
 * Tela secundária responsável por exibir, editar e excluir
 * os dados de um viajante específico selecionado na lista principal.
 */
public class DetalhesActivity extends AppCompatActivity {

    private EditText editNomeDetalhes;
    private EditText editTelefoneDetalhes;
    private TextView txtIdViajante;
    private ClienteDAO dao;
    private int clienteId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_detalhes);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        dao = new ClienteDAO(this);
        txtIdViajante = findViewById(R.id.txtIdViajante);
        editNomeDetalhes = findViewById(R.id.editNomeDetalhes);
        editTelefoneDetalhes = findViewById(R.id.editTelefoneDetalhes);
        Button btnAtualizar = findViewById(R.id.btnAtualizar);
        Button btnExcluir = findViewById(R.id.btnExcluir);
        Button btnVoltar = findViewById(R.id.btnVoltar);

        // Recupera o ID enviado pela MainActivity via Intent explícita
        clienteId = getIntent().getIntExtra("CLIENTE_ID", -1);
        carregarDadosViajante();

        btnAtualizar.setOnClickListener(v -> salvarAlteracoes());
        btnExcluir.setOnClickListener(v -> confirmarExclusao());
        btnVoltar.setOnClickListener(v -> finish());
    }

    /**
     * Busca o viajante pelo ID no banco de dados e preenche os campos na tela.
     */
    private void carregarDadosViajante() {
        if (clienteId == -1) {
            Toast.makeText(this, "Viajante não identificado.", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        Cliente cliente = dao.buscarPorId(clienteId);
        if (cliente == null) {
            Toast.makeText(this, "Registro não encontrado no grimório.", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        txtIdViajante.setText("Selo #" + cliente.getId());
        editNomeDetalhes.setText(cliente.getNome());
        editTelefoneDetalhes.setText(cliente.getTelefone());
    }

    /**
     * Valida os novos dados informados e atualiza o registro no banco de dados.
     */
    private void salvarAlteracoes() {
        String novoNome = editNomeDetalhes.getText().toString();
        String novoTel = editTelefoneDetalhes.getText().toString();

        try {
            ClienteValidador.validar(novoNome, novoTel);
            boolean atualizado = dao.atualizar(clienteId, novoNome.trim(), novoTel.trim());

            if (atualizado) {
                Toast.makeText(this, "Pacto atualizado com sucesso!", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Erro ao atualizar registro no banco.", Toast.LENGTH_LONG).show();
            }
        } catch (DadosInvalidosException e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    /**
     * Exibe caixa de diálogo solicitando confirmação antes de excluir o registro.
     */
    private void confirmarExclusao() {
        new AlertDialog.Builder(this)
                .setTitle("Queimar Registro")
                .setMessage("Deseja realmente apagar este viajante do grimório para sempre?")
                .setPositiveButton("Sim, queimar", (dialog, which) -> executarExclusao())
                .setNegativeButton("Cancelar", null)
                .show();
    }

    /**
     * Executa a exclusão definitiva do viajante no banco de dados.
     */
    private void executarExclusao() {
        boolean excluido = dao.excluir(clienteId);
        if (excluido) {
            Toast.makeText(this, "Registro queimado do grimório.", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Falha ao excluir registro do banco.", Toast.LENGTH_LONG).show();
        }
    }
}