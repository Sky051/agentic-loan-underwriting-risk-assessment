
package com.loanunderwriting.document.dto;

import java.util.List;

public record DocumentProcessingResponse(
        String fileName,
        int totalCharacters,
        int totalChunks,
        List<String> chunks
) {}
