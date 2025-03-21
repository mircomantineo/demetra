package com.example.demetra.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.demetra.R;
import com.example.demetra.entity.Crops;

import java.util.ArrayList;
import java.util.List;

public class CropsAdapter extends ArrayAdapter<Crops> {
    public CropsAdapter(@NonNull Context context, ArrayList<Crops> dataArrayList) {
        super(context, R.layout.list_crops, dataArrayList);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View view, @NonNull ViewGroup parent) {
        Crops listData = getItem(position);
        if (view == null) {
            view = LayoutInflater.from(getContext()).inflate(R.layout.list_crops, parent, false);
        }
        ImageView listImage = view.findViewById(R.id.listImage);
        TextView listName = view.findViewById(R.id.listName);
        TextView listTime = view.findViewById(R.id.listTime);
//        listImage.setImageResource(listData.image);
        listName.setText(String.valueOf(listData.getPlantId()));
        listTime.setText(listData.getStartDate().toString());
        return view;
    }
}
