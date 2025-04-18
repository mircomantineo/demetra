package com.example.demetra.controller;

import static android.content.Context.MODE_PRIVATE;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;

import com.example.demetra.configuration.RetrofitClient;
import com.example.demetra.entity.MlModelExecution;
import com.example.demetra.response.SimpleResponseHandler;
import com.example.demetra.retrofit.ApiService;
import com.example.demetra.retrofit.CallUtil;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;

public class MlModelExecutionController {

    static List<MlModelExecution> reportList = new ArrayList<>();
    static ApiService apiService = RetrofitClient.getClient().create(ApiService.class);

    public static void loadReportList(View view, int cropId, Context context) {
        reportList = new ArrayList<>();

        SharedPreferences sharedPreferences = context.getSharedPreferences("MyPrefs", MODE_PRIVATE);
        int userId = sharedPreferences.getInt("userId", -1);
        // Effettua la chiamata REST
        Call<List<MlModelExecution>> call = apiService.getMlModelExecutionByFilter(cropId,userId);
        CallUtil.startCall(call, new SimpleResponseHandler<List<MlModelExecution>>() {
            @Override
            public void onSuccess(List<MlModelExecution> response) {
                reportList = response;

            }
        });
    }
}
