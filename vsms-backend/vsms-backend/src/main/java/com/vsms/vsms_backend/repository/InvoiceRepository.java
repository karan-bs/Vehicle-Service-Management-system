package com.vsms.vsms_backend.repository;

import com.vsms.vsms_backend.entity.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface InvoiceRepository extends JpaRepository<Invoice, Integer> {
    List<Invoice> findByBooking_Center_CenterId(Integer centerId);
}