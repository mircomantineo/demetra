package com.example.demetra.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.example.demetra.Application;
import com.example.demetra.R;
import com.example.demetra.adapter.StatisticsAdapter;
import com.example.demetra.controller.CropsController;
import com.example.demetra.controller.StatisticsController;
import com.example.demetra.entity.Crops;
import com.example.demetra.entity.MlModelExecution;

import java.util.ArrayList;
import java.util.List;

public class StatisticsView extends Fragment {

    static StatisticsAdapter listAdapter;
    List<MlModelExecution> reportList = new ArrayList<>();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View fragment = inflater.inflate(R.layout.statistics_view, container, false);

        reportList = StatisticsController.loadReportList();

        ListView listView = fragment.findViewById(R.id.listview);
        listAdapter = new StatisticsAdapter(Application.getInstance().getCurrentActivity(), reportList);
        listView.setAdapter(listAdapter); // Impostiamo l'adapter
        listView.setClickable(true); // Impostiamo se il ListView è cliccabile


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

        List<Crops> crops = CropsController.loadCropsList();
        // Aggiungi un oggetto "placeholder" all'inizio
        Crops defaultCrop = new Crops();
        defaultCrop.setDescription("--Select Crop--");
        crops.add(0, defaultCrop);

        // Crea l'adapter per lo Spinner con i nomi dei profili
        Spinner profileSpinner = popupView.findViewById(R.id.filter_Crop);
        ArrayAdapter<Crops> adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_item, crops);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        // Assegna l'adapter allo Spinner
        profileSpinner.setAdapter(adapter);

        applyButton.setOnClickListener(v -> {
            String filtro = inputFilter.getText().toString();
            Toast.makeText(getContext(), "Filtro applicato: " + filtro, Toast.LENGTH_SHORT).show();

            // TODO: Filtra i dati nel ListView
            reportList.clear();
            listAdapter.notifyDataSetChanged();
            popupWindow.dismiss();
        });

        popupWindow.showAsDropDown(anchorView, 0, 10);
    }

}
