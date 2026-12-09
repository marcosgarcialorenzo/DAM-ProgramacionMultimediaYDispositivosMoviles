package com.example.practica2;

// Importaciones necesarias para crear vistas y construir el adaptador de la ListView.
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;

import java.util.ArrayList;

// BaseAdapter conecta una lista de datos con los elementos visuales de una ListView.
// La clase es abstracta porque cada pantalla decide cómo mostrar cada entrada
// implementando el metodo onEntrada().
public abstract class Adaptador extends BaseAdapter {
    // Datos que se van a mostrar en la lista.
    private ArrayList<?> entradas;
    // Layout XML que representa la apariencia de una sola fila.
    private int R_layout_IdView;
    // Permite acceder a recursos y servicios de Android, como LayoutInflater.
    private Context contexto;

    public Adaptador(Context contexto, int R_layout_IdView, ArrayList<?> entradas) {
        super();
        // Guardamos los datos recibidos para utilizarlos al crear las filas.
        this.contexto = contexto;
        this.entradas = entradas;
        this.R_layout_IdView = R_layout_IdView;
    }

    // Cada actividad implementa este metodo para asignar los datos a sus vistas.
    // Por ejemplo: colocar el titulo en un TextView y la imagen en un ImageView.
    public abstract void onEntrada(Object entrada, View view);

    @Override
    public int getCount() {
        // Android usa este valor para saber cuantas filas debe crear.
        return entradas.size();
    }

    @Override
    public Object getItem(int posicion) {
        // Devuelve el objeto de datos almacenado en la posicion indicada.
        return entradas.get(posicion);
    }

    @Override
    public long getItemId(int posicion) {
        // Identificador de la fila. En este caso coincide con su posicion.
        return posicion;
    }

    @Override
    public View getView(int posicion, View view, ViewGroup pariente) {
        // Si view es null, esta es la primera vez que se necesita crear esta fila.
        // Entonces se infla el layout XML convirtiendolo en una vista de Java.
        if (view == null) {
            LayoutInflater vi = (LayoutInflater) contexto.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            view = vi.inflate(R_layout_IdView, null);
        }

        // Se rellenan las vistas de esta fila con el dato correspondiente.
        onEntrada(entradas.get(posicion), view);
        return view;
    }
}