
package com.loanunderwriting.document.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TextChunkingService {

    private static final int CHUNK_SIZE = 500;
    private static final int OVERLAP = 100;

    public List<String> splitIntoChunks(String text) {

        List<String> chunks = new ArrayList<>();

        if (text == null || text.isBlank()) {
            return chunks;
        }

        int start = 0;
        int textLength = text.length();

        while (start < textLength) {

            int end = Math.min(
                    start + CHUNK_SIZE,
                    textLength
            );

            String chunk = text.substring(start, end).trim();

            if (!chunk.isEmpty()) {
                chunks.add(chunk);
            }

            if (end == textLength) {
                break;
            }

            start = end - OVERLAP;
        }

        return chunks;
    }
}
