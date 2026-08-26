package com.example.senselife;
import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class Login extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        EditText email = findViewById(R.id.edtEmail);
        EditText senha = findViewById(R.id.edtSenha);
        Button btnLogin = findViewById(R.id.btnLogin);
        TextView txtCad = findViewById(R.id.txtCadastrar);
        FitDAO dao = new FitDAO();

        btnLogin.setOnClickListener(v -> {
            int id = dao.autenticar(email.getText().toString(), senha.getText().toString());
            if (id > 0) {
                Intent intent = new Intent(Login.this, Home.class);
                intent.putExtra("USER_ID", id); // Passa o ID correto para a Home
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(this, "Usuário ou senha incorretos!", Toast.LENGTH_SHORT).show();
            }
        });

        txtCad.setOnClickListener(v -> startActivity(new Intent(this, cadastro.class)));
    }
}