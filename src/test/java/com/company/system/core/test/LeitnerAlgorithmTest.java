package com.company.system.core.test;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class LeitnerAlgorithmTest {
    @Test
    public void testLearn() {
        LeitnerAlgorithm algorithm = new LeitnerAlgorithm();
        algorithm.learn("Flashcard 1");
        assertEquals(1, algorithm.currentBox);
    }
}