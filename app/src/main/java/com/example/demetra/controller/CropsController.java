package com.example.demetra.controller;

import android.content.Intent;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;

import com.example.demetra.Application;
import com.example.demetra.R;
import com.example.demetra.activity.CropsActivity;
import com.example.demetra.activity.MainActivity;
import com.example.demetra.adapter.CropsAdapter;
import com.example.demetra.entity.Crops;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class CropsController {

    static ListAdapter listAdapter;
    private View.OnClickListener addCrop = new AddCrop();
    // Creazione della lista di oggetti

    public static void loadCropsList(View view) {
        List<Crops> cropsList = new ArrayList<>();
//        ApiService apiService = RetrofitClient.getClient().create(ApiService.class);
//        // Effettua la chiamata REST
//        Call<List<Crops>> call = apiService.getcrops(15);
//        CallUtil.startCall(call, new SimpleResponseHandler<List<Crops>>() {
//            @Override
//            public void onSuccess(List<Crops> response) {
//             cropsList = response;
//            }
//        });


        for (int i = 1; i <= 10; i++) {
            Crops crops = new Crops();
            crops.setPlantId(1);
            crops.setDescription("Basilico");

            crops.setStartDate(Date.from(Instant.now()));
            cropsList.add(crops);

        }
        ListView listView = view.findViewById(R.id.listview);
        listAdapter = new CropsAdapter(Application.getInstance().getCurrentActivity(), cropsList);
        listView.setAdapter(listAdapter); // Impostiamo l'adapter
        listView.setClickable(true); // Impostiamo se il ListView è cliccabile
    }

    public static class AddCrop implements View.OnClickListener {
        @Override
        public void onClick(View v) {
            MainActivity mainActivity = (MainActivity) Application.getInstance().getCurrentActivity();
            mainActivity.startActivity(new Intent(mainActivity, CropsActivity.class));

        }
    }

    public View.OnClickListener getAddCrop() {
        return addCrop;
    }
}
