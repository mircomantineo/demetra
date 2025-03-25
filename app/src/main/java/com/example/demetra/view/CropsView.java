package com.example.demetra.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import com.example.demetra.Application;
import com.example.demetra.R;
import com.example.demetra.controller.CropsController;
import com.example.demetra.databinding.CropsViewBinding;

public class CropsView extends Fragment {

    CropsViewBinding cropsViewBinding;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View fragment = inflater.inflate(R.layout.crops_view, container, false);

//        RecyclerView recyclerView = fragment.findViewById(R.id.recycler_view);
//        Button btnDeselectAll = fragment.findViewById(R.id.btn_deselect_all);
//
        CropsController.loadCropsList(fragment);

        Button addCropButton = fragment.findViewById(R.id.addCropButton);
        addCropButton.setOnClickListener(Application.getInstance().getCropsController().getAddCrop());

        return fragment;
    }

}
