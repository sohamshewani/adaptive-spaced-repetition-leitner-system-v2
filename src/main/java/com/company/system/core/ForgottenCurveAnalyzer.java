package com.company.system.core;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ForgottenCurveAnalyzer {
    private final Map<String, Double> forgettingCurves = new ConcurrentHashMap<>();

    public void analyze(String flashcard, double performance) {
        if (!forgettingCurves.containsKey(flashcard)) {
            forgettingCurves.put(flashcard, DEFAULT_FORGETTING_CURVE_VALUE);
        }
        forgettingCurves.put(flashcard, performance * forgettingCurves.get(flashcard));
    }

    public double getForgettingCurveValue(String flashcard) {
        return forgettingCurves.getOrDefault(flashcard, DEFAULT_FORGETTING_CURVE_VALUE);
    }
}