package com.example.checkin;

import android.content.Context;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;

public class AuthManager {

    private FirebaseAuth auth;
    private Context context;

    public AuthManager(Context context) {
        this.context = context;
        auth = FirebaseAuth.getInstance();
    }

    public void cadastrar(String email, String senha, AuthCallback callback) {

        auth.createUserWithEmailAndPassword(email, senha)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        callback.onSucces();
                    } else {
                        callback.onError(task.getException().getMessage());
                    }
                });

    }

    public void login(String email, String senha) {

    }

}
