package com.example.demetra.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.example.demetra.Application;
import com.example.demetra.R;
import com.example.demetra.adapter.StatisticsAdapter;
import com.example.demetra.controller.CropsController;
import com.example.demetra.controller.ReportController;
import com.example.demetra.entity.MlModelExecution;

import java.util.ArrayList;
import java.util.List;

public class StatisticsView extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View fragment = inflater.inflate(R.layout.statistics_view, container, false);
        View popupView = inflater.inflate(R.layout.popup_filters, null);

        PopupWindow popupWindow = new PopupWindow(popupView,
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT,
                true);

        // Optional: se vuoi che cliccando fuori si chiuda
        popupWindow.setOutsideTouchable(true);
        popupWindow.setElevation(10);
        ReportController.loadReportList(fragment,popupWindow);

        CropsController.loadCropsDropDown(popupView);
        return fragment;
    }


}
