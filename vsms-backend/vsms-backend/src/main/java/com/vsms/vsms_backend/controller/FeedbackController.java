package com.vsms.vsms_backend.controller;

import com.vsms.vsms_backend.entity.Feedback;
import com.vsms.vsms_backend.service.FeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/feedback")
public class FeedbackController {

    @Autowired
    private FeedbackService feedbackService;

    @PostMapping
    public Feedback submit(@RequestBody Feedback feedback) {
        return feedbackService.submitFeedback(feedback);
    }

    // ADMIN and CUSTOMERS: all reviews
    @GetMapping
    public List<Feedback> all() {
        return feedbackService.getAllFeedback();
    }

    // MANAGER: reviews of their own service center
    @GetMapping("/center/{centerId}")
    public List<Feedback> byCenter(@PathVariable Integer centerId) {
        return feedbackService.getFeedbackByCenter(centerId);
    }

    @GetMapping("/customer/{customerId}")
    public List<Feedback> byCustomer(@PathVariable Integer customerId) {
        return feedbackService.getFeedbackByCustomer(customerId);
    }
}