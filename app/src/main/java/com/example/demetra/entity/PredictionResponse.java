package com.example.demetra.entity;

import java.util.List;

public class PredictionResponse {
    private List<String> labels;
    private List<Double> predictions;

    // Getter e Setter
    public List<String> getLabels() {
        return labels;
    }

    public void setLabels(List<String> labels) {
        this.labels = labels;
    }

    public List<Double> getPredictions() {
        return predictions;
    }

    public void setPredictions(List<Double> predictions) {
        this.predictions = predictions;
    }
}