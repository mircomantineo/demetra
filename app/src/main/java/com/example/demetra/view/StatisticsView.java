package com.example.demetra.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.PopupWindow;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.example.demetra.Application;
import com.example.demetra.R;
import com.example.demetra.controller.CropsController;
import com.example.demetra.controller.StatisticsController;

public class StatisticsView extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View fragment = inflater.inflate(R.layout.statistics_view, container, false);
        StatisticsController.loadReportList(fragment);

        ImageButton filterButton = fragment.findViewById(R.id.btn_filters);
        filterButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showFilterPopup(v);
            }
        });

        return fragment;
    }

    private void showFilterPopup(View anchorView) {
        LayoutInflater inflater = LayoutInflater.from(getContext());
        View popupView = inflater.inflate(R.layout.popup_filters, null);

        PopupWindow popupWindow = new PopupWindow(popupView,
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT,
                true);

        // Optional: se vuoi che cliccando fuori si chiuda
        popupWindow.setOutsideTouchable(true);
        popupWindow.setElevation(10);

        EditText inputFilter = popupView.findViewById(R.id.filter_input);
        Button applyButton = popupView.findViewById(R.id.btn_apply_filters);

        applyButton.setOnClickListener(v -> {
            String filtro = inputFilter.getText().toString();
            Toast.makeText(getContext(), "Filtro applicato: " + filtro, Toast.LENGTH_SHORT).show();

            // TODO: Filtra i dati nel ListView

            popupWindow.dismiss();
        });

        popupWindow.showAsDropDown(anchorView, 0, 10);
    }

}
