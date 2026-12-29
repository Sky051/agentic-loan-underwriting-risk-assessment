
package com.loanunderwriting.document.service;

import com.loanunderwriting.document.dto.DocumentProcessingResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public class DocumentProcessingService {

    private final PdfExtractionService pdfExtractionService;
    private final TextChunkingService textChunkingService;
    private final VectorStoreService vectorStoreService;

    public DocumentProcessingService(
            PdfExtractionService pdfExtractionService,
            TextChunkingService textChunkingService,
            VectorStoreService vectorStoreService
    ) {
        this.pdfExtractionService = pdfExtractionService;
        this.textChunkingService = textChunkingService;
        this.vectorStoreService = vectorStoreService;
    }

    public DocumentProcessingResponse processDocument(
            MultipartFile file
    ) {

        // Step 1: Extract text
        String extractedText =
                pdfExtractionService.extractText(file);

        // Step 2: Split text into chunks
        List<String> chunks =
                textChunkingService.splitIntoChunks(extractedText);

        // Step 3: Generate embeddings and store chunks
        vectorStoreService.storeChunks(
                chunks,
                file.getOriginalFilename()
        );

        // Step 4: Return processing summary
        return new DocumentProcessingResponse(
                file.getOriginalFilename(),
                extractedText.length(),
                chunks.size(),
                chunks
        );
    }
}
