package com.example.checkin;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Calendar;

public class ViagensActivity extends AppCompatActivity {
    private String dataSelecionada = "";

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
        EditText nome = findViewById(R.id.editTextText);
        EditText cpf = findViewById(R.id.editTextNumberPassword);
        EditText origem = findViewById(R.id.editTextText2);
        EditText destino = findViewById(R.id.editTextText3);

        AuthManager authManager = new AuthManager(this);


        btnSelectDate.setOnClickListener(v -> {

            Calendar calendar = Calendar.getInstance();
            int ano = calendar.get(Calendar.YEAR);
            int mes = calendar.get(Calendar.MONTH);
            int dia = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePickerDialog = new DatePickerDialog(
                    ViagensActivity.this,
                    (view, year, month, dayOfMonth) -> {
                        dataSelecionada = dayOfMonth + "-" + (month + 1) + "-" + year;
                        mostrarData.setText("DATA DO VOO: " + dataSelecionada);
                    },

                    ano,
                    mes,
                    dia
            );

            datePickerDialog.show();

        });

        btnCheckIn.setOnClickListener(v -> {
            String nomeINS = nome.getText().toString();
            String cpfINS = cpf.getText().toString();
            String origemINS = origem.getText().toString();
            String destinoINS = destino.getText().toString();
            String data = dataSelecionada;

            if (nomeINS.isEmpty() || cpfINS.isEmpty() || origemINS.isEmpty() || destinoINS.isEmpty() || data.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show();
                return;
            }

            authManager.realizarCheckin(nomeINS, cpfINS, origemINS, destinoINS,  data, new DatabaseCallback() {
                @Override
                public void onSuccess() {
                    Toast.makeText(ViagensActivity.this, "Check-in realizado com sucesso!", Toast.LENGTH_SHORT).show();
                    Intent intent =
                            new Intent(
                                    ViagensActivity.this,
                                    SelectAssento.class
                            );

                    intent.putExtra(
                            "data",
                            data
                    );

                    startActivity(intent);
                }

                @Override
                public void onError(String erro) {
                    Toast.makeText(ViagensActivity.this, "Erro ao realizar check-in: " + erro, Toast.LENGTH_SHORT).show();
                }

            });

        });

    }
}