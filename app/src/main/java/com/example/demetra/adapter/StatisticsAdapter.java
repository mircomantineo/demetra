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
import com.example.demetra.entity.MlModelExecution;

import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;

public class StatisticsAdapter extends ArrayAdapter<MlModelExecution> {

    public StatisticsAdapter(@NonNull Context context, List<MlModelExecution> dataArrayList) {
        super(context, R.layout.list_statistics, dataArrayList);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View view, @NonNull ViewGroup parent) {
        MlModelExecution listData = getItem(position);
        if (view == null) {
            view = LayoutInflater.from(getContext()).inflate(R.layout.list_statistics, parent, false);
        }
        ImageView listImage = view.findViewById(R.id.listImage);
        TextView listName = view.findViewById(R.id.listName);

        // Crea un oggetto SimpleDateFormat per il formato "DD/MM/YYYY"
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        // Formatta la data
        String formattedDate = dateFormat.format(listData.getExecutionDate());

        TextView listTime = view.findViewById(R.id.listTime);
////        listImage.setImageResource(listData.image);
//        listName.setText(String.valueOf(listData.getDescription()));
        listTime.setText(formattedDate);
        return view;
    }
}
