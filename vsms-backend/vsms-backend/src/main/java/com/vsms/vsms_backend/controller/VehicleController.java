package com.vsms.vsms_backend.controller;

import com.vsms.vsms_backend.entity.Vehicle;
import com.vsms.vsms_backend.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

    @PostMapping
    public Vehicle add(@RequestBody Vehicle vehicle) {
        return vehicleService.addVehicle(vehicle);
    }

    @GetMapping("/customer/{customerId}")
    public List<Vehicle> getByCustomer(@PathVariable Integer customerId) {
        return vehicleService.getVehiclesByCustomer(customerId);
    }

    @PutMapping("/{id}")
    public Vehicle update(@PathVariable Integer id, @RequestBody Vehicle vehicle) {
        return vehicleService.updateVehicle(id, vehicle);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        vehicleService.deleteVehicle(id);
    }
}