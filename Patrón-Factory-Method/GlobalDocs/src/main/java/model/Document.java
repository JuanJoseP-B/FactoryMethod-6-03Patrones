package com.globaldocs.model;

import java.io.File;

public class Document {
    private File file;
    private DocumentType type;
    private Country country;

    public Document(File file, DocumentType type, Country country) {
        this.file = file;
        this.type = type;
        this.country = country;
    }

    public File getFile() { return file; }
    public DocumentType getType() { return type; }
    public Country getCountry() { return country; }
}