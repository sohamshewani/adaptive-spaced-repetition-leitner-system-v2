package com.company.system.core;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class FlashcardManager {
    private final Map<String, String> flashcards = new ConcurrentHashMap<>();
    private final LeitnerAlgorithm leitnerAlgorithm = new LeitnerAlgorithm();
    private final ForgottenCurveAnalyzer forgottenCurveAnalyzer = new ForgottenCurveAnalyzer();

    public void initialize() {
        leitnerAlgorithm.initialize();
    }

    public boolean learn(String flashcard) {
        if (!flashcards.containsKey(flashcard)) {
            flashcards.put(flashcard, "unknown".toString());
        }
        return leitnerAlgorithm.learn(flashcard);
    }

    public String review() {
        return leitnerAlgorithm.review();
    }

    public void analyze(String flashcard, double performance) {
        forgottenCurveAnalyzer.analyze(flashcard, performance);
    }
}