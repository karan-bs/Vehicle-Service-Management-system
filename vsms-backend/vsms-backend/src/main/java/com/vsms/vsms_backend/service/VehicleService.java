package com.vsms.vsms_backend.service;

import com.vsms.vsms_backend.entity.Vehicle;
import com.vsms.vsms_backend.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class VehicleService {

    @Autowired
    private VehicleRepository vehicleRepository;

    public Vehicle addVehicle(Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }

    public List<Vehicle> getVehiclesByCustomer(Integer customerId) {
        return vehicleRepository.findByCustomer_CustomerId(customerId);
    }

    public Vehicle updateVehicle(Integer id, Vehicle updated) {
        Vehicle existing = vehicleRepository.findById(id).orElse(null);
        if (existing == null) return null;
        existing.setBrand(updated.getBrand());
        existing.setModel(updated.getModel());
        existing.setVehicleType(updated.getVehicleType());
        existing.setManufactureYear(updated.getManufactureYear());
        return vehicleRepository.save(existing);
    }

    public void deleteVehicle(Integer id) {
        vehicleRepository.deleteById(id);
    }
}