package com.example.practicamenulateral; // <-- TU paquete

import android.os.Bundle;
import android.view.MenuItem;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;

import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity {

    private DrawerLayout drawerLayout;
    private NavigationView navigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        drawerLayout = findViewById(R.id.drawer);
        navigationView = findViewById(R.id.navigator);

        if (navigationView != null) {
            configuraDrawer(navigationView);
        }

        // Solo la PRIMERA vez. Al rotar, Android restaura el fragment por sí solo.
        if (savedInstanceState == null) {
            cargarFragment(new BiografiaFragment());
            navigationView.setCheckedItem(R.id.nav_home);
        }

        // Botón "atrás": si el menú está abierto, ciérralo en vez de salir de la app
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (drawerLayout.isDrawerOpen(navigationView)) {
                    drawerLayout.closeDrawers();
                } else {
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                }
            }
        });
    }

    private void configuraDrawer(NavigationView navigationView) {
        navigationView.setNavigationItemSelectedListener(
                new NavigationView.OnNavigationItemSelectedListener() {
                    @Override
                    public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
                        int id = menuItem.getItemId();

                        // SALIDA no es una pantalla: cerramos la Activity
                        if (id == R.id.salida) {
                            finish();
                            return true;
                        }

                        Fragment fragment = null;

                        if (id == R.id.nav_home) {
                            fragment = new BiografiaFragment();
                        } else if (id == R.id.nav_productos) {
                            fragment = new EsculturaFragment();
                        } else if (id == R.id.nav_carrito) {
                            fragment = new PinturaFragment();
                        } else if (id == R.id.nav_ordenes) {
                            fragment = new ArquitecturaFragment();
                        } else if (id == R.id.ayuda) {
                            fragment = new AyudaFragment();
                        } else if (id == R.id.busqueda) {
                            fragment = new BusquedaFragment();
                        }

                        if (fragment != null) {
                            menuItem.setChecked(true);      // marca la opción elegida
                            setTitle(menuItem.getTitle());  // opcional
                            cargarFragment(fragment);
                        }

                        drawerLayout.closeDrawers();        // cierra el menú
                        return true;
                    }
                });
    }

    // Sustituye lo que haya en @id/contenedor por el fragment indicado
    private void cargarFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.contenedor, fragment)
                .commit();
    }
}