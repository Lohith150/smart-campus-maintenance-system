package com.campus.maintenance.service;

import com.campus.maintenance.model.*;
import com.campus.maintenance.repository.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MaintenanceUpdateService {

    private final MaintenanceUpdateRepository updateRepository;
    private final MaintenanceRequestRepository requestRepository;
    private final UserRepository userRepository;

    public MaintenanceUpdateService(
            MaintenanceUpdateRepository updateRepository,
            MaintenanceRequestRepository requestRepository,
            UserRepository userRepository) {
        this.updateRepository = updateRepository;
        this.requestRepository = requestRepository;
        this.userRepository = userRepository;
    }

    public MaintenanceUpdate addUpdate(MaintenanceUpdate update) {
        Long requestId = update.getMaintenanceRequest().getRequestId();

        MaintenanceRequest request = requestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        update.setMaintenanceRequest(request);

        if (update.getTechnician() != null) {
            Long technicianId = update.getTechnician().getUserId();
            User technician = userRepository.findById(technicianId)
                    .orElseThrow(() -> new RuntimeException("Technician not found"));
            update.setTechnician(technician);
        }

        if (update.getStatus() != null) {
            request.setStatus(update.getStatus().toUpperCase());
            requestRepository.save(request);
        }

        return updateRepository.save(update);
    }

    public List<MaintenanceUpdate> getAllUpdates() {
        return updateRepository.findAll();
    }

    public MaintenanceUpdate getUpdateById(Long id) {
        return updateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Update not found"));
    }

    public MaintenanceUpdate updateUpdate(Long id, MaintenanceUpdate updated) {
        MaintenanceUpdate update = getUpdateById(id);
        update.setDescription(updated.getDescription());
        update.setStatus(updated.getStatus());
        return updateRepository.save(update);
    }

    public void deleteUpdate(Long id) {
        updateRepository.delete(getUpdateById(id));
    }

    public List<MaintenanceUpdate> getByRequest(Long requestId) {
        return updateRepository.findByMaintenanceRequestRequestId(requestId);
    }
}
