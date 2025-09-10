package com.example.apprata;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

/**
 * Activity para modificar los datos de un usuario existente.
 * Permite editar nombre, fecha de ingreso, RUT, estado, fecha de vencimiento y tipo de suscripción.
 */
public class ModificarUsuarioActivity extends AppCompatActivity {

    // Campos de texto para editar la información del usuario
    private EditText etNombre, etFechaIngreso, etRut, etEstado, etVencimiento, etTipo;
    // Botones para guardar cambios y volver a la pantalla anterior
    private Button btnGuardarCambios, btnVolver;
    // Objeto Usuario que se está modificando
    private Usuario usuario;

    /**
     * Método llamado cuando la Activity es creada.
     * Aquí se inicializan los componentes de la interfaz de usuario, se carga la información
     * del usuario a modificar y se configuran los listeners de los botones.
     * @param savedInstanceState Si la Activity está siendo re-inicializada después de haber sido
     *                           apagada previamente, este Bundle contiene los datos que suministró
     *                           más recientemente en onSaveInstanceState(Bundle).
     *                           De lo contrario es nulo.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_modificar_usuario); // Establece el layout de la actividad

        // Inicialización de los EditText desde el layout
        etNombre = findViewById(R.id.etNombre);
        etFechaIngreso = findViewById(R.id.etFechaIngreso);
        etRut = findViewById(R.id.etRut);
        etEstado = findViewById(R.id.etEstado);
        etVencimiento = findViewById(R.id.etVencimiento);
        etTipo = findViewById(R.id.etTipo);

        // Inicialización de los Buttons desde el layout
        btnGuardarCambios = findViewById(R.id.btnGuardarCambios);
        btnVolver = findViewById(R.id.btnVolver);

        // Obtiene el RUT del usuario pasado desde la Activity anterior a través del Intent
        String rut = getIntent().getStringExtra("rut");
        // Busca el usuario en DataHolder utilizando el RUT obtenido
        usuario = DataHolder.buscarPorRut(rut);

        // Verifica si se encontró el usuario
        if (usuario != null) {
            // Si el usuario existe, se cargan sus datos en los EditText correspondientes
            etNombre.setText(usuario.getNombre());
            etFechaIngreso.setText(usuario.getFechaIngreso());
            etRut.setText(usuario.getRut());
            etEstado.setText(usuario.getEstado());
            etVencimiento.setText(usuario.getFechaVencimiento());
            etTipo.setText(usuario.getTipoSubscripcion());
        } else {
            // Si el usuario no se encuentra, muestra un mensaje Toast y cierra la Activity
            Toast.makeText(this, "Usuario no encontrado", Toast.LENGTH_SHORT).show();
            finish(); // Cierra la Activity actual
        }

        // Configura el OnClickListener para el botón "Guardar Cambios"
        btnGuardarCambios.setOnClickListener(v -> {
            // Verifica nuevamente si el objeto usuario no es nulo (aunque ya se verificó antes, es una buena práctica)
            if (usuario != null) {
                // Actualiza los datos del objeto Usuario con los valores de los EditText
                usuario.setNombre(etNombre.getText().toString());
                usuario.setFechaIngreso(etFechaIngreso.getText().toString());
                usuario.setRut(etRut.getText().toString()); // Aunque el RUT no debería ser modificable usualmente, aquí se permite.
                usuario.setEstado(etEstado.getText().toString());
                usuario.setFechaVencimiento(etVencimiento.getText().toString());
                usuario.setTipoSubscripcion(etTipo.getText().toString());
                // Muestra un mensaje Toast indicando que los datos fueron modificados
                Toast.makeText(this, "Datos modificados", Toast.LENGTH_SHORT).show();
                finish(); // Cierra la Activity después de guardar los cambios
            }
        });

        // Configura el OnClickListener para el botón "Volver"
        btnVolver.setOnClickListener(v -> finish()); // Cierra la Activity actual y vuelve a la anterior
    }
}
