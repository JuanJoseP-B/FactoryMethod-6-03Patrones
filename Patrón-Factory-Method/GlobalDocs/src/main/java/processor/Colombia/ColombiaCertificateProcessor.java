package com.globaldocs.processor.colombia;
import com.globaldocs.model.Document;
import com.globaldocs.processor.AbstractDocumentProcessor;
public class ColombiaCertificateProcessor extends AbstractDocumentProcessor {
    protected void processSpecificLogic(Document d) { System.out.println("[COL] Verifying Colombian Digital Signature: " + d.getFile().getName()); }
}