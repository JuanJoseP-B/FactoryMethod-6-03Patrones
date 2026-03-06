package com.globaldocs.processor.chile;
import com.globaldocs.model.Document;
import com.globaldocs.processor.AbstractDocumentProcessor;
public class ChileInvoiceProcessor extends AbstractDocumentProcessor {
    protected void processSpecificLogic(Document d) { System.out.println("[CHI] Validating SII (Chile) DTE: " + d.getFile().getName()); }
}