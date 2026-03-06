package com.globaldocs.factory;
import com.globaldocs.model.DocumentType;
import com.globaldocs.processor.DocumentProcessor;

public abstract class CountryCreator {
    public abstract DocumentProcessor createProcessor(DocumentType type);
}