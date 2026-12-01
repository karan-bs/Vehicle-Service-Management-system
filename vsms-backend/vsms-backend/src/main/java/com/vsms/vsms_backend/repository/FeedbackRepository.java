package com.vsms.vsms_backend.repository;

import com.vsms.vsms_backend.entity.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FeedbackRepository extends JpaRepository<Feedback, Integer> {
    List<Feedback> findByCustomer_CustomerId(Integer customerId);
    List<Feedback> findByBooking_Center_CenterId(Integer centerId);
}