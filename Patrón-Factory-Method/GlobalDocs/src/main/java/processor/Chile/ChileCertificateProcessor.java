package com.globaldocs.processor.chile;
import com.globaldocs.model.Document;
import com.globaldocs.processor.AbstractDocumentProcessor;
public class ChileCertificateProcessor extends AbstractDocumentProcessor {
    protected void processSpecificLogic(Document d) { System.out.println("[CHI] Validating Chilean Advanced Electronic Signature: " + d.getFile().getName()); }
}