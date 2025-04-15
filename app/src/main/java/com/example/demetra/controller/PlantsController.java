package com.example.demetra.controller;

import com.example.demetra.configuration.RetrofitClient;
import com.example.demetra.entity.Crops;
import com.example.demetra.entity.Plants;
import com.example.demetra.retrofit.ApiService;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class PlantsController {

    static List<Plants> plantsList = new ArrayList<>();

    public static List<Plants> loadPlantsList() {
        plantsList = new ArrayList<>();
        ApiService apiService = RetrofitClient.getClient().create(ApiService.class);
        // Effettua la chiamata REST
//        Call<List<Crops>> call = apiService.getCrops(15);
//        CallUtil.startCall(call, new SimpleResponseHandler<List<Crops>>() {
//            @Override
//            public void onSuccess(List<Crops> response) {
//                cropsList = response;
//                ListView listView = view.findViewById(R.id.listview);
//                listAdapter = new CropsAdapter(Application.getInstance().getCurrentActivity(), cropsList);
//                listView.setAdapter(listAdapter); // Impostiamo l'adapter
//                listView.setClickable(true); // Impostiamo se il ListView è cliccabile
//                listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
//                    @Override
//                    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
//                        MainActivity mainActivity = (MainActivity) Application.getInstance().getCurrentActivity();
//                        Intent intent = new Intent(mainActivity, DetailedCropsActivity.class);
//                        intent.putExtra("id", cropsList.get(i).getId());
//
//                        mainActivity.startActivity(intent);
//                    }
//                });
//            }
//        });
        for (int i = 1; i <= 10; i++) {
            Plants plants = new Plants();
            plants.setId(1);
            plants.setDescription("Basilico");

            plants.setCreatedAt(Date.from(Instant.now()));
            plantsList.add(plants);
        }
        return plantsList;
    }
}
