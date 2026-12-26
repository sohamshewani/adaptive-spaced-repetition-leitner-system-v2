package com.company.system.core;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class LeitnerAlgorithm {
    private final Map<Integer, List<String>> boxMap = new ConcurrentHashMap<>();
    private int currentBox = 1;

    public void initialize() {
        for (int i = 1; i <= 5; i++) {
            boxMap.put(i, new ArrayList<>());
        }
    }

    public boolean learn(String flashcard) {
        if (boxMap.get(currentBox).isEmpty()) {
            currentBox++;
        } else {
            boxMap.get(currentBox).add(flashcard);
        }
        return true;
    }

    public String review() {
        if (!boxMap.get(currentBox).isEmpty()) {
            return boxMap.get(currentBox).remove(0);
        }
        currentBox = 1;
        return null;
    }
}