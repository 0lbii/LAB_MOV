package com.example.quizz_moviles;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

public class UserManualActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {


        super.onCreate(savedInstanceState);
        setContentView(R.layout.usermanualactivity);

        // 2. Encuentra el ImageView del icono de la casa por su ID
        ImageView homeIcon = findViewById(R.id.homeIcon);

        // 3. Configura el listener para que reaccione al clic
        homeIcon.setOnClickListener(v -> {
            // Crea un Intent para volver a la homeActivity
            Intent intent = new Intent(UserManualActivity.this, homeActivity.class);
            startActivity(intent);
            // Opcional pero recomendado: Cierra la pantalla del manual para que no se quede en el historial de navegación
            finish();
        });
    }
}
