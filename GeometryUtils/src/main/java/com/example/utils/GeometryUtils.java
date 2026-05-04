package com.example.utils;

public class GeometryUtils {

    public static double convertCmToMeter(double cm) {
        return cm / 100.0;
    }

    public static double convertMeterToCm(double meter) {
        return meter * 100.0;
    }

    public static int compareAreas(double a, double b) {
        return Double.compare(a, b);
    }
}
