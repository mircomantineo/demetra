package com.example.demetra.controller;

import android.content.Context;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

import com.example.demetra.configuration.RetrofitClient;
import com.example.demetra.model.Plants;
import com.example.demetra.response.SimpleResponseHandler;
import com.example.demetra.retrofit.ApiService;
import com.example.demetra.retrofit.CallUtil;

import java.util.ArrayList;
import java.util.Date;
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

        return plantsList;
    }

    public static List<Plants> loadPlantsDropDownMock(Context context, Spinner spinner) {
        plantsList = new ArrayList<>();

        // Mock data
        String[] names = {"Tomato", "Wheat", "Corn", "Grape", "Soybean"};
        String[] scientificNames = {"Solanum lycopersicum", "Triticum aestivum", "Zea mays", "Vitis vinifera", "Glycine max"};

        Date now = new Date();

        for (int i = 0; i < names.length; i++) {
            Plants plant = new Plants();
            plant.setId(i + 1);
            plant.setName(names[i]);
            plant.setScientificName(scientificNames[i]);
            plant.setTypeId(100 + i);
            plant.setDescription("Mock description for " + names[i]);
            plant.setCreatedAt(new Date(now.getTime() - (i * 86400000L))); // ogni pianta 1 giorno più vecchia
            plant.setLastModifiedDate(new Date(now.getTime() - (i * 3600000L))); // lastModified ogni ora più vecchia

            plantsList.add(plant);
        }

        // Aggiungi placeholder "--Select Plants--"
        Plants defaultPlant = new Plants();
        defaultPlant.setName("--Select Plants--");
        plantsList.add(0, defaultPlant);

        // Crea l'adapter per lo Spinner
        ArrayAdapter<Plants> adapter = new ArrayAdapter<>(
                context,
                android.R.layout.simple_spinner_item,
                plantsList
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        // Assegna l'adapter allo Spinner
        spinner.setAdapter(adapter);

        return plantsList;
    }

}
