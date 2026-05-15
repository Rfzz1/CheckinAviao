package com.example.checkin;

import com.example.checkin.model.Usuario;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class DatabaseManager {

    private DatabaseReference referencia;

    public DatabaseManager() {
        referencia = FirebaseDatabase.getInstance().getReference();
    }

    public void salvarUsuario(
            String uid,
            Usuario usuario,
            DatabaseCallback callback
    ) {
        referencia
                .child("usuarios")
                .child(uid)
                .setValue(usuario)
                .addOnCompleteListener(task -> {
                   if(task.isSuccessful()) {
                       callback.onSuccess();
                   } else {
                       callback.onError(task.getException().getMessage());
                   }
                });
    }

    public void lerUsuario(
            String uid,
            UsuarioCallback callback
    ) {
        referencia
                .child("usuarios")
                .child(uid)
                .addListenerForSingleValueEvent(
                        new ValueEventListener() {
                            @Override
                            public void onDataChange(DataSnapshot dataSnapshot) {
                                Usuario usuario = dataSnapshot.getValue(Usuario.class);
                                callback.onSuccess(usuario);
                            }

                            @Override
                            public void onCancelled(DatabaseError databaseError) {
                                callback.onError(databaseError.getMessage());

                            }
                        });
    }

    public void editarUsuario(String uid, Usuario usuario, DatabaseCallback callback) {
        referencia
                .child("usuarios")
                .child(uid)
                .setValue(usuario)
                .addOnCompleteListener(task -> {
                    if(task.isSuccessful()) {
                        callback.onSuccess();
                    } else {
                        callback.onError(task.getException().getMessage());
                    }
                });
    }

    public void deletarUsuario(String uid, DatabaseCallback callback) {
        referencia
                .child("usuarios")
                .child(uid)
                .removeValue()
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
