package com.vsms.vsms_backend.repository;

import com.vsms.vsms_backend.entity.Manager;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ManagerRepository extends JpaRepository<Manager, Integer> {
    Manager findByEmailAndPassword(String email, String password);
}