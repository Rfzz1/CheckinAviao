package com.example.checkin;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Calendar;

public class ViagensActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_viagens);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btnCheckIn = findViewById(R.id.button4);
        Button btnSelectDate = findViewById(R.id.button3);
        TextView mostrarData = findViewById(R.id.textView9);

        btnSelectDate.setOnClickListener(v -> {

            Calendar calendar = Calendar.getInstance();
            int ano = calendar.get(Calendar.YEAR);
            int mes = calendar.get(Calendar.MONTH);
            int dia = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePickerDialog = new DatePickerDialog(
                    ViagensActivity.this,
                    (view, year, month, dayOfMonth) -> {
                        String dataSelecionada = dayOfMonth + "/" + (month + 1) + "/" + year;
                        mostrarData.setText("DATA DO VOO: " + dataSelecionada);
                    },

                    ano,
                    mes,
                    dia
            );

            datePickerDialog.show();

        });

    }
}