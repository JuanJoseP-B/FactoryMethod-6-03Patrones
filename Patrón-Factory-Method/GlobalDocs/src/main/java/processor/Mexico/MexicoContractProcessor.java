package com.globaldocs.processor.mexico;
import com.globaldocs.model.Document;
import com.globaldocs.processor.AbstractDocumentProcessor;
public class MexicoContractProcessor extends AbstractDocumentProcessor {
    protected void processSpecificLogic(Document d) { System.out.println("[MEX] Legal Review under Mexican Civil Code: " + d.getFile().getName()); }
}