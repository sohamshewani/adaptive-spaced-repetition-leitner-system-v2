package com.company.system.export.test;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MarkdownExporterTest {
    @Test
    public void testExport() {
        List<String> flashcards = List.of("Flashcard 1", "Flashcard 2");
        MarkdownExporter exporter = new MarkdownExporter();
        String markdown = exporter.export(flashcards);
        assertEquals("- Flashcard 1\n- Flashcard 2\n".toString(), markdown);
    }
}