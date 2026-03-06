package com.globaldocs.processor.colombia;
import com.globaldocs.model.Document;
import com.globaldocs.processor.AbstractDocumentProcessor;
public class ColombiaContractProcessor extends AbstractDocumentProcessor {
    protected void processSpecificLogic(Document d) { System.out.println("[COL] Checking Notary standards in Colombia: " + d.getFile().getName()); }
}