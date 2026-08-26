package com.example.senselife;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

public class Historico extends AppCompatActivity {
    private FitDAO dao;
    private int userId;
    private ListView list;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_historico);

        userId = getIntent().getIntExtra("USER_ID", -1);
        list = findViewById(R.id.listHistorico);
        findViewById(R.id.btnvoltar).setOnClickListener(view -> abriTela(Home.class));
        dao = new FitDAO();

        carregarLista();

        list.setOnItemClickListener((parent, view, position, id) -> {
            String item = (String) parent.getItemAtPosition(position);
            int idCarga = Integer.parseInt(item.split(" - ")[0]);

            new AlertDialog.Builder(this)
                    .setTitle("Excluir Registro")
                    .setMessage("Deseja apagar este treino do histórico?")
                    .setPositiveButton("Sim", (dialog, which) -> {
                        dao.deletarCarga(idCarga);
                        Toast.makeText(this, "Registro Excluído!", Toast.LENGTH_SHORT).show();
                        carregarLista();
                    })
                    .setNegativeButton("Não", null)
                    .show();
        });
    }

    private void carregarLista() {
        List<String> dados = dao.getCargasFormatadas(userId);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, dados);
        list.setAdapter(adapter);
    }
    private void abriTela(Class<?> cls) {
        Intent it = new Intent(this, cls);
        it.putExtra("USER_ID", userId);
        startActivity(it);
    }
}
