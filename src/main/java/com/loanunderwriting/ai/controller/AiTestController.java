
package com.loanunderwriting.ai.controller;

import com.loanunderwriting.ai.service.OllamaChatService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/ai")
public class AiTestController {

    private final OllamaChatService ollamaChatService;

    public AiTestController(OllamaChatService ollamaChatService) {
        this.ollamaChatService = ollamaChatService;
    }

    @GetMapping("/test")
    public Map<String, String> testOllama() {

        String response = ollamaChatService.generateResponse(
                "Explain what loan underwriting means in simple terms."
        );

        return Map.of("response", response);
    }
}
