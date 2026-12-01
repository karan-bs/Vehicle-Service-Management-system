package com.vsms.vsms_backend.controller;

import com.vsms.vsms_backend.entity.Mechanic;
import com.vsms.vsms_backend.service.MechanicService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/mechanics")
public class MechanicController {

    @Autowired
    private MechanicService mechanicService;

    @PostMapping
    public Mechanic add(@RequestBody Mechanic mechanic) {
        return mechanicService.addMechanic(mechanic);
    }

    @GetMapping
    public List<Mechanic> all() {
        return mechanicService.getAllMechanics();
    }

    @GetMapping("/available")
    public List<Mechanic> available() {
        return mechanicService.getAvailableMechanics();
    }

    // MANAGER: only the mechanics of their own service center
    @GetMapping("/center/{centerId}")
    public List<Mechanic> byCenter(@PathVariable Integer centerId) {
        return mechanicService.getMechanicsByCenter(centerId);
    }

    @GetMapping("/center/{centerId}/available")
    public List<Mechanic> availableByCenter(@PathVariable Integer centerId) {
        return mechanicService.getAvailableMechanicsByCenter(centerId);
    }

    @GetMapping("/{id}")
    public Mechanic getById(@PathVariable Integer id) {
        return mechanicService.getMechanicById(id);
    }

    @PutMapping("/{id}")
    public Mechanic update(@PathVariable Integer id, @RequestBody Mechanic mechanic) {
        return mechanicService.updateMechanic(id, mechanic);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        mechanicService.deleteMechanic(id);
    }
}