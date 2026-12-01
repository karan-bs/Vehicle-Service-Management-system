package com.vsms.vsms_backend.controller;

import com.vsms.vsms_backend.entity.BreakdownRequest;
import com.vsms.vsms_backend.entity.Manager;
import com.vsms.vsms_backend.entity.Mechanic;
import com.vsms.vsms_backend.service.BreakdownRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/breakdown")
public class BreakdownRequestController {

    @Autowired
    private BreakdownRequestService breakdownService;

    @PostMapping
    public BreakdownRequest create(@RequestBody BreakdownRequest request) {
        return breakdownService.createRequest(request);
    }

    @GetMapping("/customer/{customerId}")
    public List<BreakdownRequest> byCustomer(@PathVariable Integer customerId) {
        return breakdownService.getByCustomer(customerId);
    }

    @GetMapping
    public List<BreakdownRequest> all() {
        return breakdownService.getAll();
    }

    // MANAGER: only breakdown requests sent to their own service center
    @GetMapping("/center/{centerId}")
    public List<BreakdownRequest> byCenter(@PathVariable Integer centerId) {
        return breakdownService.getByCenter(centerId);
    }

    @GetMapping("/status/{status}")
    public List<BreakdownRequest> byStatus(@PathVariable String status) {
        return breakdownService.getByStatus(status);
    }

    @PatchMapping("/{id}/status")
    public BreakdownRequest updateStatus(@PathVariable Integer id, @RequestBody Map<String, Object> body) {
        String status = (String) body.get("status");
        Manager manager = null;
        if (body.get("managerId") != null) {
            manager = new Manager();
            manager.setManagerId(Integer.parseInt(body.get("managerId").toString()));
        }
        return breakdownService.updateStatus(id, status, manager);
    }

    @PatchMapping("/{id}/assign-mechanic")
    public BreakdownRequest assignMechanic(@PathVariable Integer id, @RequestBody Map<String, Integer> body) {
        Mechanic mechanic = new Mechanic();
        mechanic.setMechanicId(body.get("mechanicId"));
        return breakdownService.assignMechanic(id, mechanic);
    }

    @PatchMapping("/{id}/vehicle-received")
    public BreakdownRequest markReceived(@PathVariable Integer id) {
        return breakdownService.markVehicleReceived(id);
    }
}