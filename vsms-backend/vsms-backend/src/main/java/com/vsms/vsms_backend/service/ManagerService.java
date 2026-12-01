package com.vsms.vsms_backend.service;

import com.vsms.vsms_backend.entity.Manager;
import com.vsms.vsms_backend.repository.ManagerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ManagerService {

    @Autowired
    private ManagerRepository managerRepository;

    public Manager addManager(Manager manager) {
        return managerRepository.save(manager);
    }

    public Manager login(String email, String password) {
        return managerRepository.findByEmailAndPassword(email, password);
    }

    public List<Manager> getAllManagers() {
        return managerRepository.findAll();
    }

    public Manager updateManager(Integer id, Manager updated) {
        Manager existing = managerRepository.findById(id).orElse(null);
        if (existing == null) return null;
        existing.setName(updated.getName());
        existing.setPhone(updated.getPhone());
        existing.setStatus(updated.getStatus());
        existing.setCenter(updated.getCenter());
        return managerRepository.save(existing);
    }

    public void deleteManager(Integer id) {
        managerRepository.deleteById(id);
    }
}