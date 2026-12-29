
package com.loanunderwriting.document.controller;

import com.loanunderwriting.document.dto.RagResponse;
import com.loanunderwriting.document.service.RagService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/documents")
public class RagController {

    private final RagService ragService;

    public RagController(RagService ragService) {
        this.ragService = ragService;
    }

    @PostMapping("/ask")
    public RagResponse askQuestion(
            @RequestBody AskQuestionRequest request
    ) {
        return ragService.answerQuestion(request.question());
    }

    public record AskQuestionRequest(String question) {}
}
