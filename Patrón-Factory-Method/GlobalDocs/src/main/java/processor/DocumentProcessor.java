package com.globaldocs.processor;

import com.globaldocs.model.Document;
import com.globaldocs.exception.DocumentProcessingException;

public interface DocumentProcessor {
    void process(Document document) throws DocumentProcessingException;
}