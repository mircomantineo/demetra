package com.example.demetra.activity;

import static androidx.core.content.ContentProviderCompat.requireContext;

import android.app.DatePickerDialog;
import android.location.Location;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.demetra.R;
import com.example.demetra.controller.CropsController;
import com.example.demetra.controller.PlantsController;
import com.example.demetra.entity.Crops;
import com.example.demetra.entity.Plants;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class CreateCropsActivity extends AppCompatActivity {

    private EditText userIdInput, plantIdInput, descriptionInput, areaSizeInput, startDateInput;
    private Button saveButton;
    private Date startDate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        this.setContentView(R.layout.create_crop_view);

        descriptionInput = findViewById(R.id.descriptionInput);
        areaSizeInput = findViewById(R.id.areaSizeInput);
        startDateInput = findViewById(R.id.startDateInput);
        saveButton = findViewById(R.id.saveButton);

        List<Plants> plants = PlantsController.loadPlantsList();
        // Aggiungi un oggetto "placeholder" all'inizio
        Plants defaultPlant = new Plants();
        defaultPlant.setDescription("--Select Plants--");
        plants.add(0, defaultPlant);

        // Crea l'adapter per lo Spinner con i nomi dei profili
        Spinner profileSpinner = findViewById(R.id.list_plants);
        ArrayAdapter<Plants> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, plants);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        // Assegna l'adapter allo Spinner
        profileSpinner.setAdapter(adapter);



        startDateInput.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePickerDialog();
            }
        });

        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveEntity();
            }
        });
    }

    private void showDatePickerDialog() {
        final Calendar calendar = Calendar.getInstance();
        DatePickerDialog datePickerDialog = new DatePickerDialog(this, new DatePickerDialog.OnDateSetListener() {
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

    private void saveEntity() {
        int plantId = Integer.parseInt(plantIdInput.getText().toString());
        String description = descriptionInput.getText().toString();
        float areaSize = Float.parseFloat(areaSizeInput.getText().toString());

        Location location = new Location("gps"); // Qui dovresti ottenere la posizione reale

        Toast.makeText(this, "Entità salvata!", Toast.LENGTH_SHORT).show();
    }
}
