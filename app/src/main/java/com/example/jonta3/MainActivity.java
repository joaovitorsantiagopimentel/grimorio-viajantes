package com.example.jonta3;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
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
import android.graphics.Color;
import android.view.View;
import android.widget.TextView;
import com.example.jonta3.repositories.ClienteRepositorio;

public class MainActivity extends AppCompatActivity {

    private EditText editNome;
    private EditText telefone;
    private Button btnSalvar;
    private TextView txtMensagemPacto;
    private ClienteAdapter adapter;
    private final ClienteRepositorio repo =
            new ClienteRepositorio();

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

        editNome = findViewById(R.id.editNome);
        telefone = findViewById(R.id.telefone);
        btnSalvar = findViewById(R.id.btnSalvar);
        txtMensagemPacto = findViewById(R.id.txtMensagemPacto);
        RecyclerView rv = findViewById(R.id.rvClientes);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ClienteAdapter(repo.listar());
        rv.setAdapter(adapter);



        btnSalvar.setOnClickListener(v -> {
            String nome = editNome.getText().toString();
            String tel = telefone.getText().toString();

            try {
                ClienteValidador.validar(nome,tel);
                repo.adicionar(nome.trim(), tel.trim());
                adapter.atualizar(repo.listar());
                txtMensagemPacto.setTextColor(Color.parseColor("#D4AF37"));
                txtMensagemPacto.setText("⚔ Pacto selado! Viajante registrado. ⚔");
                txtMensagemPacto.setVisibility(View.VISIBLE);
                Toast.makeText(this, "Pacto selado! Viajante registrado.", Toast.LENGTH_SHORT).show();
                editNome.setText("");
                telefone.setText("");
                Log.d("LISTA", "Total: " + repo.listar().size());

            }catch (DadosInvalidosException e){
                txtMensagemPacto.setTextColor(Color.parseColor("#B22222"));
                txtMensagemPacto.setText("† " + e.getMessage() + " †");
                txtMensagemPacto.setVisibility(View.VISIBLE);
                Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}