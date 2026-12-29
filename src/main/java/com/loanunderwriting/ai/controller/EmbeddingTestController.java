
package com.loanunderwriting.ai.controller;

import com.loanunderwriting.ai.service.OllamaEmbeddingService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/ai")
public class EmbeddingTestController {

    private final OllamaEmbeddingService embeddingService;

    public EmbeddingTestController(
            OllamaEmbeddingService embeddingService
    ) {
        this.embeddingService = embeddingService;
    }

    @PostMapping("/embed")
    public Map<String, Object> generateEmbedding(
            @RequestBody Map<String, String> request
    ) {

        String text = request.get("text");

        float[] embedding =
                embeddingService.generateEmbedding(text);

        return Map.of(
                "text", text,
                "dimensions", embedding.length,
                "embedding", embedding
        );
    }
}
