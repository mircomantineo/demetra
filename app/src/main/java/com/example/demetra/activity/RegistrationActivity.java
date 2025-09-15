package com.example.demetra.activity;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.demetra.configuration.Application;
import com.example.demetra.R;
import com.example.demetra.view.RegistrationView;

public class RegistrationActivity extends AppCompatActivity {

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Application.getInstance().setCurrentActivity(this);
        this.setContentView(R.layout.activity_register);
    }

    public RegistrationView getRegistrationView() {
        return (RegistrationView)this.getSupportFragmentManager().findFragmentById(R.id.registrationView);
    }
}
