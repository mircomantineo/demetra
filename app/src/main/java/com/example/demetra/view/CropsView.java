package com.example.demetra.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.fragment.app.Fragment;

import com.example.demetra.configuration.Application;
import com.example.demetra.R;
import com.example.demetra.controller.CropsController;
import com.example.demetra.databinding.CropsViewBinding;

public class CropsView extends Fragment {

    CropsViewBinding cropsViewBinding;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View fragment = inflater.inflate(R.layout.crops_view, container, false);

        CropsController.loadCropsListMock(fragment);


        Button addCropButton = fragment.findViewById(R.id.addCropButton);
        addCropButton.setOnClickListener(Application.getInstance().getCropsController().getAddCrop());


//        listAdapter = new CropsAdapter(Application.getInstance().getCurrentActivity(), cropsList);


        return fragment;
    }

}
