package com.globaldocs.factory;
import com.globaldocs.model.DocumentType;
import com.globaldocs.processor.DocumentProcessor;
import com.globaldocs.processor.colombia.*;

public class ColombiaCreator extends CountryCreator {
    @Override
    public DocumentProcessor createProcessor(DocumentType type) {
        return switch (type) {
            case ELECTRONIC_INVOICE -> new ColombiaInvoiceProcessor();
            case LEGAL_CONTRACT -> new ColombiaContractProcessor();
            case FINANCIAL_REPORT -> new ColombiaFinancialProcessor();
            case DIGITAL_CERTIFICATE -> new ColombiaCertificateProcessor();
            case TAX_DECLARATION -> new ColombiaTaxProcessor();
        };
    }
}