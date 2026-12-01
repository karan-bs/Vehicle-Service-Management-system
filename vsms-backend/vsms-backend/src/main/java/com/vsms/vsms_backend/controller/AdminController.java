package com.vsms.vsms_backend.controller;

import com.vsms.vsms_backend.entity.Admin;
import com.vsms.vsms_backend.entity.Customer;
import com.vsms.vsms_backend.entity.Manager;
import com.vsms.vsms_backend.service.AdminService;
import com.vsms.vsms_backend.service.CustomerService;
import com.vsms.vsms_backend.service.ManagerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;
    @Autowired
    private CustomerService customerService;
    @Autowired
    private ManagerService managerService;

    @PostMapping("/login")
    public Admin login(@RequestBody Admin admin) {
        return adminService.login(admin.getEmail(), admin.getPassword());
    }

    // Manage Customers
    @GetMapping("/customers")
    public List<Customer> allCustomers() {
        return customerService.getAllCustomers();
    }

    @DeleteMapping("/customers/{id}")
    public void deleteCustomer(@PathVariable Integer id) {
        customerService.deleteCustomer(id);
    }

    // Manage Managers
    @PostMapping("/managers")
    public Manager addManager(@RequestBody Manager manager) {
        return managerService.addManager(manager);
    }

    @GetMapping("/managers")
    public List<Manager> allManagers() {
        return managerService.getAllManagers();
    }

    @DeleteMapping("/managers/{id}")
    public void deleteManager(@PathVariable Integer id) {
        managerService.deleteManager(id);
    }
}