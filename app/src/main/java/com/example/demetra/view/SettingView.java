package com.example.demetra.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import com.example.demetra.configuration.Application;
import com.example.demetra.R;

public class SettingView extends Fragment {
    private CardView cardView1, cardView2;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View fragment = inflater.inflate(R.layout.setting_view, container, false);
        // Trova le CardView dal layout
        cardView1 = fragment.findViewById(R.id.EditUserCardView);
        cardView2 = fragment.findViewById(R.id.ChangePasswordCardView);

        // Imposta i listener per il click
        cardView1.setOnClickListener(Application.getInstance().getSettingController().getGoToEditProfile());

        cardView2.setOnClickListener(Application.getInstance().getSettingController().getGoToChangePassword());
        return fragment;
    }
}
