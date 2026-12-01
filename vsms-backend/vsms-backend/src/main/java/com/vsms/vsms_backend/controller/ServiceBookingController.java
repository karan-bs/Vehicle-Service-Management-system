package com.vsms.vsms_backend.controller;

import com.vsms.vsms_backend.entity.Mechanic;
import com.vsms.vsms_backend.entity.ServiceBooking;
import com.vsms.vsms_backend.service.ServiceBookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/bookings")
public class ServiceBookingController {

    @Autowired
    private ServiceBookingService bookingService;

    @PostMapping
    public ServiceBooking create(@RequestBody ServiceBooking booking) {
        return bookingService.createBooking(booking);
    }

    @GetMapping("/customer/{customerId}")
    public List<ServiceBooking> byCustomer(@PathVariable Integer customerId) {
        return bookingService.getBookingsByCustomer(customerId);
    }

    @GetMapping
    public List<ServiceBooking> all() {
        return bookingService.getAllBookings();
    }

    // MANAGER: only bookings made at their own service center
    @GetMapping("/center/{centerId}")
    public List<ServiceBooking> byCenter(@PathVariable Integer centerId) {
        return bookingService.getBookingsByCenter(centerId);
    }

    @GetMapping("/status/{status}")
    public List<ServiceBooking> byStatus(@PathVariable String status) {
        return bookingService.getBookingsByStatus(status);
    }

    @PatchMapping("/{id}/status")
    public ServiceBooking updateStatus(@PathVariable Integer id, @RequestBody Map<String, String> body) {
        return bookingService.updateStatus(id, body.get("status"));
    }

    @PatchMapping("/{id}/assign-mechanic")
    public ServiceBooking assignMechanic(@PathVariable Integer id, @RequestBody Map<String, Integer> body) {
        Mechanic mechanic = new Mechanic();
        mechanic.setMechanicId(body.get("mechanicId"));
        return bookingService.assignMechanic(id, mechanic);
    }

    @PatchMapping("/{id}/vehicle-received")
    public ServiceBooking markReceived(@PathVariable Integer id) {
        return bookingService.markVehicleReceived(id);
    }
}