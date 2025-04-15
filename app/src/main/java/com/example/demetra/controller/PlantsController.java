package com.example.demetra.controller;

import android.content.Context;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

import com.example.demetra.R;
import com.example.demetra.configuration.RetrofitClient;
import com.example.demetra.entity.Plants;
import com.example.demetra.response.SimpleResponseHandler;
import com.example.demetra.retrofit.ApiService;
import com.example.demetra.retrofit.CallUtil;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;

public class PlantsController {

    static List<Plants> plantsList = new ArrayList<>();

    public static List<Plants> loadPlantsDropDown(Context context,Spinner spinner) {
        plantsList = new ArrayList<>();
        ApiService apiService = RetrofitClient.getClient().create(ApiService.class);
        // Effettua la chiamata REST
        Call<List<Plants>> call = apiService.getPlants();
        CallUtil.startCall(call, new SimpleResponseHandler<List<Plants>>() {
            @Override
            public void onSuccess(List<Plants> response) {
                plantsList = response;
                // Aggiungi un oggetto "placeholder" all'inizio
                Plants defaultPlant = new Plants();
                defaultPlant.setName("--Select Plants--");
                plantsList.add(0, defaultPlant);

                // Crea l'adapter per lo Spinner
                ArrayAdapter<Plants> adapter = new ArrayAdapter<>(context, android.R.layout.simple_spinner_item, plantsList);
                adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

                // Assegna l'adapter allo Spinner
                spinner.setAdapter(adapter);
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
