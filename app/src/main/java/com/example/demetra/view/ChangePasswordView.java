package com.example.demetra.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.example.demetra.R;
import com.example.demetra.configuration.Application;

public class ChangePasswordView extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View fragment = inflater.inflate(R.layout.change_password_view, container, false);

        Button btnConfirmPasswordChange = fragment.findViewById(R.id.btnConfirmPasswordChange);
        // Inizializzo i campi
        EditText etNewPassword = fragment.findViewById(R.id.etNewPassword);
        EditText etConfirmPassword = fragment.findViewById(R.id.etConfirmPassword);

        btnConfirmPasswordChange.setOnClickListener(v -> {
            String newPassword = etNewPassword.getText().toString().trim();
            String confirmPassword = etConfirmPassword.getText().toString().trim();

            String validationResult = Application.getInstance().getSettingController().validatePasswords(newPassword, confirmPassword);

            if (validationResult == null) {
                // Password valida → procedi
                //CHIAMATA REST PER CAMBIARE LA PASSWORD
            } else {
                // Password NON valida → mostra errore
                Toast.makeText(requireContext(), validationResult, Toast.LENGTH_SHORT).show();
            }
        });
        return fragment;
    }


}
