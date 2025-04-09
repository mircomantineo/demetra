package com.example.demetra.controller;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;

import com.example.demetra.Application;
import com.example.demetra.R;
import com.example.demetra.activity.DetailedCropsActivity;
import com.example.demetra.activity.MainActivity;
import com.example.demetra.adapter.CropsAdapter;
import com.example.demetra.adapter.StatisticsAdapter;
import com.example.demetra.configuration.RetrofitClient;
import com.example.demetra.entity.Crops;
import com.example.demetra.entity.MlModelExecution;
import com.example.demetra.retrofit.ApiService;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class StatisticsController {

    static List<MlModelExecution> reportList = new ArrayList<>();
    static ListAdapter listAdapter;

    public static void loadReportList(View view) {
        reportList = new ArrayList<>();
        ApiService apiService = RetrofitClient.getClient().create(ApiService.class);

        for (int i = 1; i <= 10; i++) {
            MlModelExecution report = new MlModelExecution();
            report.setPlantId(1);
            report.setPredictionResult("Basilico");

            report.setExecutionDate(Date.from(Instant.now()));
            reportList.add(report);

        }
        ListView listView = view.findViewById(R.id.listview);
        listAdapter = new StatisticsAdapter(Application.getInstance().getCurrentActivity(), reportList);
        listView.setAdapter(listAdapter); // Impostiamo l'adapter
        listView.setClickable(true); // Impostiamo se il ListView è cliccabile
//        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
//            @Override
//            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
//                MainActivity mainActivity = (MainActivity) Application.getInstance().getCurrentActivity();
//                Intent intent = new Intent(mainActivity, DetailedCropsActivity.class);
//                intent.putExtra("id", cropsList.get(i).getId());
//
//                mainActivity.startActivity(intent);
//            }
//        });

//        // Effettua la chiamata REST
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


    }
}
