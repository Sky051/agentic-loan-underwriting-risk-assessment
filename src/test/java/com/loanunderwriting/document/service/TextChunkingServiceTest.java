
package com.loanunderwriting.document.service;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TextChunkingServiceTest {

    private final TextChunkingService service =
            new TextChunkingService();

    @Test
    void shouldReturnEmptyListForEmptyText() {

        List<String> chunks = service.splitIntoChunks("");

        assertTrue(chunks.isEmpty());
    }

    @Test
    void shouldReturnSingleChunkForShortText() {

        String text = "This is a short document.";

        List<String> chunks = service.splitIntoChunks(text);

        assertEquals(1, chunks.size());
        assertEquals(text, chunks.get(0));
    }

    @Test
    void shouldSplitLongTextIntoOverlappingChunks() {

        String text = "A".repeat(1200);

        List<String> chunks = service.splitIntoChunks(text);

        assertEquals(3, chunks.size());

        assertEquals(500, chunks.get(0).length());
        assertEquals(500, chunks.get(1).length());
        assertEquals(400, chunks.get(2).length());

        assertEquals(
                chunks.get(0).substring(400),
                chunks.get(1).substring(0, 100)
        );
    }
}
