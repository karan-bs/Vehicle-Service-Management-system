package com.vsms.vsms_backend.service;

import com.vsms.vsms_backend.entity.Manager;
import com.vsms.vsms_backend.entity.Mechanic;
import com.vsms.vsms_backend.entity.ServiceBooking;
import com.vsms.vsms_backend.repository.ServiceBookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ServiceBookingService {

    @Autowired
    private ServiceBookingRepository bookingRepository;

    public ServiceBooking createBooking(ServiceBooking booking) {
        booking.setStatus("PENDING");
        return bookingRepository.save(booking);
    }

    public List<ServiceBooking> getBookingsByCustomer(Integer customerId) {
        return bookingRepository.findByCustomer_CustomerId(customerId);
    }

    public List<ServiceBooking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public List<ServiceBooking> getBookingsByStatus(String status) {
        return bookingRepository.findByStatus(status);
    }

    public List<ServiceBooking> getBookingsByCenter(Integer centerId) {
        return bookingRepository.findByCenter_CenterId(centerId);
    }

    public ServiceBooking updateStatus(Integer bookingId, String status) {
        ServiceBooking booking = bookingRepository.findById(bookingId).orElse(null);
        if (booking == null) return null;
        booking.setStatus(status);
        return bookingRepository.save(booking);
    }

    public ServiceBooking assignMechanic(Integer bookingId, Mechanic mechanic) {
        ServiceBooking booking = bookingRepository.findById(bookingId).orElse(null);
        if (booking == null) return null;
        booking.setMechanic(mechanic);
        booking.setStatus("ASSIGNED");
        return bookingRepository.save(booking);
    }

    public ServiceBooking assignManager(Integer bookingId, Manager manager) {
        ServiceBooking booking = bookingRepository.findById(bookingId).orElse(null);
        if (booking == null) return null;
        booking.setManager(manager);
        return bookingRepository.save(booking);
    }

    public ServiceBooking markVehicleReceived(Integer bookingId) {
        ServiceBooking booking = bookingRepository.findById(bookingId).orElse(null);
        if (booking == null) return null;
        booking.setStatus("VEHICLE_RECEIVED");
        return bookingRepository.save(booking);
    }
}