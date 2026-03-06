package com.globaldocs.processor.colombia;

import com.globaldocs.model.Document;
import com.globaldocs.processor.AbstractDocumentProcessor;
import com.globaldocs.exception.DocumentProcessingException;

public class ColombiaInvoiceProcessor extends AbstractDocumentProcessor {
    @Override
    protected void processRegionalLogic(Document document) throws DocumentProcessingException {
        // Colombia specific logic (DIAN / CUFE validation)
        System.out.println("[COLOMBIA] Processing Invoice: " + document.getFile().getName());
        if (document.getFile().length() == 0) throw new DocumentProcessingException("Empty file for Colombia.");
    }
}