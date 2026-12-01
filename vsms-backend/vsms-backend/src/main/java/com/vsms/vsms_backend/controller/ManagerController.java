package com.vsms.vsms_backend.controller;

import com.vsms.vsms_backend.entity.Manager;
import com.vsms.vsms_backend.service.ManagerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/managers")
public class ManagerController {

    @Autowired
    private ManagerService managerService;

    @PostMapping("/login")
    public Manager login(@RequestBody Manager manager) {
        return managerService.login(manager.getEmail(), manager.getPassword());
    }

    @GetMapping
    public List<Manager> getAll() {
        return managerService.getAllManagers();
    }

    @PutMapping("/{id}")
    public Manager update(@PathVariable Integer id, @RequestBody Manager manager) {
        return managerService.updateManager(id, manager);
    }
}