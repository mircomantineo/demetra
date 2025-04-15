package com.example.demetra.controller;

import android.widget.ListView;

import com.example.demetra.configuration.RetrofitClient;
import com.example.demetra.entity.Crops;
import com.example.demetra.entity.Plants;
import com.example.demetra.response.SimpleResponseHandler;
import com.example.demetra.retrofit.ApiService;
import com.example.demetra.retrofit.CallUtil;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import retrofit2.Call;

public class PlantsController {

    static List<Plants> plantsList = new ArrayList<>();

    public static List<Plants> loadPlantsList() {
        plantsList = new ArrayList<>();
        ApiService apiService = RetrofitClient.getClient().create(ApiService.class);
        // Effettua la chiamata REST
        Call<List<Plants>> call = apiService.getPlants();
        CallUtil.startCall(call, new SimpleResponseHandler<List<Plants>>() {
            @Override
            public void onSuccess(List<Plants> response) {
                plantsList = response;
            }
        });
//        for (int i = 1; i <= 10; i++) {
//            Plants plants = new Plants();
//            plants.setId(1);
//            plants.setDescription("Basilico");
//
//            plants.setCreatedAt(Date.from(Instant.now()));
//            plantsList.add(plants);
//        }
        return plantsList;
    }
}
