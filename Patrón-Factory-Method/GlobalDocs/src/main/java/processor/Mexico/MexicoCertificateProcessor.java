package com.globaldocs.processor.mexico;
import com.globaldocs.model.Document;
import com.globaldocs.processor.AbstractDocumentProcessor;
public class MexicoCertificateProcessor extends AbstractDocumentProcessor {
    protected void processSpecificLogic(Document d) { System.out.println("[MEX] Validating e.firma (SAT): " + d.getFile().getName()); }
}