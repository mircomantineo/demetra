package com.example.demetra.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.demetra.R;

public class DetailedCropsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent intent = this.getIntent();

        int id = intent.getIntExtra("id",0);
        this.setContentView(R.layout.detail_crop_view);

        TextView textViewId = findViewById(R.id.textViewId);
        textViewId.setText("ID: " + id);
    }

}
