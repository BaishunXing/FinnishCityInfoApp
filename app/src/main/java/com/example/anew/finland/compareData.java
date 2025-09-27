package com.example.anew.finland;

public class compareData implements com.jjoe64.graphview.series.DataPointInterface {
    private double label;
    private double value;

    public compareData(double label, int value) {
        this.label = label;
        this.value = value;
    }

    public double getLabel() {
        return label;
    }

    public double getValue() {
        return value;
    }

    @Override
    public double getX() {
        return label;
    }

    @Override
    public double getY() {
        return value;
    }
}
