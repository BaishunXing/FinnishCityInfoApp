package com.example.anew.finland;

import android.app.Application;

import java.util.ArrayList;
import java.util.HashMap;

public class BasicApplication extends Application {
    private FIFOList<String>  CITY_NAME = new  FIFOList<String>();
    private HashMap<String,ArrayList<MunicipalityData>> CITY_INFORMATION = new HashMap<String,ArrayList<MunicipalityData>>();

    public BasicApplication(HashMap<String, ArrayList<MunicipalityData>> CITY_INFORMATION) {
        this.CITY_INFORMATION = CITY_INFORMATION;
    }

    public BasicApplication() {
    }

    public FIFOList<String> getCITY_NAME() {
        return CITY_NAME;
    }

    public void setCITY_NAME(FIFOList<String> CITY_NAME) {
        this.CITY_NAME = CITY_NAME;
    }

    public HashMap<String, ArrayList<MunicipalityData>> getCITY_INFORMATION() {
        return CITY_INFORMATION;
    }

    public void setCITY_INFORMATION(HashMap<String, ArrayList<MunicipalityData>> CITY_INFORMATION) {
        this.CITY_INFORMATION = CITY_INFORMATION;
    }
}
