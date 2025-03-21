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

    public static void loadCropsList(View view) {


        // Creazione della lista di oggetti
        ArrayList<Crops> itemList = new ArrayList<>();

        ApiService apiService = RetrofitClient.getClient().create(ApiService.class);
        // Effettua la chiamata REST
        Call<Crops> call = apiService.getcrops(15);
        CallUtil.startCall(call, new SimpleResponseHandler<Crops>(){
            @Override
            public void onSuccess(RegistrationResponse response) {
                new AlertDialog.Builder(Application.getInstance().getCurrentActivity())  // Usa il context qui
                        .setTitle("Successo")
                        .setMessage(response.getMessage())
                        .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                RegistrationActivity registrationActivity = (RegistrationActivity) Application.getInstance().getCurrentActivity();
                                registrationActivity.startActivity(new Intent(registrationActivity, LoginActivity.class));
                            }
                        })
                        .show();
            }
        });


        for (int i = 1; i <= 10; i++) {
            Crops crops = new Crops();
            crops.setPlantId(1);
            crops.setStartDate(Date.from(Instant.now()));
            itemList.add(crops);

        }
        ListView listView = view.findViewById(R.id.listview);
        listAdapter = new CropsAdapter(Application.getInstance().getCurrentActivity(), itemList);
        listView.setAdapter(listAdapter); // Impostiamo l'adapter
        listView.setClickable(true); // Impostiamo se il ListView è cliccabile
    }
}
