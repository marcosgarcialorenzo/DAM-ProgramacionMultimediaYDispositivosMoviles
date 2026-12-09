package com.example.practica1;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Referencias a los componentes visuales de activity_main.xml.
    private TextView tvGameOver;
    private Button btnFeedback;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Carga el layout XML que contiene el texto animado y el boton.
        setContentView(R.layout.activity_main);

        // findViewById busca cada componente por el id definido en el XML.
        tvGameOver = findViewById(R.id.tvGameOver);
        btnFeedback = findViewById(R.id.btnFeedback);

        // loadAnimation crea una animacion a partir del archivo res/anim/animacion.xml.
        Animation miAnimacion = AnimationUtils.loadAnimation(this, R.anim.animacion);
        // Al terminar, comienza de nuevo desde el estado inicial.
        miAnimacion.setRepeatMode(Animation.RESTART);
        // INFINITE hace que el movimiento se repita continuamente.
        miAnimacion.setRepeatCount(Animation.INFINITE);
        // Aplica la animacion al TextView "GAME OVER".
        tvGameOver.startAnimation(miAnimacion);

        // Listener que se ejecuta al pulsar el boton "Ir a Feedback".
        btnFeedback.setOnClickListener(v -> {
            // El Intent indica que queremos abrir la segunda actividad.
            Intent intent = new Intent(MainActivity.this, MainActivity2.class);
            startActivity(intent);
        });
    }
}