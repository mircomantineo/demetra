package com.example.demetra.activity;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;


import com.example.demetra.R;
import com.example.demetra.controller.ReportController;
import com.github.mikephil.charting.charts.LineChart;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class DetailedCropsActivity extends AppCompatActivity {

    private static final int REQUEST_IMAGE_CAPTURE = 1;
    private static final int REQUEST_PERMISSIONS = 100;
    private Uri photoUri;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent intent = this.getIntent();

        int id = intent.getIntExtra("id",0);
        String desc = intent.getStringExtra("desc");
        this.setContentView(R.layout.detail_crop_view);

        //Scatto Foto
        Button btnScattaFoto = findViewById(R.id.btnScattaFoto);
        btnScattaFoto.setOnClickListener(view -> {
            if (checkPermissions()) {
                scattaFoto();
            } else {
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.CAMERA, Manifest.permission.WRITE_EXTERNAL_STORAGE},
                        REQUEST_PERMISSIONS);
            }
        });


        TextView textViewId = findViewById(R.id.textViewId);
        textViewId.setText("Report: " + desc);
        LineChart lineChart = findViewById(R.id.lineChart);
        ReportController.loadReportListByCropsWithCharMock(lineChart,id);
    }




    private boolean checkPermissions() {

            return ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                    == PackageManager.PERMISSION_GRANTED &&
                    ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE)
                            == PackageManager.PERMISSION_GRANTED;

    }

    private File currentPhotoFile;

    private void scattaFoto() {
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
            try {
                currentPhotoFile = creaFileImmagine();
            } catch (IOException ex) {
                ex.printStackTrace();
            }
            if (currentPhotoFile != null) {
                Uri photoUri = FileProvider.getUriForFile(this,
                        getApplicationContext().getPackageName() + ".provider",
                        currentPhotoFile);
                takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, photoUri);
                startActivityForResult(takePictureIntent, REQUEST_IMAGE_CAPTURE);
            }
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_IMAGE_CAPTURE && resultCode == RESULT_OK) {
            try (FileInputStream fis = new FileInputStream(currentPhotoFile)) {
                byte[] imageBytes = new byte[(int) currentPhotoFile.length()];
                fis.read(imageBytes);
                Toast.makeText(this, "Foto inviata con successo", Toast.LENGTH_LONG).show();
                // 👉 Ora puoi mandare imageBytes via REST
                //uploadImage(imageBytes);

            } catch (IOException e) {
                e.printStackTrace();
            } finally {
                // Se non vuoi salvarla sul dispositivo, cancella il file temporaneo
                currentPhotoFile.delete();
            }
        }
    }


    private File creaFileImmagine() throws IOException {
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date());
        String imageFileName = "JPEG_" + timeStamp + "_";
        File storageDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        return File.createTempFile(imageFileName, ".jpg", storageDir);
    }


    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQUEST_PERMISSIONS) {
            if (checkPermissions()) {
                scattaFoto();
            } else {
                Toast.makeText(this, "Permessi negati!", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
