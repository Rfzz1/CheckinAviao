package com.example.checkin;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.checkin.model.Assento;
import com.google.firebase.auth.FirebaseAuth;

public class ConfirmarReservaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_confirmar_reserva);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        String nome =
                getIntent().getStringExtra("nome");

        String assento =
                getIntent().getStringExtra("assento");
        String cpf = getIntent().getStringExtra("cpf");
        String origem = getIntent().getStringExtra("origem");
        String destino = getIntent().getStringExtra("destino");
        String data = getIntent().getStringExtra("data");

        TextView textViewNome = findViewById(R.id.textView4);
        TextView textViewAssento = findViewById(R.id.textView11);
        TextView textViewCpf = findViewById(R.id.textView5);
        TextView textViewOrigem = findViewById(R.id.textView6);
        TextView textViewDestino = findViewById(R.id.textView8);
        TextView textViewData = findViewById(R.id.textView10);
        Button btnConfirmar = findViewById(R.id.button3);

        textViewNome.setText(nome);
        textViewAssento.setText(assento);
        textViewCpf.setText(cpf);
        textViewOrigem.setText(origem);
        textViewDestino.setText(destino);
        textViewData.setText(data);

        btnConfirmar.setOnClickListener(v -> {
            salvarReserva();
        });



    }

    private void salvarReserva() {

        String codigoAssento =
                getIntent().getStringExtra("assento");

        String data =
                getIntent().getStringExtra("data");

        Assento assento =
                new Assento(
                        codigoAssento,
                        true,
                        false,
                        false
                );

        String uid =
                FirebaseAuth
                        .getInstance()
                        .getCurrentUser()
                        .getUid();

        assento.setUsuario(uid);

        DatabaseManager databaseManager =
                new DatabaseManager();

        databaseManager.reservarAssento(
                data,
                assento
        );

        Log.d(
                "DATA",
                "Salvando: " + data
        );

        Toast.makeText(
                this,
                "Reserva confirmada!",
                Toast.LENGTH_SHORT
        ).show();
        finish();
    }
}