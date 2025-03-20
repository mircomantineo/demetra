package com.example.demetra.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import com.example.demetra.Application;
import com.example.demetra.R;

public class SettingView extends Fragment {
    private CardView cardView1, cardView2;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View fragment = inflater.inflate(R.layout.setting_view, container, false);
        // Trova le CardView dal layout
        cardView1 = fragment.findViewById(R.id.EditUserCardView);  // Assicurati di usare l'ID corretto
        cardView2 = fragment.findViewById(R.id.ChangePasswordCardView);  // Assicurati di usare l'ID corretto

        // Imposta i listener per il click
        cardView1.setOnClickListener(Application.getInstance().getSettingController().getChangePassword());

        cardView2.setOnClickListener(Application.getInstance().getSettingController().getChangePassword());
        return fragment;
    }
}
