package com.globaldocs.factory;
import com.globaldocs.model.DocumentType;
import com.globaldocs.processor.DocumentProcessor;
import com.globaldocs.processor.argentina.*;

public class ArgentinaCreator extends CountryCreator {
    @Override
    public DocumentProcessor createProcessor(DocumentType type) {
        return switch (type) {
            case ELECTRONIC_INVOICE -> new ArgentinaInvoiceProcessor();
            case LEGAL_CONTRACT -> new ArgentinaContractProcessor();
            case FINANCIAL_REPORT -> new ArgentinaFinancialProcessor();
            case DIGITAL_CERTIFICATE -> new ArgentinaCertificateProcessor();
            case TAX_DECLARATION -> new ArgentinaTaxProcessor();
        };
    }
}