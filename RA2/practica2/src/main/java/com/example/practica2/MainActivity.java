package com.example.practica2;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    // Referencias a los elementos visuales definidos en activity_main.xml.
    private ListView lista;
    private TextView texto;
    // Conserva el ultimo RadioButton marcado para poder desmarcarlo al elegir otro.
    private RadioButton radioButton_pulsado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Carga la pantalla principal definida en el layout activity_main.xml.
        setContentView(R.layout.activity_main);

        // findViewById obtiene desde el XML los elementos necesarios.
        lista = findViewById(R.id.lista);
        texto = findViewById(R.id.texto);

        // Esta lista contiene los datos que se mostraran en cada fila.
        ArrayList<Encapsulador> datos = new ArrayList<Encapsulador>();
        // Cada Encapsulador guarda una imagen, un titulo, una descripcion y un estado.
        datos.add(new Encapsulador(R.drawable.ima1, "DONUTS", "El 15 de septiembre de 2009, fue lanzado el SDK de Android 1.6 Donut, basado en el núcleo Linux 2.6.29. En la actualización se incluyen numerosas características nuevas.", true));
        datos.add(new Encapsulador(R.drawable.ima2, "FROYO", "El 20 de mayo de 2010, El SDK de Android 2.2 Froyo (Yogur helado) fue lanzado, basado en el núcleo Linux 2.6.32.", false));
        datos.add(new Encapsulador(R.drawable.ima3, "GINGERBREAD", "El 6 de diciembre de 2010, el SDK de Android 2.3 Gingerbread (Pan de Jengibre) fue lanzado, basado en el núcleo Linux 2.6.35.", false));
        datos.add(new Encapsulador(R.drawable.ima4, "HONEYCOMB", "El 22 de febrero de 2011, sale el SDK de Android 3.0 Honeycomb (Panal de Miel). Fue la primera actualización exclusiva para TV y tabletas, lo que quiere decir que sólo es apta para TV y tabletas y no para teléfonos Android.", false));
        datos.add(new Encapsulador(R.drawable.ima5, "ICE CREAM", "El SDK para Android 4.0.0 Ice Cream Sandwich (Sándwich de Helado), basado en el núcleo de Linux 3.0.1, fue lanzado públicamente el 12 de octubre de 2011.", false));
        datos.add(new Encapsulador(R.drawable.ima6, "JELLY BEAN", "Google anunció Android 4.1 Jelly Bean (Gomita Confitada o Gominola) en la conferencia del 30 de junio de 2012. Basado en el núcleo de linux 3.0.31, Bean fue una actualización incremental con el enfoque primario de mejorar la funcionalidad y el rendimiento de la interfaz de usuario.", false));
        datos.add(new Encapsulador(R.drawable.ima7, "KITKAT", "Su nombre se debe a la chocolatina KitKat, de la empresa internacional Nestlé. Posibilidad de impresión mediante WIFI. WebViews basadas en el motor de Chromium.", false));
        datos.add(new Encapsulador(R.drawable.ima8, "LOLLIPOP", "Incluye Material Design, un diseño intrépido, colorido, y sensible interfaz de usuario para las experiencias coherentes e intuitivos en todos los dispositivos. Movimiento de respuesta natural, iluminación y sombras realistas y familiares elementos visuales hacen que sea más fácil de navegar su dispositivo.", false));

        // Se crea el adaptador que convertira los datos en filas con el layout entrada.xml.
        lista.setAdapter(new Adaptador(this, R.layout.entrada, datos) {
            @Override
            public void onEntrada(Object entrada, View view) {
                if (entrada != null) {
                    // Se buscan dentro de la fila los componentes que se deben rellenar.
                    TextView texto_superior_entrada = view.findViewById(R.id.texto_titulo);
                    TextView texto_inferior_entrada = view.findViewById(R.id.texto_datos);
                    ImageView imagen_entrada = view.findViewById(R.id.imagen);
                    RadioButton miRadio = view.findViewById(R.id.boton);

                    // Se convierte Object a Encapsulador para poder acceder a sus metodos.
                    texto_superior_entrada.setText(((Encapsulador) entrada).get_textoTitulo());
                    texto_inferior_entrada.setText(((Encapsulador) entrada).get_textoContenido());
                    imagen_entrada.setImageResource(((Encapsulador) entrada).get_idImagen());

                    // Este listener se ejecuta al pulsar el RadioButton de esta fila.
                    miRadio.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            // Solo puede quedar marcado el ultimo radio seleccionado.
                            if (radioButton_pulsado != null) radioButton_pulsado.setChecked(false);
                            radioButton_pulsado = (RadioButton) v;

                            // Se muestra en la parte inferior la descripcion de esta fila.
                            texto.setText(((Encapsulador) entrada).get_textoContenido());
                        }
                    });
                }
            }
        });

        // Listener de la ListView: se ejecuta al pulsar cualquier parte de una fila.
        lista.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> pariente, View view, int posicion, long id) {
                // Se obtiene el Encapsulador asociado a la fila pulsada.
                Encapsulador elegido = (Encapsulador) pariente.getItemAtPosition(posicion);

                // Se añade una indicacion y se muestra su descripcion en el texto inferior.
                CharSequence textoElegido = "Seleccionado: " + elegido.get_textoContenido();
                texto.setText(textoElegido);
            }
        });
    }

    // POJO: objeto simple que solo almacena los datos de una fila.
    // Encapsula los datos para evitar pasarlos por separado al adaptador.
    public static class Encapsulador {
        // Recursos y datos asociados a una version de Android.
        private int imagen;
        private String titulo;
        private String texto;
        // El dato favorito se recibe pero no se utiliza actualmente en la interfaz.
        private boolean dato1;

        public Encapsulador(int idImagen, String textoTitulo, String textoContenido, boolean favorito) {
            // Los parametros recibidos se guardan en los atributos del objeto.
            this.imagen = idImagen;
            this.titulo = textoTitulo;
            this.texto = textoContenido;
            this.dato1 = favorito;
        }

        // Getters: permiten leer los datos almacenados desde otras clases.
        public String get_textoTitulo() {
            return titulo;
        }

        public String get_textoContenido() {
            return texto;
        }

        public int get_idImagen() {
            return imagen;
        }

        public boolean get_checkBox1() {
            return dato1;
        }
    }
}