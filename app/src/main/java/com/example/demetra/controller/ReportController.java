package com.example.demetra.controller;

import static android.content.Context.MODE_PRIVATE;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.location.Location;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.Spinner;
import android.widget.Toast;

import com.example.demetra.activity.DetailedReportActivity;
import com.example.demetra.activity.MainActivity;
import com.example.demetra.configuration.Application;
import com.example.demetra.R;
import com.example.demetra.adapter.StatisticsAdapter;
import com.example.demetra.configuration.RetrofitClient;
import com.example.demetra.model.Crops;
import com.example.demetra.model.MlModelExecution;
import com.example.demetra.model.PredictionResponse;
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
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;

import retrofit2.Call;

public class ReportController {


    static StatisticsAdapter listAdapter;
    static List<MlModelExecution> reportList = new ArrayList<>();
    static ApiService apiService = RetrofitClient.getClient().create(ApiService.class);

    public static void loadReportList(View view,PopupWindow popupWindow) {
        reportList.clear();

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

        ImageButton filterButton = view.findViewById(R.id.btn_filters);
        filterButton.setOnClickListener(v -> showFilterPopup(v,popupWindow));
    }

    public static void loadReportListMock(View view, PopupWindow popupWindow) {
        reportList = new ArrayList<>();

        SharedPreferences sharedPreferences = Application.getInstance().getCurrentActivity().getSharedPreferences("MyPrefs", MODE_PRIVATE);
        int userId = sharedPreferences.getInt("userId", 15);
        String[] mockDescriptions = {
                "Corn",
                "Corn",
                "Tomato",
                "Grape",
                "Tomato"
        };
        // Mock data
        for (int i = 0; i < 5; i++) {
            MlModelExecution execution = new MlModelExecution();
            execution.setId(i + 1);
            execution.setUserId(userId);
            execution.setMlModelId(200 + (i + 1));
            execution.setPlantId(100 + (i + 1));
            execution.setCropId(300 + (i + 1));
            execution.setPlantDescription(mockDescriptions[i]);

            Date now = new Date();
            execution.setExecutionDate(new Date(now.getTime() - (i * 3600000L))); // ogni record 1h prima
            execution.setCreateDate(new Date(now.getTime() - (i * 86400000L)));   // createDate più vecchia
            execution.setLastModifiedDate(new Date(now.getTime() - (i * 1800000L))); // lastModified più recente
            Location loc = new Location("mock");
            loc.setLatitude(45.46 + (i * 0.001));
            loc.setLongitude(9.19 + (i * 0.001));
            execution.setLocation(loc);
            PredictionResponse prediction = new PredictionResponse();

            List<String> labels = Arrays.asList("Oxygen", "Water", "Nitrogen", "Phosphorus", "Potassium");
            List<Double> predictions = Arrays.asList(0.82, 0.65, 0.91, 0.47, 0.73);

            prediction.setLabels(labels);
            prediction.setPredictions(predictions);

            execution.setPredictionResult(prediction);

            reportList.add(execution);
        }

        // Impostiamo adapter
        ListView listView = view.findViewById(R.id.listview);
        listAdapter = new StatisticsAdapter(Application.getInstance().getCurrentActivity(), reportList);
        listView.setAdapter(listAdapter);
        listView.setClickable(true);
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View itemView, int i, long l) {
                MainActivity mainActivity = (MainActivity) Application.getInstance().getCurrentActivity();
                Intent intent = new Intent(mainActivity, DetailedReportActivity.class);

                mainActivity.startActivity(intent);
            }
        });

        // Bottone filtri mock
        ImageButton filterButton = view.findViewById(R.id.btn_filters);
        filterButton.setOnClickListener(v -> showFilterPopup(v, popupWindow));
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

    public static void loadReportListByCropsWithCharMock(LineChart lineChart, int cropId) {
        reportList = new ArrayList<>();

        SharedPreferences sharedPreferences = Application.getInstance().getCurrentActivity().getSharedPreferences("MyPrefs", MODE_PRIVATE);
        int userId = sharedPreferences.getInt("userId", 15);

        // Mock data
        for (int i = 0; i < 5; i++) {
            MlModelExecution execution = new MlModelExecution();
            execution.setId(i + 1);
            execution.setUserId(userId);
            execution.setMlModelId(200 + (i + 1));
            execution.setPlantId(100 + (i + 1));
            execution.setCropId(cropId);

            Date now = new Date();
            execution.setExecutionDate(new Date(now.getTime() - (i * 3600000L))); // ogni record 1h prima
            execution.setCreateDate(new Date(now.getTime() - (i * 7200000L)));   // createDate più vecchia
            execution.setLastModifiedDate(new Date(now.getTime() - (i * 1800000L))); // lastModified più recente

            // Mock predictionResult con 5 label e valori
            PredictionResponse prediction = new PredictionResponse();
            Random random = new Random();
            List<String> labels = Arrays.asList("Oxygen", "Water");
            List<Double> predictions = Arrays.asList(
                    0.80 + (random.nextDouble() * 0.1 - 0.05), // base 0.80 ±0.05
                    0.60 + (random.nextDouble() * 0.1 - 0.05), // base 0.60 ±0.05
                    0.90 + (random.nextDouble() * 0.1 - 0.05), // base 0.90 ±0.05
                    0.50 + (random.nextDouble() * 0.1 - 0.05), // base 0.50 ±0.05
                    0.70 + (random.nextDouble() * 0.1 - 0.05)  // base 0.70 ±0.05
            );
            prediction.setLabels(labels);
            prediction.setPredictions(predictions);

            execution.setPredictionResult(prediction);

            reportList.add(execution);
        }

        // Usa il metodo esistente per creare il grafico
        charCreate(reportList, lineChart);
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

    private static void showFilterPopup(View anchorView,PopupWindow popupWindow) {
        LayoutInflater inflater = LayoutInflater.from(Application.getInstance().getCurrentActivity());
        View popupView = popupWindow.getContentView();

//        EditText inputFilter = popupView.findViewById(R.id.filter_input);
        Button applyButton = popupView.findViewById(R.id.btn_apply_filters);

        applyButton.setOnClickListener(v -> {
//            String filtro = inputFilter.getText().toString();
            Spinner spinner = popupView.findViewById(R.id.filter_Crop);

// Per ottenere il valore selezionato quando vuoi (es: su un click di bottone)
            int selectedItem = ((Crops) spinner.getSelectedItem()).getId();

            SharedPreferences sharedPreferences = Application.getInstance().getCurrentActivity().getSharedPreferences("MyPrefs", MODE_PRIVATE);
            int userId = sharedPreferences.getInt("userId", 15);
            Call<List<MlModelExecution>> call = apiService.getMlModelExecutionByFilter(selectedItem,userId);
            CallUtil.startCall(call, new SimpleResponseHandler<List<MlModelExecution>>() {
                @Override
                public void onSuccess(List<MlModelExecution> response) {
                    reportList.clear();
                    reportList.addAll(response);
                    listAdapter.notifyDataSetChanged();
                    popupWindow.dismiss();
                    Toast.makeText(Application.getInstance().getCurrentActivity(), "Filtro applicato: " , Toast.LENGTH_SHORT).show();

                }
            });

        });

        popupWindow.showAsDropDown(anchorView, 0, 10);
    }

}
