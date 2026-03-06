package com.globaldocs.factory;
import com.globaldocs.model.DocumentType;
import com.globaldocs.processor.DocumentProcessor;
import com.globaldocs.processor.chile.*;

public class ChileCreator extends CountryCreator {
    @Override
    public DocumentProcessor createProcessor(DocumentType type) {
        return switch (type) {
            case ELECTRONIC_INVOICE -> new ChileInvoiceProcessor();
            case LEGAL_CONTRACT -> new ChileContractProcessor();
            case FINANCIAL_REPORT -> new ChileFinancialProcessor();
            case DIGITAL_CERTIFICATE -> new ChileCertificateProcessor();
            case TAX_DECLARATION -> new ChileTaxProcessor();
        };
    }
}