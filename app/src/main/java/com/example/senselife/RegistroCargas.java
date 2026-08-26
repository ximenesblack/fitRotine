package com.example.senselife;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RegistroCargas extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro_cargas);

        int userId = getIntent().getIntExtra("USER_ID", 0);
        EditText ex = findViewById(R.id.edtExercicio);
        EditText carga = findViewById(R.id.edtCarga);
        EditText reps = findViewById(R.id.edtReps);
        Button btn = findViewById(R.id.btnSalvarCarga);
        FitDAO dao = new FitDAO();

        btn.setOnClickListener(v -> {
            Log.d("DEBUG_CARGA", "ID enviado para o banco: " + userId);

            // 1. Evita tentar salvar se o ID não veio da tela anterior
            if (userId == 0) {
                Toast.makeText(this, "Erro: Sessão do usuário inválida!", Toast.LENGTH_SHORT).show();
                return;
            }

            String nomeExercicio = ex.getText().toString().trim();
            String txtCarga = carga.getText().toString().trim();
            String txtReps = reps.getText().toString().trim();

            // 2. Valida se os campos estão preenchidos
            if (nomeExercicio.isEmpty() || txtCarga.isEmpty() || txtReps.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                double valorCarga = Double.parseDouble(txtCarga);
                int valorReps = Integer.parseInt(txtReps);

                long ok = dao.cadastrarCarga(userId, nomeExercicio, valorCarga, valorReps);

                if (ok >= 0) {
                    Toast.makeText(this, "Carga registrada!", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(this, "Erro ao salvar no banco!", Toast.LENGTH_SHORT).show();
                }
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Insira valores numéricos válidos!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}