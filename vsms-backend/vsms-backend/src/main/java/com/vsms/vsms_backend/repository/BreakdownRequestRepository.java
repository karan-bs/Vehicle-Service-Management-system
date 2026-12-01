package com.vsms.vsms_backend.repository;

import com.vsms.vsms_backend.entity.BreakdownRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BreakdownRequestRepository extends JpaRepository<BreakdownRequest, Integer> {
    List<BreakdownRequest> findByCustomer_CustomerId(Integer customerId);
    List<BreakdownRequest> findByStatus(String status);
    List<BreakdownRequest> findByCenter_CenterId(Integer centerId);
}