package com.vsms.vsms_backend.repository;

import com.vsms.vsms_backend.entity.ServicePackage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServicePackageRepository extends JpaRepository<ServicePackage, Integer> {
}