package com.globaldocs.processor.colombia;
import com.globaldocs.model.Document;
import com.globaldocs.processor.AbstractDocumentProcessor;
public class ColombiaTaxProcessor extends AbstractDocumentProcessor {
    protected void processSpecificLogic(Document d) { System.out.println("[COL] Calculating Retención en la Fuente: " + d.getFile().getName()); }
}