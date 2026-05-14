package com.example.checkin;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.FirebaseAuth;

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

        String email = emailEditText.getText().toString();
        String password = passwordEditText.getText().toString();

        cadastroButton.setOnClickListener(v -> {

            authManager.cadastrar(email,password, new AuthCallback() {
                @Override
                public void onSucces() {

                }

                @Override
                public void onError(String erro) {

                }
            });

           Intent intent = new Intent(MainActivity.this, ViagensActivity.class);
           startActivity(intent);
        });

        loginButton.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity.this, ViagensActivity.class);
            startActivity(intent);
        });

    }
}