package com.example.practica1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {

    // Referencia al boton que permite regresar a la pantalla anterior.
    private Button btnVolver;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Carga la pantalla del formulario de feedback.
        setContentView(R.layout.activity_main2);
        
        // Obtiene el boton definido con el id btnVolver en activity_main2.xml.
        btnVolver = findViewById(R.id.btnVolver);
        // Al pulsarlo, se crea un Intent para volver a abrir MainActivity.
        btnVolver.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity2.this, MainActivity.class);
            startActivity(intent);
        });
        // Alternativa comentada: finish() cerraria esta pagina y mostraria
        // automaticamente la pagina anterior si seguia abierta en la pila.
    }
}