package com.example.demetra.controller;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;

import com.example.demetra.ApiService;
import com.example.demetra.Application;
import com.example.demetra.CallUtil;
import com.example.demetra.R;
import com.example.demetra.activity.LoginActivity;
import com.example.demetra.activity.RegistrationActivity;
import com.example.demetra.adapter.CropsAdapter;
import com.example.demetra.configuration.RetrofitClient;
import com.example.demetra.databinding.CropsViewBinding;
import com.example.demetra.entity.Crops;
import com.example.demetra.request.LoginRequest;
import com.example.demetra.response.LoginResponse;
import com.example.demetra.response.RegistrationResponse;
import com.example.demetra.response.SimpleResponseHandler;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import retrofit2.Call;

public class CropsController {

    static ListAdapter listAdapter;

    // Creazione della lista di oggetti
    static List<Crops> cropsList = new ArrayList<>();

    public static void loadCropsList(View view) {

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
            crops.setDescrizione("Basilico");

            crops.setStartDate(Date.from(Instant.now()));
            cropsList.add(crops);

        }
        ListView listView = view.findViewById(R.id.listview);
        listAdapter = new CropsAdapter(Application.getInstance().getCurrentActivity(), cropsList);
        listView.setAdapter(listAdapter); // Impostiamo l'adapter
        listView.setClickable(true); // Impostiamo se il ListView è cliccabile
    }
}
