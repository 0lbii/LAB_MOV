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

        ImageView homeIcon = findViewById(R.id.homeIcon);

        // Configura el listener para que reaccione al clic
        homeIcon.setOnClickListener(v -> {

            Intent intent = new Intent(UserManualActivity.this, homeActivity.class);
            startActivity(intent);
            finish();
        });
    }
}
