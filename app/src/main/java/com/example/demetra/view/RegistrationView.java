package com.example.demetra.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;

import androidx.fragment.app.Fragment;

import com.example.demetra.configuration.Application;
import com.example.demetra.R;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class RegistrationView extends Fragment {
    Map<String, Integer> profileMap = new LinkedHashMap<>();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View fragment = inflater.inflate(R.layout.register_view, container, false);

        Spinner profileSpinner = fragment.findViewById(R.id.profileSpinner);

        profileMap.put("--Select profile--", 0);
        profileMap.put("Admin", 1);
        profileMap.put("User", 2);
        profileMap.put("Guest", 3);

        // Recupera i nomi dal profilo
        List<String> profileNames = new ArrayList<>(profileMap.keySet());

        // Crea l'adapter per lo Spinner con i nomi dei profili
        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_item, profileNames);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        // Assegna l'adapter allo Spinner
        profileSpinner.setAdapter(adapter);

        // Assegna l'azione al bottone
        Button registerButton = fragment.findViewById(R.id.registerButton);
        registerButton.setOnClickListener(Application.getInstance().getAuthenticationController().getRegistrationAction());


        return fragment;
    }

    public Map<String, Integer> getProfileMap() {
        return profileMap;
    }

    public void setProfileMap(Map<String, Integer> profileMap) {
        this.profileMap = profileMap;
    }
}
