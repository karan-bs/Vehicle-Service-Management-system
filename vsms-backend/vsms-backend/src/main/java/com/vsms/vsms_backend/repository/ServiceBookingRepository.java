package com.vsms.vsms_backend.repository;

import com.vsms.vsms_backend.entity.ServiceBooking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ServiceBookingRepository extends JpaRepository<ServiceBooking, Integer> {
    List<ServiceBooking> findByCustomer_CustomerId(Integer customerId);
    List<ServiceBooking> findByStatus(String status);
    List<ServiceBooking> findByCenter_CenterId(Integer centerId);
}