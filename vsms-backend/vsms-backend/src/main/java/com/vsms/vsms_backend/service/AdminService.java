package com.vsms.vsms_backend.service;

import com.vsms.vsms_backend.entity.Admin;
import com.vsms.vsms_backend.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminService {

    @Autowired
    private AdminRepository adminRepository;

    public Admin login(String email, String password) {
        return adminRepository.findByEmailAndPassword(email, password);
    }
}