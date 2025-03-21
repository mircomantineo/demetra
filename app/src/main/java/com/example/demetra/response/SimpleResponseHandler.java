package com.example.demetra.response;

import androidx.appcompat.app.AlertDialog;

import com.example.demetra.Application;
import com.example.demetra.ResponseHandler;

public class SimpleResponseHandler <T> implements ResponseHandler<T> {
    @Override
    public void onFailure(Throwable t) {
        showErrorDialog(t.getMessage());
    }

    @Override
    public void onSuccess(T response) {

    }

    @Override
    public void onError(Exception e) {
        showErrorDialog(e.getMessage());
    }

    private void showErrorDialog(String message) {
        new AlertDialog.Builder(Application.getInstance().getCurrentActivity())
                .setTitle("Errore")
                .setMessage(message)
                .setPositiveButton("OK", (dialog, which) -> dialog.dismiss())
                .setCancelable(false)
                .show();
    }
}
