package com.example.apprata;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class HorarioGymActivity extends AppCompatActivity {

    private TextView tvHorario;
    private Button btnLunes, btnMartes, btnMiercoles, btnJueves, btnViernes, btnSabado, btnDomingo, btnVolver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_horario_gym);


        tvHorario = findViewById(R.id.tvHorario);
        btnLunes = findViewById(R.id.btnLunes);
        btnMartes = findViewById(R.id.btnMartes);
        btnMiercoles = findViewById(R.id.btnMiercoles);
        btnJueves = findViewById(R.id.btnJueves);
        btnViernes = findViewById(R.id.btnViernes);
        btnSabado = findViewById(R.id.btnSabado);
        btnDomingo = findViewById(R.id.btnDomingo);
        btnVolver = findViewById(R.id.btnVolver);

        String horario = "Lunes - 08:00 a 20:00\n" +
                "Martes - 08:00 a 20:00\n" +
                "Miércoles - 08:00 a 20:00\n" +
                "Jueves - 08:00 a 20:00\n" +
                "Viernes - 08:00 a 20:00\n" +
                "Sábado - 09:00 a 14:00\n" +
                "Domingo - Cerrado";

        tvHorario.setText(horario);


        btnLunes.setOnClickListener(v -> mostrarRutina("Lunes",
                "1. Sentadillas\n2. Zancadas\n3. Peso muerto\n4. Burpees\n5. Plancha\n6. Abdominales\n7. Jumping Jacks"));

        btnMartes.setOnClickListener(v -> mostrarRutina("Martes",
                "1. Press banca\n2. Flexiones\n3. Fondos\n4. Curl bíceps\n5. Tríceps polea\n6. Press militar\n7. Abdominales"));

        btnMiercoles.setOnClickListener(v -> mostrarRutina("Miércoles",
                "1. Correr 20 min\n2. Jumping Jacks\n3. Burpees\n4. Mountain climbers\n5. Bicicleta\n6. Escalera\n7. Plancha"));

        btnJueves.setOnClickListener(v -> mostrarRutina("Jueves",
                "1. Dominadas\n2. Remo\n3. Superman\n4. Plancha\n5. Russian twist\n6. Abdominales\n7. Peso muerto"));

        btnViernes.setOnClickListener(v -> mostrarRutina("Viernes",
                "1. Saltos\n2. Flexiones\n3. Sentadillas\n4. Burpees\n5. Plancha\n6. Cuerda\n7. Zancadas"));

        btnSabado.setOnClickListener(v -> mostrarRutina("Sábado",
                "1. HIIT 20 min\n2. Carrera corta\n3. Escaleras\n4. Bicicleta\n5. Plancha\n6. Burpees\n7. Abdominales"));

        btnDomingo.setOnClickListener(v -> mostrarRutina("Domingo",
                "Hoy es día de descanso \n\n" +
                        "Tu cuerpo necesita recuperarse después de una semana de esfuerzo.\n\n" +
                        "Disfruta, relájate y recuerda:\n" +
                        "“El descanso también es parte del progreso” "));


        btnVolver.setOnClickListener(v -> finish());
    }


    private void mostrarRutina(String dia, String ejercicios) {
        new AlertDialog.Builder(this)
                .setTitle("Rutina de " + dia)
                .setMessage(ejercicios)
                .setPositiveButton("OK", (dialog, which) -> dialog.dismiss())
                .show();
    }
}

