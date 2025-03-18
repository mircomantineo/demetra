package com.example.demetra.activity;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.demetra.R;
import com.example.demetra.vista.LoginView;

public class LoginActivity extends AppCompatActivity {

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.setContentView(R.layout.activity_login);
    }

    public LoginView getVistaLogin() {
        return (LoginView)this.getSupportFragmentManager().findFragmentById(R.id.vistaLogin);
    }

}
