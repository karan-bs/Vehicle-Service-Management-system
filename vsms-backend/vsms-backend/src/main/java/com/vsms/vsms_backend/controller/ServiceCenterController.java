package com.vsms.vsms_backend.controller;

import com.vsms.vsms_backend.entity.ServiceCenter;
import com.vsms.vsms_backend.service.ServiceCenterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/centers")
public class ServiceCenterController {

    @Autowired
    private ServiceCenterService centerService;

    // ADMIN: add a service center
    @PostMapping
    public ServiceCenter add(@RequestBody ServiceCenter center) {
        return centerService.addCenter(center);
    }

    // ADMIN: view all centers
    @GetMapping
    public List<ServiceCenter> all() {
        return centerService.getAllCenters();
    }

    // CUSTOMER: centers in their own city
    @GetMapping("/city/{city}")
    public List<ServiceCenter> byCity(@PathVariable String city) {
        return centerService.getCentersByCity(city);
    }

    @PutMapping("/{id}")
    public ServiceCenter update(@PathVariable Integer id, @RequestBody ServiceCenter center) {
        return centerService.updateCenter(id, center);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        centerService.deleteCenter(id);
    }
}