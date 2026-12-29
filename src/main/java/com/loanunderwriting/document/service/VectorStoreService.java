
package com.loanunderwriting.document.service;

import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VectorStoreService {

    private final VectorStore vectorStore;

    public VectorStoreService(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    public void storeChunks(List<String> chunks, String fileName) {

        List<Document> documents = new java.util.ArrayList<>();

        for (int i = 0; i < chunks.size(); i++) {

            Document document = new Document(
                    chunks.get(i),
                    java.util.Map.of(
                            "fileName", fileName,
                            "chunkIndex", i
                    )
            );

            documents.add(document);
        }

        vectorStore.add(documents);
    }
}
