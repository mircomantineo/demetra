package com.example.demetra.activity;

import android.app.DatePickerDialog;
import android.content.Entity;
import android.location.Location;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.demetra.R;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class CropsActivity extends AppCompatActivity {

    private EditText userIdInput, plantIdInput, descriptionInput, areaSizeInput, startDateInput;
    private Button saveButton;
    private Date startDate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        this.setContentView(R.layout.create_crop_view);

        userIdInput = findViewById(R.id.userIdInput);
        plantIdInput = findViewById(R.id.plantIdInput);
        descriptionInput = findViewById(R.id.descriptionInput);
        areaSizeInput = findViewById(R.id.areaSizeInput);
        startDateInput = findViewById(R.id.startDateInput);
        saveButton = findViewById(R.id.saveButton);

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
        int userId = Integer.parseInt(userIdInput.getText().toString());
        int plantId = Integer.parseInt(plantIdInput.getText().toString());
        String description = descriptionInput.getText().toString();
        float areaSize = Float.parseFloat(areaSizeInput.getText().toString());

        Location location = new Location("gps"); // Qui dovresti ottenere la posizione reale

        Toast.makeText(this, "Entità salvata!", Toast.LENGTH_SHORT).show();
    }
}
