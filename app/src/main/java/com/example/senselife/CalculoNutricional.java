package com.example.senselife;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class CalculoNutricional extends AppCompatActivity {
    @SuppressLint("MissingInflatedId")
    private int userId;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculo_nutricional);

        int userId = getIntent().getIntExtra("USER_ID", 0);
        TextView txt = findViewById(R.id.txtResultadoNutricao);
        findViewById(R.id.btnvoltar).setOnClickListener(view -> abriTela(Home.class));
        FitDAO dao = new FitDAO();
        FitDAO.UsuarioDTO user = dao.getUsuario(userId);

        if (user != null) {
            double peso = user.peso;
            double alturaCm = user.altura;
            double alturaM = alturaCm / 100.0;

            double pesoIdeal = 22 * (alturaM * alturaM);
            double tmb = 10 * peso + 6.25 * alturaCm - 5 * 25 + 5;
            double proteina = peso * 2.0;
            double gordura = peso * 0.9;
            double carboidrato = (tmb - (proteina * 4 + gordura * 9)) / 4.0;

            String res = String.format(
                    "Peso Ideal (IMC 22): %.1f kg\n\n" +
                            "Gasto Calorico (TMB): %.0f kcal\n\n" +
                            "Macronutrientes Diarios:\n" +
                            "• Proteinas: %.0fg\n" +
                            "• Carboidratos: %.0fg\n" +
                            "• Gorduras: %.0fg",
                    pesoIdeal, tmb, proteina, carboidrato, gordura
            );
            txt.setText(res);

            }
        }

    private void abriTela(Class<?> cls) {
        Intent it = new Intent(this, cls);
        it.putExtra("USER_ID", userId);
        startActivity(it);
    }
}
