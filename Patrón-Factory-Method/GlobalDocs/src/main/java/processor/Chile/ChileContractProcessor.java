package com.globaldocs.processor.chile;
import com.globaldocs.model.Document;
import com.globaldocs.processor.AbstractDocumentProcessor;
public class ChileContractProcessor extends AbstractDocumentProcessor {
    protected void processSpecificLogic(Document d) { System.out.println("[CHI] Checking Chilean Notarial laws: " + d.getFile().getName()); }
}