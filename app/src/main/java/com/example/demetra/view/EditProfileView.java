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

public class EditProfileView extends Fragment {
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View fragment = inflater.inflate(R.layout.edit_profile_view, container, false);

        Button btnSaveProfile = fragment.findViewById(R.id.btnSaveProfile);

        return fragment;
    }
}
