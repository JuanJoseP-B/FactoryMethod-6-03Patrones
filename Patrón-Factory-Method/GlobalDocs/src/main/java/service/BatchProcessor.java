package com.globaldocs.service;
import com.globaldocs.factory.CountryCreator;
import com.globaldocs.model.Document;
import com.globaldocs.processor.DocumentProcessor;
import java.util.List;

public class BatchProcessor {
    public String runBatch(CountryCreator creator, List<Document> docs) {
        StringBuilder sb = new StringBuilder("--- Batch Processing Started ---\n");
        for (Document d : docs) {
            try {
                DocumentProcessor p = creator.createProcessor(d.getType());
                p.process(d);
                sb.append("[OK] ").append(d.getFile().getName()).append("\n");
            } catch (Exception e) {
                sb.append("[ERROR] ").append(d.getFile().getName()).append(": ").append(e.getMessage()).append("\n");
            }
        }
        return sb.toString();
    }
}