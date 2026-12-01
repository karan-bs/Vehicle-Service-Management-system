package com.vsms.vsms_backend.service;

import com.vsms.vsms_backend.entity.Feedback;
import com.vsms.vsms_backend.repository.FeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FeedbackService {

    @Autowired
    private FeedbackRepository feedbackRepository;

    public Feedback submitFeedback(Feedback feedback) {
        return feedbackRepository.save(feedback);
    }

    public List<Feedback> getAllFeedback() {
        return feedbackRepository.findAll();
    }

    public List<Feedback> getFeedbackByCustomer(Integer customerId) {
        return feedbackRepository.findByCustomer_CustomerId(customerId);
    }

    public List<Feedback> getFeedbackByCenter(Integer centerId) {
        return feedbackRepository.findByBooking_Center_CenterId(centerId);
    }
}