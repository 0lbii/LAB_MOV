package com.example.quizz_moviles;

import android.content.Context;
import android.media.MediaPlayer;

public class MusicManager {
    private static MediaPlayer mediaPlayer;
    private static float currentVolume = 0.5f;
    private static boolean isMuted = false;

    public static void startMusic(Context context, int musicResId) {
        if (mediaPlayer == null) {
            mediaPlayer = MediaPlayer.create(context, musicResId);
            mediaPlayer.setLooping(true);
            updateVolume();
            mediaPlayer.start();
        } else if (!mediaPlayer.isPlaying()) {
            mediaPlayer.start();
        }
    }

    public static void setVolume(float volume) {
        currentVolume = volume;
        updateVolume();
    }

    public static void setMute(boolean mute) {
        isMuted = mute;
        updateVolume();
    }

    private static void updateVolume() {
        if (mediaPlayer != null) {
            if (isMuted) {
                mediaPlayer.setVolume(0, 0);
            } else {
                mediaPlayer.setVolume(currentVolume, currentVolume);
            }
        }
    }

    // --- NUEVOS MÉTODOS PARA SINCRONIZAR LA PANTALLA ---
    public static boolean isMuted() {
        return isMuted;
    }

    public static float getVolume() {
        return currentVolume;
    }
}
