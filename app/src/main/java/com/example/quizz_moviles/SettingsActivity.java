package com.example.quizz_moviles;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button; // Importante
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.Switch;
import androidx.appcompat.app.AppCompatActivity;

public class SettingsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        // --- 1. ICONO HOME ---
        ImageView homeIcon = findViewById(R.id.homeIcon);
        homeIcon.setOnClickListener(v -> {
            Intent intent = new Intent(SettingsActivity.this, homeActivity.class);
            startActivity(intent);
            finish();
        });

        // --- 2. LOGICA DE AUDIO (VOLUMEN Y SILENCIO) ---
        SeekBar volumeSeekBar = findViewById(R.id.volumeSeekBar);
        @SuppressLint("UseSwitchCompatOrMaterialCode") Switch muteSwitch = findViewById(R.id.muteSwitch);

        if (volumeSeekBar != null && muteSwitch != null) {

            // Sincronización inicial
            int volumenGuardado = (int) (MusicManager.getVolume() * 100);
            volumeSeekBar.setProgress(volumenGuardado);

            boolean estaSilenciado = MusicManager.isMuted();
            muteSwitch.setChecked(estaSilenciado);

            volumeSeekBar.setEnabled(!estaSilenciado);
            volumeSeekBar.setAlpha(estaSilenciado ? 0.5f : 1.0f);

            // Listeners
            volumeSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
                @Override
                public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                    float volume = progress / 100f;
                    MusicManager.setVolume(volume);
                }
                @Override
                public void onStartTrackingTouch(SeekBar seekBar) {}
                @Override
                public void onStopTrackingTouch(SeekBar seekBar) {}
            });

            muteSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
                MusicManager.setMute(isChecked);
                volumeSeekBar.setEnabled(!isChecked);
                volumeSeekBar.setAlpha(isChecked ? 0.5f : 1.0f);
            });
        }



        Button btnShare = findViewById(R.id.btnShare);

        if (btnShare != null) {
            btnShare.setOnClickListener(v -> {
                Intent sendIntent = new Intent();
                sendIntent.setAction(Intent.ACTION_SEND);
                sendIntent.putExtra(Intent.EXTRA_TEXT, "¡Hola! He conseguido una puntuación genial en QuizMovil. ¿Te atreves a superarme?");
                sendIntent.setType("text/plain");

                Intent shareIntent = Intent.createChooser(sendIntent, "Compartir vía...");
                startActivity(shareIntent);
            });
        }
    }
}