package com.example.demetra.model;

import android.location.Location;

import java.util.Date;

public class MlModelExecution {
    private int id;
    private int userId;
    private int mlModelId;

    private Date executionDate;

    private Location location;

    private PredictionResponse predictionResult;
    private int plantId;


    private  Date createDate;

    private Date lastModifiedDate;
    private int cropId;

    private String plantDescription;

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

    public String getPlantDescription() {
        return plantDescription;
    }

    public void setPlantDescription(String plantDescription) {
        this.plantDescription = plantDescription;
    }

    public int getPlantId() {
        return plantId;
    }

    public void setPlantId(int plantId) {
        this.plantId = plantId;
    }

    public Date getCreateDate() {
        return createDate;
    }

    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    public Date getLastModifiedDate() {
        return lastModifiedDate;
    }

    public void setLastModifiedDate(Date lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public int getCropId() {
        return cropId;
    }

    public void setCropId(int cropId) {
        this.cropId = cropId;
    }
}
