package com.example.demetra.controller;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.Spinner;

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
   static ApiService apiService = RetrofitClient.getClient().create(ApiService.class);
    private View.OnClickListener addCrop = new AddCrop();
    // Creazione della lista di oggetti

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

    public static void loadCropsList(View view) {
        cropsList = new ArrayList<>();

        // Effettua la chiamata REST
        Call<List<Crops>> call = apiService.getCrops(15);
        CallUtil.startCall(call, new SimpleResponseHandler<List<Crops>>() {
            @Override
            public void onSuccess(List<Crops> response) {
                cropsList = response;
                listAdapter = new CropsAdapter(Application.getInstance().getCurrentActivity(), cropsList);
                ListView listView = view.findViewById(R.id.listview);
                listView.setAdapter(listAdapter); // Impostiamo l'adapter
                listView.setClickable(true); // Impostiamo se il ListView è cliccabile
                listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                        MainActivity mainActivity = (MainActivity) Application.getInstance().getCurrentActivity();
                        Intent intent = new Intent(mainActivity, DetailedCropsActivity.class);
                        intent.putExtra("id", cropsList.get(i).getId());
                        intent.putExtra("desc", cropsList.get(i).getDescription());

                        mainActivity.startActivity(intent);
                    }
                });
            }
        });


    }
    public static void loadCropsDropDown(View view) {
        // Effettua la chiamata REST
        cropsList = new ArrayList<>();
        Call<List<Crops>> call = apiService.getCrops(15);
        CallUtil.startCall(call, new SimpleResponseHandler<List<Crops>>() {
            @Override
            public void onSuccess(List<Crops> response) {
                cropsList = response;
                // Aggiungi un oggetto "placeholder" all'inizio
                Crops defaultCrop = new Crops();
                defaultCrop.setDescription("--Select Crop--");
                cropsList.add(0, defaultCrop);

                // Crea l'adapter per lo Spinner con i nomi dei profili
                Spinner profileSpinner = view.findViewById(R.id.filter_Crop);
                ArrayAdapter<Crops> adapter = new ArrayAdapter<>(Application.getInstance().getCurrentActivity(), android.R.layout.simple_spinner_item, cropsList);
                adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

                // Assegna l'adapter allo Spinner
                profileSpinner.setAdapter(adapter);
            }
        });


    }

}
