package com.vsms.vsms_backend.service;

import com.vsms.vsms_backend.entity.Invoice;
import com.vsms.vsms_backend.repository.InvoiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class InvoiceService {

    @Autowired
    private InvoiceRepository invoiceRepository;

    public Invoice generateInvoice(Invoice invoice) {
        return invoiceRepository.save(invoice);
    }

    public List<Invoice> getAllInvoices() {
        return invoiceRepository.findAll();
    }

    public List<Invoice> getInvoicesByCenter(Integer centerId) {
        return invoiceRepository.findByBooking_Center_CenterId(centerId);
    }

    public Invoice markPaid(Integer id) {
        Invoice invoice = invoiceRepository.findById(id).orElse(null);
        if (invoice == null) return null;
        invoice.setPaymentStatus("PAID");
        return invoiceRepository.save(invoice);
    }
}