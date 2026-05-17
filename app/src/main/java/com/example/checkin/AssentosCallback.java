package com.example.checkin;

import com.example.checkin.model.Assento;

import java.util.List;

public interface AssentosCallback {

    void onSuccess(List<Assento> lista);

    void onError(String erro);
}
