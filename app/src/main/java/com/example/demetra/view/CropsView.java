package com.example.demetra.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import com.example.demetra.Application;
import com.example.demetra.R;
import com.example.demetra.activity.DetailedCropsActivity;
import com.example.demetra.activity.MainActivity;
import com.example.demetra.adapter.CropsAdapter;
import com.example.demetra.controller.CropsController;
import com.example.demetra.databinding.CropsViewBinding;
import com.example.demetra.entity.Crops;

import java.util.List;

public class CropsView extends Fragment {

    CropsViewBinding cropsViewBinding;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View fragment = inflater.inflate(R.layout.crops_view, container, false);

        CropsController.loadCropsList(fragment);


        Button addCropButton = fragment.findViewById(R.id.addCropButton);
        addCropButton.setOnClickListener(Application.getInstance().getCropsController().getAddCrop());


//        listAdapter = new CropsAdapter(Application.getInstance().getCurrentActivity(), cropsList);


        return fragment;
    }

}
