package com.example.quizz_moviles;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.Switch;
import androidx.appcompat.app.AppCompatActivity;

public class SettingsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        // --- ICONO HOME ---
        ImageView homeIcon = findViewById(R.id.homeIcon);
        homeIcon.setOnClickListener(v -> {
            Intent intent = new Intent(SettingsActivity.this, homeActivity.class);
            startActivity(intent);
            finish();
        });

        SeekBar volumeSeekBar = findViewById(R.id.volumeSeekBar);
        Switch muteSwitch = findViewById(R.id.muteSwitch);

        if (volumeSeekBar != null && muteSwitch != null) {

            // -----------------------------------------------------------
            // 1. SINCRONIZACIÓN INICIAL (Esto arregla tu problema)
            // -----------------------------------------------------------

            // Recuperamos cómo estaba el volumen real (ej: 0.8) y lo pasamos a la barra (80)
            int volumenGuardado = (int) (MusicManager.getVolume() * 100);
            volumeSeekBar.setProgress(volumenGuardado);

            // Recuperamos si estaba silenciado
            boolean estaSilenciado = MusicManager.isMuted();
            muteSwitch.setChecked(estaSilenciado);

            // Si estaba silenciado, bloqueamos la barra visualmente nada más entrar
            volumeSeekBar.setEnabled(!estaSilenciado);
            volumeSeekBar.setAlpha(estaSilenciado ? 0.5f : 1.0f);

            // -----------------------------------------------------------
            // 2. LISTENERS (Lo que pasa cuando tocas)
            // -----------------------------------------------------------

            // Listener de la barra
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

            // Listener del Switch
            muteSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
                MusicManager.setMute(isChecked);

                // Bloquear/Desbloquear barra
                volumeSeekBar.setEnabled(!isChecked);
                volumeSeekBar.setAlpha(isChecked ? 0.5f : 1.0f);
            });
        }
    }
}