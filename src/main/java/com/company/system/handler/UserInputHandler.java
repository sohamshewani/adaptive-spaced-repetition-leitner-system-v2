package com.company.system.handler;

import java.util.List;
import java.util.Scanner;
import java.util.function.Consumer;

public class UserInputHandler {
    private final FlashcardManager flashcardManager = new FlashcardManager();

    public void start() {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println("Enter 'learn' to add a flashcard or 'review' to review one: ");
            String input = scanner.nextLine();
            if (input.equalsIgnoreCase("learn")) {
                learn(scanner);
            } else if (input.equalsIgnoreCase("review")) {
                review(scanner);
            } else if (input.equalsIgnoreCase("exit")) {
                running = false;
            }
        }
    }

    private void learn(Scanner scanner) {
        System.out.println("Enter the flashcard you want to learn: ");
        String flashcard = scanner.nextLine();
        if (flashcard.isEmpty()) {
            return;
        }
        flashcardManager.learn(flashcard);
        System.out.println("Flashcard learned successfully.\n".toString());
    }

    private void review(Scanner scanner) {
        String flashcard = flashcardManager.review();
        if (flashcard == null) {
            System.out.println("No more flashcards to review.\n".toString());
        } else {
            System.out.println("Reviewing: ");
            System.out.print(flashcard);
            System.out.println("Enter your performance (0-1): ");
            double performance = scanner.nextDouble();
            flashcardManager.analyze(flashcard, performance);
        }
    }
}