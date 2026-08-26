package com.example.senselife;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class Home extends AppCompatActivity {
    private int userId;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        userId = getIntent().getIntExtra("USER_ID", -1);

        findViewById(R.id.btnPerfil).setOnClickListener(v -> abriTela(Perfil.class));
        findViewById(R.id.btnNutricao).setOnClickListener(v -> abriTela(CalculoNutricional.class));
        findViewById(R.id.btnSono).setOnClickListener(v -> abriTela(RotinaSono.class));
        findViewById(R.id.btnTreinos).setOnClickListener(v -> abriTela(MeusTreinos.class));
       // findViewById(R.id.btnCargas).setOnClickListener(v -> abriTela(RegistroCargas.class));
        findViewById(R.id.btnHistorico).setOnClickListener(v -> abriTela(Historico.class));
        findViewById(R.id.btnSair).setOnClickListener(view -> abriTela(Login.class));
        Button btnCargas = findViewById(R.id.btnCargas);
        btnCargas.setOnClickListener(v -> {
            Intent intent = new Intent(Home.this, RegistroCargas.class);
            intent.putExtra("USER_ID", userId); // Repassa o ID recebido para a tela de cargas
            startActivity(intent);
        });
    }

    private void abriTela(Class<?> cls) {
        Intent it = new Intent(this, cls);
        it.putExtra("USER_ID", userId);
        startActivity(it);
    }
}