package com.example.senselife;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;

public class MeusTreinos extends AppCompatActivity {
    private int userId;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_meus_treinos);
        findViewById(R.id.btnvoltar).setOnClickListener(view -> abriTela(Home.class));
        int userId = getIntent().getIntExtra("USER_ID", 0);
        ListView list = findViewById(R.id.listTreinos);
        FitDAO dao = new FitDAO();

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, dao.getCargasFormatadas(userId));
        list.setAdapter(adapter);
    }
    private void abriTela(Class<?> cls) {
        Intent it = new Intent(this, cls);
        it.putExtra("USER_ID", userId);
        startActivity(it);
    }
}