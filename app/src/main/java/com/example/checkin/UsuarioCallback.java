package com.example.checkin;

import com.example.checkin.model.Usuario;

public interface UsuarioCallback {

    void onSuccess(Usuario usuario);
    void onError(String erro);
}
