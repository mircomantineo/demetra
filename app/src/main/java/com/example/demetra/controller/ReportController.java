package com.example.demetra.controller;

import static android.content.Context.MODE_PRIVATE;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.view.View;
import android.widget.ListView;

import com.example.demetra.Application;
import com.example.demetra.R;
import com.example.demetra.adapter.StatisticsAdapter;
import com.example.demetra.configuration.RetrofitClient;
import com.example.demetra.entity.MlModelExecution;
import com.example.demetra.response.SimpleResponseHandler;
import com.example.demetra.retrofit.ApiService;
import com.example.demetra.retrofit.CallUtil;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import retrofit2.Call;

public class ReportController {


    static StatisticsAdapter listAdapter;
    static List<MlModelExecution> reportList = new ArrayList<>();
    static ApiService apiService = RetrofitClient.getClient().create(ApiService.class);

    public static void loadReportList(View view) {
        reportList = new ArrayList<>();

        SharedPreferences sharedPreferences = Application.getInstance().getCurrentActivity().getSharedPreferences("MyPrefs", MODE_PRIVATE);
        int userId = sharedPreferences.getInt("userId", 15);

        // Effettua la chiamata REST
        Call<List<MlModelExecution>> call = apiService.getMlModelExecutionByFilter(null,userId);
        CallUtil.startCall(call, new SimpleResponseHandler<List<MlModelExecution>>() {
            @Override
            public void onSuccess(List<MlModelExecution> response) {
                reportList = response;

                ListView listView = view.findViewById(R.id.listview);
                listAdapter = new StatisticsAdapter(Application.getInstance().getCurrentActivity(), reportList);
                listView.setAdapter(listAdapter); // Impostiamo l'adapter
                listView.setClickable(true); // Impostiamo se il ListView è cliccabile
            }
        });
    }

    public static void loadReportListByCropsWithChar(LineChart lineChart, int cropId) {
        reportList = new ArrayList<>();


        SharedPreferences sharedPreferences = Application.getInstance().getCurrentActivity().getSharedPreferences("MyPrefs", MODE_PRIVATE);
        int userId = sharedPreferences.getInt("userId", 15);

        // Effettua la chiamata REST
        Call<List<MlModelExecution>> call = apiService.getMlModelExecutionByFilter(cropId,userId);
        CallUtil.startCall(call, new SimpleResponseHandler<List<MlModelExecution>>() {
            @Override
            public void onSuccess(List<MlModelExecution> response) {
                reportList = response;
                charCreate(reportList,lineChart);
            }
        });
    }

    private static void charCreate(List<MlModelExecution> reports,LineChart lineChart){


// Dati di esempio: List<TimePrediction>
        reports.sort(Comparator.comparing(MlModelExecution::getCreateDate));
        Map<String, List<Entry>> labelToEntriesMap = new HashMap<>();
        List<String> xLabels = new ArrayList<>();

        for (int i = 0; i < reports.size(); i++) {
            MlModelExecution tp = reports.get(i);
            Date createDate = tp.getCreateDate();
            SimpleDateFormat italianFormatter = new SimpleDateFormat("dd/MM/yyyy", Locale.ITALIAN);
            String italianDate = italianFormatter.format(createDate);
            xLabels.add(italianDate); // Usato poi come label per l'asse X

            List<String> labels = tp.getPredictionResult().getLabels();;
            List<Double> predictions = tp.getPredictionResult().getPredictions();

            for (int j = 0; j < labels.size(); j++) {
                String label = labels.get(j);
                Double prediction = predictions.get(j);

                if (!labelToEntriesMap.containsKey(label)) {
                    labelToEntriesMap.put(label, new ArrayList<>());
                }

                // X = index temporale, Y = valore
                labelToEntriesMap.get(label).add(new Entry(i, prediction.floatValue()));
            }
        }

// Colori per le linee
        int[] colors = {Color.BLUE, Color.RED, Color.GREEN, Color.MAGENTA, Color.CYAN};

        List<ILineDataSet> dataSets = new ArrayList<>();
        int colorIndex = 0;

        for (Map.Entry<String, List<Entry>> entry : labelToEntriesMap.entrySet()) {
            LineDataSet dataSet = new LineDataSet(entry.getValue(), entry.getKey());
            dataSet.setColor(colors[colorIndex % colors.length]);
            dataSet.setCircleColor(colors[colorIndex % colors.length]);
            dataSet.setLineWidth(2f);
            dataSet.setCircleRadius(4f);
            dataSet.setValueTextSize(10f);
            dataSets.add(dataSet);
            colorIndex++;
        }

// Assegna i dati al grafico
        LineData lineData = new LineData(dataSets);
        lineChart.setData(lineData);

// Asse X con le date
        XAxis xAxis = lineChart.getXAxis();
        xAxis.setGranularity(1f);
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setValueFormatter(new IndexAxisValueFormatter(xLabels));

// Pulizia grafico
        lineChart.getDescription().setEnabled(false);
        lineChart.getLegend().setEnabled(true);
        lineChart.invalidate(); // Refresh

    }
}
