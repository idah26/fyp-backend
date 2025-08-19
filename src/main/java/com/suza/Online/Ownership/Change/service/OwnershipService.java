package com.suza.Online.Ownership.Change.service;

import com.suza.Online.Ownership.Change.model.OwnershipChangeRequest;
import com.suza.Online.Ownership.Change.model.dto.OwnershipRequestDto;
import com.suza.Online.Ownership.Change.repository.OwnershipChangeRequestRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OwnershipService {

    @Autowired
    private OwnershipChangeRequestRepo ownershipChangeRequestRepo;
    public OwnershipChangeRequest submitRequest(OwnershipRequestDto dto, MultipartFile document, String submittedBy) {
        OwnershipChangeRequest request = new OwnershipChangeRequest();

        request.setTransferType(dto.transferType());
        request.setUserName(dto.userName());
        request.setUserPhone(dto.userPhone());
        request.setUserAddress(dto.userAddress());
        request.setUserEmail(dto.userEmail());
        request.setCurrentOwner(dto.currentOwner());
        request.setNewOwner(dto.newOwner());
        request.setVehicleType(dto.vehicleType());
        request.setVehicleMake(dto.vehicleMake());
        request.setVehicleModel(dto.vehicleModel());
        request.setVehicleColor(dto.vehicleColor());
        request.setVehiclePlateNumber(dto.vehiclePlateNumber());
        request.setDescription(dto.description());
        request.setPaymentMethod(dto.paymentMethod());
        request.setPaymentAmount(dto.paymentAmount());
        request.setPaymentReference(dto.paymentReference());



        if (document != null && !document.isEmpty()) {
            try {

                request.setDocumentPath(document.getOriginalFilename());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }


        request.setStatus("PENDING");
        request.setPaymentDone(false);
        request.setSubmittedBy(submittedBy);

        return ownershipChangeRequestRepo.save(request);
    }

    public List<OwnershipChangeRequest> findBySubmittedBy(String submittedBy) {
        return ownershipChangeRequestRepo.findBySubmittedBy(submittedBy);
    }

    public List<OwnershipChangeRequest> findAll() {
        return ownershipChangeRequestRepo.findAll();
    }

    public List<OwnershipChangeRequest> findByStatus(String status) {
        return ownershipChangeRequestRepo.findByStatus(status);
    }

    public OwnershipChangeRequest save(OwnershipChangeRequest request) {
        return ownershipChangeRequestRepo.save(request);
    }

    public OwnershipChangeRequest findById(Long id) {
        return ownershipChangeRequestRepo.findById(id).orElse(null);
    }

    public OwnershipChangeRequest approveApplication(Long id) {
        OwnershipChangeRequest request = findById(id);
        if (request != null) {
            request.setStatus("APPROVED");
            return ownershipChangeRequestRepo.save(request);
        }
        throw new RuntimeException("Application not found with id: " + id);
    }

    public OwnershipChangeRequest rejectApplication(Long id) {
        OwnershipChangeRequest request = findById(id);
        if (request != null) {
            request.setStatus("REJECTED");
            return ownershipChangeRequestRepo.save(request);
        }
        throw new RuntimeException("Application not found with id: " + id);
    }

    public OwnershipChangeRequest updateStatus(Long id, String status) {
        OwnershipChangeRequest request = findById(id);
        if (request != null) {
            request.setStatus(status.toUpperCase());
            return ownershipChangeRequestRepo.save(request);
        }
        throw new RuntimeException("Application not found with id: " + id);
    }
}