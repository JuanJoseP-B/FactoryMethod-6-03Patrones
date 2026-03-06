package com.globaldocs.processor.mexico;
import com.globaldocs.model.Document;
import com.globaldocs.processor.AbstractDocumentProcessor;
public class MexicoFinancialProcessor extends AbstractDocumentProcessor {
    protected void processSpecificLogic(Document d) { System.out.println("[MEX] Applying NIF (Mexico) standards: " + d.getFile().getName()); }
}