package com.company.system.config;

public class Config {
    private static final String FORGETTING_CURVE_KEY = "forgottenCurveKey";
    private static final double DEFAULT_FORGETTING_CURVE_VALUE = 0.95;

    private Config() {} // Prevent instantiation

    public static double getForgottenCurveValue() {
        return System.getProperty(FORGETTING_CURVE_KEY, Double.toString(DEFAULT_FORGETTING_CURVE_VALUE)).toDouble();
    }
}