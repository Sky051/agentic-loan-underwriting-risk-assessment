
package com.loanunderwriting.document.controller;

import com.loanunderwriting.document.dto.DocumentProcessingResponse;
import com.loanunderwriting.document.service.DocumentProcessingService;
import com.loanunderwriting.document.service.PdfExtractionService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/documents")
public class PdfController {

    private final PdfExtractionService pdfExtractionService;
    private final DocumentProcessingService documentProcessingService;

    public PdfController(
            PdfExtractionService pdfExtractionService,
            DocumentProcessingService documentProcessingService
    ) {
        this.pdfExtractionService = pdfExtractionService;
        this.documentProcessingService = documentProcessingService;
    }

    @PostMapping(
            value = "/extract",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public Map<String, Object> extractPdf(
            @RequestParam("file") MultipartFile file
    ) {

        String extractedText =
                pdfExtractionService.extractText(file);

        return Map.of(
                "fileName", file.getOriginalFilename(),
                "textLength", extractedText.length(),
                "extractedText", extractedText
        );
    }

    @PostMapping(
            value = "/process",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public DocumentProcessingResponse processPdf(
            @RequestParam("file") MultipartFile file
    ) {

        return documentProcessingService.processDocument(file);
    }
}
