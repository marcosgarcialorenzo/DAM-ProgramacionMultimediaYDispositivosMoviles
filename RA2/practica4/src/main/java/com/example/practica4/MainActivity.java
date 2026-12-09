package com.example.practica4;

import android.os.Bundle;

import com.google.android.material.snackbar.Snackbar;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.navigation.NavController;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import androidx.navigation.fragment.NavHostFragment;

import com.example.practica4.databinding.ActivityMainBinding;
import com.google.android.material.tabs.TabLayout;

import android.view.Menu;
import android.view.MenuItem;

public class MainActivity extends AppCompatActivity {

    // Configura la relacion entre la barra superior y la navegacion.
    private AppBarConfiguration appBarConfiguration;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Permite que la interfaz llegue hasta los bordes de la pantalla.
        WindowCompat.enableEdgeToEdge(getWindow());

        // Crea las vistas mediante View Binding y convierte activity_main.xml en la interfaz.
        ActivityMainBinding binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Ajusta los paddings para no ocultar contenido debajo de barra, notificacion o bordes.
        ViewCompat.setOnApplyWindowInsetsListener(binding.main, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        // Utiliza el toolbar personalizado como barra superior de la actividad.
        setSupportActionBar(binding.toolbar);

        // Localiza el NavHostFragment que contiene los fragmentos navegables.
        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host_fragment_content_main);

        if (navHostFragment != null) {
            // Obtiene el controlador encargado de cambiar entre fragmentos.
            NavController navController = navHostFragment.getNavController();

            // Indica que destinos se consideran pantallas principales.
            appBarConfiguration = new AppBarConfiguration.Builder(navController.getGraph()).build();
            // Conecta el titulo de la barra superior y el boton atras con la navegacion.
            NavigationUI.setupActionBarWithNavController(this, navController, appBarConfiguration);
        }

        // Al pulsar el FAB se muestra un Snackbar, con un boton de accion opcional.
        binding.fab.setOnClickListener(
                view -> Snackbar.make(view, "Replace with your own action", Snackbar.LENGTH_LONG)
                        .setAnchorView(R.id.fab)
                        .setAction("Action", null).show()
        );

        // Busca TabLayout y crea manualmente dos pestanas de ejemplo.
        TabLayout tabs = (TabLayout) findViewById(R.id.tabs);
        tabs.addTab(tabs.newTab().setText("Pestaña 1"));
        tabs.addTab(tabs.newTab().setText("Pestaña 2"));
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Convierte menu_main.xml en los elementos visibles de la barra superior.
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Identifica que elemento del menu fue pulsado.
        int id = item.getItemId();

        // action_settings tiene actualmente el comportamiento de no hacer nada.
        if (id == R.id.action_settings) {
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    @Override
    public boolean onSupportNavigateUp() {
        // Busca de nuevo el controlador de navegacion al pulsar la flecha atras.
        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host_fragment_content_main);
        boolean handled = false;
        if (navHostFragment != null) {
            NavController navController = navHostFragment.getNavController();
            handled = NavigationUI.navigateUp(navController, appBarConfiguration);
        }
        return handled || super.onSupportNavigateUp();
    }
}