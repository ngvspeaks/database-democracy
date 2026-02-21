package com.example.databasedemocracy.model;

public class DataPoint {
    private String label;
    private Double value;

    public DataPoint() {
    }

    public DataPoint(String label, Double value) {
        this.label = label;
        this.value = value;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public Double getValue() {
        return value;
    }

    public void setValue(Double value) {
        this.value = value;
    }
}
