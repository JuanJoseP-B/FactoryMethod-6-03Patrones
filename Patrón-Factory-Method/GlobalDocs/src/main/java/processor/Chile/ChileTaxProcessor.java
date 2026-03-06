package com.globaldocs.processor.chile;
import com.globaldocs.model.Document;
import com.globaldocs.processor.AbstractDocumentProcessor;
public class ChileTaxProcessor extends AbstractDocumentProcessor {
    protected void processSpecificLogic(Document d) { System.out.println("[CHI] Processing F29 Tax Form: " + d.getFile().getName()); }
}