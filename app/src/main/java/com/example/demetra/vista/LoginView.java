package com.example.demetra.vista;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

import androidx.fragment.app.Fragment;

import com.example.demetra.Application;
import com.example.demetra.R;


public class LoginView extends Fragment {

    private EditText editTextEmail;
    private EditText editTextPassword;
    public static final String TAG = LoginView.class.getSimpleName();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View fragment = inflater.inflate(R.layout.login_view, container, false);

        editTextEmail = fragment.findViewById(R.id.editTextEmailAddress);
        editTextPassword = fragment.findViewById(R.id.editTextPassword);

        Button loginButton = fragment.findViewById(R.id.loginButton);
        loginButton.setOnClickListener(Application.getInstance().getAuthenticationController().getLoginAction());

        Button registerButton = fragment.findViewById(R.id.registerButton);
        registerButton.setOnClickListener(Application.getInstance().getAuthenticationController().getGoToRegistrationAction());


        return fragment;
    }

}
