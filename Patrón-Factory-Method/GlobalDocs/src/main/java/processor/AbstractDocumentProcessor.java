package com.globaldocs.processor;

import com.globaldocs.model.Document;
import com.globaldocs.exception.DocumentProcessingException;
import java.util.Arrays;
import java.util.List;

public abstract class AbstractDocumentProcessor implements DocumentProcessor {

    // Requirements: .pdf, .docx, .md, .csv, .txt, .xlsx
    private static final List<String> ALLOWED_EXTENSIONS = Arrays.asList(
            ".pdf", ".docx", ".md", ".csv", ".txt", ".xlsx"
    );

    @Override
    public final void process(Document document) throws DocumentProcessingException {
        validateFormat(document.getFile().getName());
        processRegionalLogic(document);
    }

    private void validateFormat(String fileName) throws DocumentProcessingException {
        String extension = "";
        int i = fileName.lastIndexOf('.');
        if (i > 0) {
            extension = fileName.substring(i).toLowerCase();
        }

        if (!ALLOWED_EXTENSIONS.contains(extension)) {
            throw new DocumentProcessingException("Invalid format: " + extension);
        }
    }

    // Every specific country processor must implement this
    protected abstract void processRegionalLogic(Document document) throws DocumentProcessingException;
}