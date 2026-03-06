package com.globaldocs.factory;
import com.globaldocs.model.DocumentType;
import com.globaldocs.processor.DocumentProcessor;
import com.globaldocs.processor.mexico.*;

public class MexicoCreator extends CountryCreator {
    @Override
    public DocumentProcessor createProcessor(DocumentType type) {
        return switch (type) {
            case ELECTRONIC_INVOICE -> new MexicoInvoiceProcessor();
            case LEGAL_CONTRACT -> new MexicoContractProcessor();
            case FINANCIAL_REPORT -> new MexicoFinancialProcessor();
            case DIGITAL_CERTIFICATE -> new MexicoCertificateProcessor();
            case TAX_DECLARATION -> new MexicoTaxProcessor();
        };
    }
}