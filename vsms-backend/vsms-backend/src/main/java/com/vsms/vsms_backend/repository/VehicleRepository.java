package com.vsms.vsms_backend.repository;

import com.vsms.vsms_backend.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle, Integer> {
    List<Vehicle> findByCustomer_CustomerId(Integer customerId);
}