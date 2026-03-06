package com.globaldocs.processor.chile;
import com.globaldocs.model.Document;
import com.globaldocs.processor.AbstractDocumentProcessor;
public class ChileFinancialProcessor extends AbstractDocumentProcessor {
    protected void processSpecificLogic(Document d) { System.out.println("[CHI] Applying Chilean IFRS standards: " + d.getFile().getName()); }
}