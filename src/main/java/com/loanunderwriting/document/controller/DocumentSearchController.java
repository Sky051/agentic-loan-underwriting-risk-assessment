
package com.loanunderwriting.document.controller;

import com.loanunderwriting.document.service.DocumentSearchService;
import org.springframework.ai.document.Document;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/documents")
public class DocumentSearchController {

    private final DocumentSearchService documentSearchService;

    public DocumentSearchController(
            DocumentSearchService documentSearchService
    ) {
        this.documentSearchService = documentSearchService;
    }

    @PostMapping("/search")
    public List<Map<String, Object>> searchDocuments(
            @RequestBody Map<String, String> request
    ) {

        String query = request.get("query");

        List<Document> results =
                documentSearchService.searchSimilarDocuments(query);

        return results.stream()
                .map(document -> Map.<String, Object>of(
                        "content", document.getText(),
                        "metadata", document.getMetadata(),
                        "score", document.getScore()
                ))
                .toList();
    }
}
