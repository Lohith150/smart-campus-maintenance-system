package com.campus.maintenance.service;

import com.campus.maintenance.model.*;
import com.campus.maintenance.repository.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MaintenanceRequestService {

    private final MaintenanceRequestRepository requestRepository;
    private final UserRepository userRepository;
    private final AssetRepository assetRepository;

    public MaintenanceRequestService(
            MaintenanceRequestRepository requestRepository,
            UserRepository userRepository,
            AssetRepository assetRepository) {
        this.requestRepository = requestRepository;
        this.userRepository = userRepository;
        this.assetRepository = assetRepository;
    }

    public MaintenanceRequest addRequest(MaintenanceRequest request) {
        Long userId = request.getUser().getUserId();
        Long assetId = request.getAsset().getAssetId();

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Asset asset = assetRepository.findById(assetId)
                .orElseThrow(() -> new RuntimeException("Asset not found"));

        if (!"ACTIVE".equals(asset.getStatus())) {
            throw new RuntimeException("Asset is not active");
        }

        request.setUser(user);
        request.setAsset(asset);
        request.setStatus("OPEN");
        return requestRepository.save(request);
    }

    public List<MaintenanceRequest> getAllRequests() {
        return requestRepository.findAll();
    }

    public MaintenanceRequest getRequestById(Long id) {
        return requestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Request not found"));
    }

    public MaintenanceRequest updateRequest(Long id, MaintenanceRequest updated) {
        MaintenanceRequest request = getRequestById(id);
        request.setTitle(updated.getTitle());
        request.setDescription(updated.getDescription());
        request.setPriority(updated.getPriority());
        return requestRepository.save(request);
    }

    public void deleteRequest(Long id) {
        requestRepository.delete(getRequestById(id));
    }

    public List<MaintenanceRequest> getByUser(Long userId) {
        return requestRepository.findByUserUserId(userId);
    }

    public List<MaintenanceRequest> getByStatus(String status) {
        return requestRepository.findByStatus(status);
    }

    public List<MaintenanceRequest> getByPriority(String priority) {
        return requestRepository.findByPriority(priority);
    }

    public List<MaintenanceRequest> getByTechnician(Long technicianId) {
        return requestRepository.findByTechnicianUserId(technicianId);
    }

    public MaintenanceRequest assignTechnician(Long requestId, Long technicianId) {
        MaintenanceRequest request = getRequestById(requestId);
        User technician = userRepository.findById(technicianId)
                .orElseThrow(() -> new RuntimeException("Technician not found"));

        if (!"TECHNICIAN".equalsIgnoreCase(technician.getRole())) {
            throw new RuntimeException("Selected user is not a technician");
        }

        request.setTechnician(technician);
        request.setStatus("ASSIGNED");
        return requestRepository.save(request);
    }

    public MaintenanceRequest updateStatus(Long requestId, String status) {
        MaintenanceRequest request = getRequestById(requestId);
        request.setStatus(status.toUpperCase());
        return requestRepository.save(request);
    }
}
