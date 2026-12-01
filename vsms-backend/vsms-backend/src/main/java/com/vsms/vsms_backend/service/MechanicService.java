package com.vsms.vsms_backend.service;

import com.vsms.vsms_backend.entity.Mechanic;
import com.vsms.vsms_backend.repository.MechanicRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MechanicService {

    @Autowired
    private MechanicRepository mechanicRepository;

    public Mechanic addMechanic(Mechanic mechanic) {
        if (mechanic.getStatus() == null) {
            mechanic.setStatus("AVAILABLE");
        }
        return mechanicRepository.save(mechanic);
    }

    public List<Mechanic> getAllMechanics() {
        return mechanicRepository.findAll();
    }

    public List<Mechanic> getAvailableMechanics() {
        return mechanicRepository.findByStatus("AVAILABLE");
    }

    public List<Mechanic> getMechanicsByCenter(Integer centerId) {
        return mechanicRepository.findByCenter_CenterId(centerId);
    }

    public List<Mechanic> getAvailableMechanicsByCenter(Integer centerId) {
        return mechanicRepository.findByCenter_CenterIdAndStatus(centerId, "AVAILABLE");
    }

    public Mechanic getMechanicById(Integer id) {
        return mechanicRepository.findById(id).orElse(null);
    }

    public Mechanic updateMechanic(Integer id, Mechanic updated) {
        Mechanic existing = mechanicRepository.findById(id).orElse(null);
        if (existing == null) return null;
        existing.setName(updated.getName());
        existing.setPhone(updated.getPhone());
        existing.setSpecialization(updated.getSpecialization());
        existing.setStatus(updated.getStatus());
        return mechanicRepository.save(existing);
    }

    public void deleteMechanic(Integer id) {
        mechanicRepository.deleteById(id);
    }
}