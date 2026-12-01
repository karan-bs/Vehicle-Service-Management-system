package com.vsms.vsms_backend.repository;

import com.vsms.vsms_backend.entity.ServiceCenter;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ServiceCenterRepository extends JpaRepository<ServiceCenter, Integer> {
    List<ServiceCenter> findByCityIgnoreCase(String city);
}