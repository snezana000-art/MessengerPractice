package com.example.user;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;

public class LoadedUserDataActivity extends AppCompatActivity {

    private MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_loaded_user_data);

        // Музыка
        mediaPlayer = MediaPlayer.create(this, R.raw.loading_music);
        if (mediaPlayer != null) {
            mediaPlayer.setLooping(true);
            mediaPlayer.start();
        }

        // Таймер на 3 секунды (3000 мс)
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                // Переходим в MainActivity (к списку пользователей)
                Intent intent = new Intent(LoadedUserDataActivity.this, MainActivity.class);
                startActivity(intent);
                finish(); // Закрываем экран загрузки
            }
        }, 3000); // 3 секунды задержки
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Обязательно останавливаем музыку
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}