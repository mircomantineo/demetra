package com.example.demetra.retrofit;

import com.example.demetra.response.ResponseHandler;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CallUtil {

    public static <T> void startCall(Call<T> call, final ResponseHandler<T> handler) {
        call.enqueue(new Callback<T>() {
            @Override
            public void onResponse(Call<T> call, Response<T> response) {
                if (response.isSuccessful() && response.body() != null) {
                    handler.onSuccess(response.body());
                } else {
                    handler.onError(new Exception("Errore nella risposta: " + response.message()));
                }
            }

            @Override
            public void onFailure(Call<T> call, Throwable t) {
                handler.onFailure(t);
            }
        });
    }
}
