package com.example.demetra.activity;

import android.os.Bundle;

import com.example.demetra.R;

public class ChangePasswordActivity extends  BaseActivity{

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Carica il layout specifico per MainActivity
        getLayoutInflater().inflate(R.layout.activity_change_password, findViewById(R.id.page_container));


    }
}
