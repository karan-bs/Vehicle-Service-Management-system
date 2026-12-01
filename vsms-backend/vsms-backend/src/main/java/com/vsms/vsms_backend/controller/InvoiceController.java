package com.vsms.vsms_backend.controller;

import com.vsms.vsms_backend.entity.Invoice;
import com.vsms.vsms_backend.service.InvoiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/invoices")
public class InvoiceController {

    @Autowired
    private InvoiceService invoiceService;

    @PostMapping
    public Invoice generate(@RequestBody Invoice invoice) {
        return invoiceService.generateInvoice(invoice);
    }

    @GetMapping
    public List<Invoice> all() {
        return invoiceService.getAllInvoices();
    }

    // MANAGER: invoices of their own service center
    @GetMapping("/center/{centerId}")
    public List<Invoice> byCenter(@PathVariable Integer centerId) {
        return invoiceService.getInvoicesByCenter(centerId);
    }

    @PatchMapping("/{id}/pay")
    public Invoice markPaid(@PathVariable Integer id) {
        return invoiceService.markPaid(id);
    }
}