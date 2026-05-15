package com.example.checkin;

import android.content.Context;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class AuthManager {

    private FirebaseAuth auth;
    private Context context;

    public AuthManager(Context context) {
        this.context = context;
        auth = FirebaseAuth.getInstance();
    }

    public void cadastrar(String email, String senha, DatabaseCallback callback) {

        auth.createUserWithEmailAndPassword(email, senha)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        callback.onSuccess();
                    } else {
                        Exception exception = task.getException();

                        if(exception != null) {

                            callback.onError(exception.getMessage());

                        } else {

                            callback.onError("Erro desconhecido");
                        }
                    }
                });

    }

    public void login(String email, String senha, DatabaseCallback callback) {

        auth.signInWithEmailAndPassword(email, senha)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        callback.onSuccess();
                    } else {
                        Exception exception = task.getException();

                        if(exception != null) {

                            callback.onError(exception.getMessage());

                        } else {

                            callback.onError("Erro desconhecido");
                        }
                    }
                });

    }

    public void deletarConta(DatabaseCallback callback) {
        FirebaseUser usuario =
                auth.getCurrentUser();

        if(usuario != null) {

            usuario.delete()
                    .addOnCompleteListener(task -> {

                        if(task.isSuccessful()) {

                            callback.onSuccess();

                        } else {

                            Exception exception = task.getException();

                            if(exception != null) {

                                callback.onError(exception.getMessage());

                            } else {

                                callback.onError("Erro desconhecido");
                            }
                        }
                    });
        }
    }

    public void logout() {
        auth.signOut();
    }

}
