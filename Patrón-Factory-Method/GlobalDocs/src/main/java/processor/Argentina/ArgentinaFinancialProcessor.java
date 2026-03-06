package com.globaldocs.processor.argentina;
import com.globaldocs.model.Document;
import com.globaldocs.processor.AbstractDocumentProcessor;
public class ArgentinaFinancialProcessor extends AbstractDocumentProcessor {
    protected void processSpecificLogic(Document d) { System.out.println("[ARG] Applying RT (Resoluciones Técnicas): " + d.getFile().getName()); }
}