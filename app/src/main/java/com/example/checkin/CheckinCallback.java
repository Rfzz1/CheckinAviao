package com.example.checkin;

import com.example.checkin.model.Checkin;

public interface CheckinCallback {

    void onSuccess(Checkin checkin);

    void onError(String erro);
}
