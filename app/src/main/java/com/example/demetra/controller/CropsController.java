package com.example.demetra.controller;

import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;

import com.example.demetra.Application;
import com.example.demetra.R;
import com.example.demetra.adapter.CropsAdapter;
import com.example.demetra.databinding.CropsViewBinding;
import com.example.demetra.entity.Crops;

import java.util.ArrayList;
import java.util.List;

public class CropsController {

    static ListAdapter listAdapter;

    public static void loadCropsList(View view) {


        // Creazione della lista di oggetti
        ArrayList<Crops> itemList = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            Crops crops = new Crops();
            crops.setPlantId(1);
            itemList.add(crops);

        }
        ListView listView = view.findViewById(R.id.listview);
        listAdapter = new CropsAdapter(Application.getInstance().getCurrentActivity(), itemList);
        listView.setAdapter(listAdapter); // Impostiamo l'adapter
        listView.setClickable(true); // Impostiamo se il ListView è cliccabile
    }
}
