package com.example.checkin;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        AuthManager authManager = new AuthManager(this);

        EditText emailEditText = findViewById(R.id.editTextTextEmailAddress);
        EditText passwordEditText = findViewById(R.id.editTextTextPassword);
        Button cadastroButton = findViewById(R.id.button);
        Button loginButton = findViewById(R.id.button2);

        cadastroButton.setOnClickListener(v -> {

            String email = emailEditText.getText().toString();
            String password = passwordEditText.getText().toString();

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show();
                return;
            }

            authManager.cadastrar(email,password, new DatabaseCallback() {
                @Override
                public void onSuccess() {
                    Toast.makeText(MainActivity.this, "Cadastro realizado com sucesso!", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(MainActivity.this, ViagensActivity.class);
                    startActivity(intent);
                }

                @Override
                public void onError(String erro) {
                    Toast.makeText(MainActivity.this, "Erro ao realizar cadastro: " + erro, Toast.LENGTH_SHORT).show();
                }
            });

        });

        loginButton.setOnClickListener(v -> {

            String email = emailEditText.getText().toString();
            String password = passwordEditText.getText().toString();

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show();
                return;
            }

            authManager.login(email, password, new DatabaseCallback(){

                @Override
                public void onSuccess() {
                    Toast.makeText(MainActivity.this, "Login realizado com sucesso!", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(MainActivity.this, ViagensActivity.class);
                    startActivity(intent);
                }

                @Override
                public void onError(String erro) {
                    Toast.makeText(MainActivity.this, "Erro ao realizar login: " + erro, Toast.LENGTH_SHORT).show();
                }
            });

        });

    }
}