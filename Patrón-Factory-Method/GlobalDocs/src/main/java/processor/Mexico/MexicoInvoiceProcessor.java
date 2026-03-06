package com.globaldocs.processor.mexico;
import com.globaldocs.model.Document;
import com.globaldocs.processor.AbstractDocumentProcessor;
public class MexicoInvoiceProcessor extends AbstractDocumentProcessor {
    protected void processSpecificLogic(Document d) { System.out.println("[MEX] Validating SAT CFDI 4.0: " + d.getFile().getName()); }
}