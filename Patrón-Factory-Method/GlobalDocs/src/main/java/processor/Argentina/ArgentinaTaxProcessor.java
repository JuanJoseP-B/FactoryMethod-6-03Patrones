package com.globaldocs.processor.argentina;
import com.globaldocs.model.Document;
import com.globaldocs.processor.AbstractDocumentProcessor;
public class ArgentinaTaxProcessor extends AbstractDocumentProcessor {
    protected void processSpecificLogic(Document d) { System.out.println("[ARG] Calculating IIBB (Ingresos Brutos): " + d.getFile().getName()); }
}