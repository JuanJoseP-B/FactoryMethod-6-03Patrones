package com.globaldocs.processor.argentina;
import com.globaldocs.model.Document;
import com.globaldocs.processor.AbstractDocumentProcessor;
public class ArgentinaContractProcessor extends AbstractDocumentProcessor {
    protected void processSpecificLogic(Document d) { System.out.println("[ARG] Legal validation for Argentina Jurisdictions: " + d.getFile().getName()); }
}