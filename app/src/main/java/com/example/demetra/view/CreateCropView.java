package com.example.demetra.view;

import android.app.DatePickerDialog;
import android.location.Location;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.example.demetra.R;
import com.example.demetra.configuration.Application;
import com.example.demetra.controller.CropsController;
import com.example.demetra.controller.PlantsController;
import com.example.demetra.model.Plants;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class CreateCropView extends Fragment {

  Date startDate;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
         EditText  startDateInput;
         Button saveButton;
         Date startDate;
        View fragmentView = inflater.inflate(R.layout.create_crop_view, container, false);

        // Usa fragmentView.findViewById per collegare gli elementi
        Spinner spinner = fragmentView.findViewById(R.id.list_plants);
         startDateInput = fragmentView.findViewById(R.id.startDateInput);  // esempio id
         saveButton = fragmentView.findViewById(R.id.saveButton);
        // Caricamento mock delle Plants
        PlantsController.loadPlantsDropDownMock(getContext(), spinner);

        // Listener per il campo data
        startDateInput.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePickerDialog(startDateInput);
            }
        });

        // Listener per il pulsante Salva
        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveEntity(spinner,v);
            }
        });

        return fragmentView;
    }
    private void showDatePickerDialog(EditText startDateInput) {
        final Calendar calendar = Calendar.getInstance();
        DatePickerDialog datePickerDialog = new DatePickerDialog(getContext(), new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                calendar.set(year, month, dayOfMonth);
                startDate = calendar.getTime();
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
                startDateInput.setText(sdf.format(startDate));
            }
        }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH));


        datePickerDialog.show();
    }

    private void saveEntity(Spinner spinner,View v) {
        EditText  descriptionInput, areaSizeInput;
        descriptionInput = v.findViewById(R.id.descriptionInput);
        areaSizeInput = v.findViewById(R.id.areaSizeInput);
        Plants selectedPlant = (Plants) spinner.getSelectedItem();
        String profilo=  (String) spinner.getSelectedItem();

        String description = descriptionInput.getText().toString();
        float areaSize = Float.parseFloat(areaSizeInput.getText().toString());

        Location location = new Location("gps"); // Qui dovresti ottenere la posizione reale

        Toast.makeText(getContext(), "Entità salvata!", Toast.LENGTH_SHORT).show();
    }
}
