package com.vsms.vsms_backend.service;

import com.vsms.vsms_backend.entity.ServiceCenter;
import com.vsms.vsms_backend.repository.ServiceCenterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ServiceCenterService {

    @Autowired
    private ServiceCenterRepository centerRepository;

    public ServiceCenter addCenter(ServiceCenter center) {
        if (center.getActive() == null) {
            center.setActive(true);
        }
        return centerRepository.save(center);
    }

    public List<ServiceCenter> getAllCenters() {
        return centerRepository.findAll();
    }

    public List<ServiceCenter> getCentersByCity(String city) {
        return centerRepository.findByCityIgnoreCase(city);
    }

    public ServiceCenter updateCenter(Integer id, ServiceCenter updated) {
        ServiceCenter existing = centerRepository.findById(id).orElse(null);
        if (existing == null) return null;
        existing.setCenterName(updated.getCenterName());
        existing.setCity(updated.getCity());
        existing.setAddress(updated.getAddress());
        existing.setPhone(updated.getPhone());
        existing.setActive(updated.getActive());
        return centerRepository.save(existing);
    }

    public void deleteCenter(Integer id) {
        centerRepository.deleteById(id);
    }
}