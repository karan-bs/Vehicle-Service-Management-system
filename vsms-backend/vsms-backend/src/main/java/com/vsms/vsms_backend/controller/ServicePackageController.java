package com.vsms.vsms_backend.controller;

import com.vsms.vsms_backend.entity.ServicePackage;
import com.vsms.vsms_backend.service.ServicePackageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/packages")
public class ServicePackageController {

    @Autowired
    private ServicePackageService packageService;

    @PostMapping
    public ServicePackage add(@RequestBody ServicePackage pkg) {
        return packageService.addPackage(pkg);
    }

    @GetMapping
    public List<ServicePackage> all() {
        return packageService.getAllPackages();
    }

    @PutMapping("/{id}")
    public ServicePackage update(@PathVariable Integer id, @RequestBody ServicePackage pkg) {
        return packageService.updatePackage(id, pkg);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        packageService.deletePackage(id);
    }
}