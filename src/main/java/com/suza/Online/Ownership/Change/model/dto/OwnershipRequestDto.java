package com.suza.Online.Ownership.Change.model.dto;

public record OwnershipRequestDto(
        String transferType,
        String userName,
        String userPhone,
        String userAddress,
        String userEmail,
        String currentOwner,
        String newOwner,
        String vehicleType,
        String vehicleMake,
        String vehicleModel,
        String vehicleColor,
        String vehiclePlateNumber,
        String description,
        String paymentMethod,
        String paymentAmount,
        String paymentReference
) {}
