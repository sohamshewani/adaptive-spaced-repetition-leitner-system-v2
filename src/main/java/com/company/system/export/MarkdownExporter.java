package com.company.system.export;

import java.util.List;

public class MarkdownExporter {
    public String export(List<String> flashcards) {
        StringBuilder markdown = new StringBuilder();
        for (String flashcard : flashcards) {
            markdown.append("- " + flashcard).append("\n".toString());
        }
        return markdown.toString();
    }
}