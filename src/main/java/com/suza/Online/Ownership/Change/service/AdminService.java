package com.suza.Online.Ownership.Change.service;

import com.suza.Online.Ownership.Change.model.Admin;
import com.suza.Online.Ownership.Change.repo.AdminRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AdminService {

    private final AdminRepo adminRepo;

    @Autowired
    public AdminService(AdminRepo adminRepo) {
        this.adminRepo = adminRepo;
    }

    public Admin save(Admin admin) {
        return adminRepo.save(admin);
    }

    public List<Admin> findAll() {
        return adminRepo.findAll();
    }

    public Optional<Admin> findById(Long id) {
        return adminRepo.findById(id);
    }

    public Admin update(Long id, Admin updatedAdmin) {
        return adminRepo.findById(id).map(admin -> {
            admin.setFullName(updatedAdmin.getFullName());
            admin.setEmail(updatedAdmin.getEmail());
            admin.setPhone(updatedAdmin.getPhone());
            admin.setPrivileges(updatedAdmin.getPrivileges());
            return adminRepo.save(admin);
        }).orElseThrow(() -> new RuntimeException("Admin not found with id: " + id));
    }

    public void deleteById(Long id) {
        adminRepo.deleteById(id);
    }
}
