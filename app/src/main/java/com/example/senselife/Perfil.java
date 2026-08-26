package com.example.senselife;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class Perfil extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_perfil);

        int userId = getIntent().getIntExtra("USER_ID", 0);
        EditText peso = findViewById(R.id.edtPeso);
        EditText altura = findViewById(R.id.edtAltura);
        EditText idade = findViewById(R.id.edtIdade);
        EditText sexo = findViewById(R.id.edtSexo);
        Button btn = findViewById(R.id.btnSalvarBio);
        FitDAO dao = new FitDAO();

        btn.setOnClickListener(v -> {
            boolean ok = dao.atualizarBiometria(
                    userId,
                    Double.parseDouble(peso.getText().toString()),
                    Double.parseDouble(altura.getText().toString()),
                    Integer.parseInt(idade.getText().toString()),
                    sexo.getText().toString()
            );
            Toast.makeText(this, ok ? "Perfil Atualizado!" : "Erro ao atualizar!", Toast.LENGTH_SHORT).show();
            if (ok) finish();
        });
    }
}