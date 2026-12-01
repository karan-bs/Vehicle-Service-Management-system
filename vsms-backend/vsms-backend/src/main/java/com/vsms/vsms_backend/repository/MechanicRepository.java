package com.vsms.vsms_backend.repository;

import com.vsms.vsms_backend.entity.Mechanic;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MechanicRepository extends JpaRepository<Mechanic, Integer> {
    List<Mechanic> findByStatus(String status);
    List<Mechanic> findByCenter_CenterId(Integer centerId);
    List<Mechanic> findByCenter_CenterIdAndStatus(Integer centerId, String status);
}