package com.globaldocs.processor.mexico;
import com.globaldocs.model.Document;
import com.globaldocs.processor.AbstractDocumentProcessor;
public class MexicoTaxProcessor extends AbstractDocumentProcessor {
    protected void processSpecificLogic(Document d) { System.out.println("[MEX] Processing ISR/IVA for Mexico: " + d.getFile().getName()); }
}