package com.example.senselife;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class cadastro extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro);

        EditText nome = findViewById(R.id.edtNome);
        EditText email = findViewById(R.id.edtEmail);
        EditText senha = findViewById(R.id.edtSenha);
        Button btn = findViewById(R.id.btnCadastrar);
        FitDAO dao = new FitDAO();

        btn.setOnClickListener(v -> {
            long res = dao.cadastrarUsuario(nome.getText().toString(), email.getText().toString(), senha.getText().toString());
            if (res > 0) {
                Toast.makeText(this, "Cadastrado com Sucesso!", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Erro ao cadastrar!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}