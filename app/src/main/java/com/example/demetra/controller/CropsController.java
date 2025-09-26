package com.example.demetra.controller;

import android.content.Intent;
import android.location.Location;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.Spinner;

import com.example.demetra.configuration.Application;
import com.example.demetra.R;
import com.example.demetra.activity.CreateCropsActivity;
import com.example.demetra.activity.DetailedCropsActivity;
import com.example.demetra.activity.MainActivity;
import com.example.demetra.adapter.CropsAdapter;
import com.example.demetra.configuration.RetrofitClient;
import com.example.demetra.model.Crops;
import com.example.demetra.response.SimpleResponseHandler;
import com.example.demetra.retrofit.ApiService;
import com.example.demetra.retrofit.CallUtil;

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

    public static void loadCropsListMock(View view) {
        cropsList = new ArrayList<>();

        String[] mockDescriptions = {
                "Wheat",
                "Corn",
                "Tomato",
                "Grape",
                "Soybean"
        };
        // MOCK DATA
        for (int i = 1; i <= 5; i++) {
            Crops crop = new Crops();
            crop.setUserId(15);
            crop.setId(i);
            crop.setPlantId(100 + i);
            crop.setDescription(mockDescriptions[i-1]);

            Location loc = new Location("mock");
            loc.setLatitude(45.46 + (i * 0.001)); // valori finti
            loc.setLongitude(9.19 + (i * 0.001));
            crop.setLocation(loc);

            crop.setAreaSize(12.5f * i);
            crop.setStartDate(new Date(System.currentTimeMillis() - (i * 86400000L))); // date passate
            crop.setEndDate(new Date(System.currentTimeMillis() + (i * 86400000L)));   // date future
            crop.setSelected(false);

            cropsList.add(crop);
        }

        // Settiamo l'adapter come nella versione REST
        listAdapter = new CropsAdapter(Application.getInstance().getCurrentActivity(), cropsList);
        ListView listView = view.findViewById(R.id.listview);
        listView.setAdapter(listAdapter);
        listView.setClickable(true);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View itemView, int i, long l) {
                MainActivity mainActivity = (MainActivity) Application.getInstance().getCurrentActivity();
                Intent intent = new Intent(mainActivity, DetailedCropsActivity.class);
                intent.putExtra("id", cropsList.get(i).getId());
                intent.putExtra("desc", cropsList.get(i).getDescription());
                mainActivity.startActivity(intent);
            }
        });
    }

    public static void loadCropsDropDown(View view) {
        // Effettua la chiamata REST
        cropsList.clear();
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

    public static void loadCropsDropDownMock(View view) {
        cropsList = new ArrayList<>();

        // Crea 5 crops mock
        String[] mockDescriptions = {
                "Wheat",
                "Corn",
                "Tomato",
                "Grape",
                "Soybean"
        };

        for (int i = 0; i < mockDescriptions.length; i++) {
            Crops crop = new Crops();
            crop.setUserId(15);
            crop.setId(i + 1);
            crop.setPlantId(100 + (i + 1));
            crop.setDescription(mockDescriptions[i]);

            Location loc = new Location("mock");
            loc.setLatitude(45.46 + (i * 0.001));
            loc.setLongitude(9.19 + (i * 0.001));
            crop.setLocation(loc);

            crop.setAreaSize(10.0f + (i * 2.5f));
            crop.setStartDate(new Date(System.currentTimeMillis() - ((i + 1) * 86400000L)));
            crop.setEndDate(new Date(System.currentTimeMillis() + ((i + 1) * 86400000L)));
            crop.setSelected(false);

            cropsList.add(crop);
        }

        // Aggiungi l’opzione di default "--Select Crop--" in cima
        Crops defaultCrop = new Crops();
        defaultCrop.setDescription("--Select Crop--");
        cropsList.add(0, defaultCrop);

        // Crea l'adapter per lo Spinner
        Spinner profileSpinner = view.findViewById(R.id.filter_Crop);
        ArrayAdapter<Crops> adapter = new ArrayAdapter<>(
                Application.getInstance().getCurrentActivity(),
                android.R.layout.simple_spinner_item,
                cropsList
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        // Assegna l'adapter allo Spinner
        profileSpinner.setAdapter(adapter);
    }


}
