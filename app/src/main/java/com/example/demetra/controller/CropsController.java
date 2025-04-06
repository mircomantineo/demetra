package com.example.demetra.controller;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;

import com.example.demetra.Application;
import com.example.demetra.R;
import com.example.demetra.activity.CreateCropsActivity;
import com.example.demetra.activity.DetailedCropsActivity;
import com.example.demetra.activity.MainActivity;
import com.example.demetra.adapter.CropsAdapter;
import com.example.demetra.configuration.RetrofitClient;
import com.example.demetra.entity.Crops;
import com.example.demetra.response.SimpleResponseHandler;
import com.example.demetra.retrofit.ApiService;
import com.example.demetra.retrofit.CallUtil;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import retrofit2.Call;

public class CropsController {

    static ListAdapter listAdapter;
    static List<Crops> cropsList = new ArrayList<>();
    private View.OnClickListener addCrop = new AddCrop();
    // Creazione della lista di oggetti

    public static void loadCropsList(View view) {
        cropsList = new ArrayList<>();
        ApiService apiService = RetrofitClient.getClient().create(ApiService.class);

        for (int i = 1; i <= 10; i++) {
            Crops crops = new Crops();
            crops.setPlantId(1);
            crops.setDescription("Basilico");

            crops.setStratDate(Date.from(Instant.now()));
            cropsList.add(crops);

        }
        ListView listView = view.findViewById(R.id.listview);
        listAdapter = new CropsAdapter(Application.getInstance().getCurrentActivity(), cropsList);
        listView.setAdapter(listAdapter); // Impostiamo l'adapter
        listView.setClickable(true); // Impostiamo se il ListView è cliccabile
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                MainActivity mainActivity = (MainActivity) Application.getInstance().getCurrentActivity();
                Intent intent = new Intent(mainActivity, DetailedCropsActivity.class);
                intent.putExtra("id", cropsList.get(i).getId());

                mainActivity.startActivity(intent);
            }
        });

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

    public static class AddCrop implements View.OnClickListener {
        @Override
        public void onClick(View v) {
            MainActivity mainActivity = (MainActivity) Application.getInstance().getCurrentActivity();
            mainActivity.startActivity(new Intent(mainActivity, CreateCropsActivity.class));

        }
    }

    public View.OnClickListener getAddCrop() {
        return addCrop;
    }
}
