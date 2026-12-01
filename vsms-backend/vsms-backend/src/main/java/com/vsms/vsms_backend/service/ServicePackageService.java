package com.vsms.vsms_backend.service;

import com.vsms.vsms_backend.entity.ServicePackage;
import com.vsms.vsms_backend.repository.ServicePackageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ServicePackageService {

    @Autowired
    private ServicePackageRepository packageRepository;

    public ServicePackage addPackage(ServicePackage pkg) {
        return packageRepository.save(pkg);
    }

    public List<ServicePackage> getAllPackages() {
        return packageRepository.findAll();
    }

    public ServicePackage updatePackage(Integer id, ServicePackage updated) {
        ServicePackage existing = packageRepository.findById(id).orElse(null);
        if (existing == null) return null;
        existing.setPackageName(updated.getPackageName());
        existing.setDescription(updated.getDescription());
        existing.setPrice(updated.getPrice());
        existing.setDurationDays(updated.getDurationDays());
        existing.setActive(updated.getActive());
        return packageRepository.save(existing);
    }

    public void deletePackage(Integer id) {
        packageRepository.deleteById(id);
    }
}