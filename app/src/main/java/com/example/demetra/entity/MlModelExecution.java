package com.example.demetra.entity;

import com.example.demetra.util.DateDeserializer;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

import java.util.Date;

public class MlModelExecution {
    private int id;
    private int userId;
    private int mlModelId;
    @JsonAdapter(DateDeserializer.class)
    private Date executionDate;
    private PredictionResponse predictionResult;
    private int plantId;
    @JsonAdapter(DateDeserializer.class)
    @SerializedName("created_at")
    private  Date createdAt;
    @JsonAdapter(DateDeserializer.class)
    private Date lastModifiedDate;
    private int cropId;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getMlModelId() {
        return mlModelId;
    }

    public void setMlModelId(int mlModelId) {
        this.mlModelId = mlModelId;
    }

    public Date getExecutionDate() {
        return executionDate;
    }

    public void setExecutionDate(Date executionDate) {
        this.executionDate = executionDate;
    }

    public PredictionResponse getPredictionResult() {
        return predictionResult;
    }

    public void setPredictionResult(PredictionResponse predictionResult) {
        this.predictionResult = predictionResult;
    }

    public int getPlantId() {
        return plantId;
    }

    public void setPlantId(int plantId) {
        this.plantId = plantId;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Date getLastModifiedDate() {
        return lastModifiedDate;
    }

    public void setLastModifiedDate(Date lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    public int getCropId() {
        return cropId;
    }

    public void setCropId(int cropId) {
        this.cropId = cropId;
    }
}
