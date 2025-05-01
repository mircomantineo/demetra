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

        ReportController.loadReportList(fragment);

        return fragment;
    }


}
