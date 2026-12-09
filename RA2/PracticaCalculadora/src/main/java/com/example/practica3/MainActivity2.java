package com.example.practica3;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {

    // Variables usadas por las operaciones basicas y por la memoria.
    int num1 = 0;
    int num2 = 0;
    int memoria = 0;
    // Zona donde se muestran los numeros introducidos y el resultado.
    TextView tvPantalla;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Permite que la interfaz ocupe los bordes de la pantalla.
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main2);
        // Obtiene la pantalla y registra el menu contextual al mantenerla pulsada.
        tvPantalla = findViewById(R.id.tvPantalla);
        registerForContextMenu(tvPantalla);
        // La calculadora comienza mostrando cero.
        tvPantalla.setText(String.valueOf(memoria));

        // Cada boton de numero sustituye el cero inicial o añade su cifra a la pantalla.
        Button btn0 = findViewById(R.id.btn0);
        btn0.setOnClickListener(v -> tvPantalla.setText(tvPantalla.getText().toString().equals("0")
                ? "0" : tvPantalla.getText().toString() + "0"));
        Button btn1 = findViewById(R.id.btn1);
        btn1.setOnClickListener(v -> tvPantalla.setText(tvPantalla.getText().toString().equals("0")
                ? "1" : tvPantalla.getText().toString() + "1"));

        Button btn2 = findViewById(R.id.btn2);
        btn2.setOnClickListener(v -> tvPantalla.setText(tvPantalla.getText().toString().equals("0")
                ? "2" : tvPantalla.getText().toString() + "2"));

        Button btn3 = findViewById(R.id.btn3);
        btn3.setOnClickListener(v -> tvPantalla.setText(tvPantalla.getText().toString().equals("0")
                ? "3" : tvPantalla.getText().toString() + "3"));

        Button btn4 = findViewById(R.id.btn4);
        btn4.setOnClickListener(v -> tvPantalla.setText(tvPantalla.getText().toString().equals("0")
                ? "4" : tvPantalla.getText().toString() + "4"));

        Button btn5 = findViewById(R.id.btn5);
        btn5.setOnClickListener(v -> tvPantalla.setText(tvPantalla.getText().toString().equals("0")
                ? "5" : tvPantalla.getText().toString() + "5"));

        Button btn6 = findViewById(R.id.btn6);
        btn6.setOnClickListener(v -> tvPantalla.setText(tvPantalla.getText().toString().equals("0")
                ? "6" : tvPantalla.getText().toString() + "6"));

        Button btn7 = findViewById(R.id.btn7);
        btn7.setOnClickListener(v -> tvPantalla.setText(tvPantalla.getText().toString().equals("0")
                ? "7" : tvPantalla.getText().toString() + "7"));

        Button btn8 = findViewById(R.id.btn8);
        btn8.setOnClickListener(v -> tvPantalla.setText(tvPantalla.getText().toString().equals("0")
                ? "8" : tvPantalla.getText().toString() + "8"));

        Button btn9 = findViewById(R.id.btn9);
        btn9.setOnClickListener(v -> tvPantalla.setText(tvPantalla.getText().toString().equals("0")
                ? "9" : tvPantalla.getText().toString() + "9"));
        // C borra la pantalla.
        Button btnC = findViewById(R.id.btnC);
        btnC.setOnClickListener(v -> tvPantalla.setText("0"));
        // Los botones de operacion solo añaden el signo a la expresion mostrada.
        Button btnMas = findViewById(R.id.btnMas);
        btnMas.setOnClickListener(v -> tvPantalla.setText(tvPantalla.getText().toString() + "+"));
        Button btnMenos = findViewById(R.id.btnMenos);
        btnMenos.setOnClickListener(v -> tvPantalla.setText(tvPantalla.getText().toString() + "-"));
        // El igual separa la expresion, convierte los numeros y calcula el resultado.
        Button btnIgual = findViewById(R.id.btnIgual);
        btnIgual.setOnClickListener(v -> {
            String expresion = tvPantalla.getText().toString();
            if (expresion.contains("+")) {
                String[] partes = expresion.split("\\+");
                num1 = Integer.parseInt(partes[0]);
                num2 = Integer.parseInt(partes[1]);
                tvPantalla.setText(String.valueOf(num1 + num2));
            } else if (expresion.contains("-")) {
                String[] partes = expresion.split("-");
                num1 = Integer.parseInt(partes[0]);
                num2 = Integer.parseInt(partes[1]);
                tvPantalla.setText(String.valueOf(num1 - num2));
            }
        });
        // Ajusta el layout para evitar que los controles queden bajo las barras del sistema.
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        // Inflar crea las opciones mostradas al mantener pulsada la pantalla.
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.opcionesmenu, menu);

    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Anade opcionesmenu.xml a la barra superior de la actividad.
        getMenuInflater().inflate(R.menu.opcionesmenu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Selecciona la accion segun el id del elemento pulsado.
        String msj = "";
        int aux = 0;
        int itemId = item.getItemId();
        if (itemId == R.id.menu1) {
            tvPantalla.setText(String.valueOf(0));
        } else if (itemId == R.id.menu2_1 && memoria != 0) {
            tvPantalla.setText(String.valueOf(memoria + "-"));
            return true;
        } else if (itemId == R.id.menu2_2 && memoria != 0) {
            tvPantalla.setText(String.valueOf(memoria + "-"));
            return true;
        } else if (itemId == R.id.menu2_3) {
            memoria = 0;
            return true;
        } else if (itemId == R.id.menu2_4) {
            memoria = Integer.parseInt(tvPantalla.getText().toString());
        }
        return false;
    }
}