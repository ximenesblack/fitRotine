package com.example.senselife;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class RotinaSono extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rotina_sono);

        int userId = getIntent().getIntExtra("USER_ID", 0);
        EditText dormir = findViewById(R.id.edtDormir);
        EditText acordar = findViewById(R.id.edtAcordar);
        Button btn = findViewById(R.id.btnSalvarSono);
        FitDAO dao = new FitDAO();

        btn.setOnClickListener(v -> {
            dao.salvarSono(userId, dormir.getText().toString(), acordar.getText().toString());
            Toast.makeText(this, "Horários salvos!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}