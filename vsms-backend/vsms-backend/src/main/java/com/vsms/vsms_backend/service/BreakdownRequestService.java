package com.vsms.vsms_backend.service;

import com.vsms.vsms_backend.entity.BreakdownRequest;
import com.vsms.vsms_backend.entity.Manager;
import com.vsms.vsms_backend.entity.Mechanic;
import com.vsms.vsms_backend.repository.BreakdownRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BreakdownRequestService {

    @Autowired
    private BreakdownRequestRepository breakdownRepository;

    public BreakdownRequest createRequest(BreakdownRequest request) {
        request.setStatus("PENDING");
        return breakdownRepository.save(request);
    }

    public List<BreakdownRequest> getByCustomer(Integer customerId) {
        return breakdownRepository.findByCustomer_CustomerId(customerId);
    }

    public List<BreakdownRequest> getAll() {
        return breakdownRepository.findAll();
    }

    public List<BreakdownRequest> getByStatus(String status) {
        return breakdownRepository.findByStatus(status);
    }

    public List<BreakdownRequest> getByCenter(Integer centerId) {
        return breakdownRepository.findByCenter_CenterId(centerId);
    }

    public BreakdownRequest updateStatus(Integer id, String status, Manager manager) {
        BreakdownRequest req = breakdownRepository.findById(id).orElse(null);
        if (req == null) return null;
        req.setStatus(status);
        if (manager != null) req.setManager(manager);
        return breakdownRepository.save(req);
    }

    public BreakdownRequest assignMechanic(Integer id, Mechanic mechanic) {
        BreakdownRequest req = breakdownRepository.findById(id).orElse(null);
        if (req == null) return null;
        req.setMechanic(mechanic);
        req.setStatus("ASSIGNED");
        return breakdownRepository.save(req);
    }

    public BreakdownRequest markVehicleReceived(Integer id) {
        BreakdownRequest req = breakdownRepository.findById(id).orElse(null);
        if (req == null) return null;
        req.setStatus("VEHICLE_RECEIVED");
        return breakdownRepository.save(req);
    }
}