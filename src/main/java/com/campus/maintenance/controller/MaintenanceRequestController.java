package com.campus.maintenance.controller;

import com.campus.maintenance.model.MaintenanceRequest;
import com.campus.maintenance.service.MaintenanceRequestService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/requests")
@CrossOrigin
public class MaintenanceRequestController {

    private final MaintenanceRequestService service;

    public MaintenanceRequestController(MaintenanceRequestService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MaintenanceRequest add(@RequestBody MaintenanceRequest request) {
        return service.addRequest(request);
    }

    @GetMapping
    public List<MaintenanceRequest> getAll() {
        return service.getAllRequests();
    }

    @GetMapping("/{id}")
    public MaintenanceRequest getById(@PathVariable Long id) {
        return service.getRequestById(id);
    }

    @PutMapping("/{id}")
    public MaintenanceRequest update(@PathVariable Long id,
                                     @RequestBody MaintenanceRequest request) {
        return service.updateRequest(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.deleteRequest(id);
    }

    @GetMapping("/user/{userId}")
    public List<MaintenanceRequest> byUser(@PathVariable Long userId) {
        return service.getByUser(userId);
    }

    @GetMapping("/status/{status}")
    public List<MaintenanceRequest> byStatus(@PathVariable String status) {
        return service.getByStatus(status);
    }

    @GetMapping("/priority/{priority}")
    public List<MaintenanceRequest> byPriority(@PathVariable String priority) {
        return service.getByPriority(priority);
    }

    @GetMapping("/technician/{technicianId}")
    public List<MaintenanceRequest> byTechnician(@PathVariable Long technicianId) {
        return service.getByTechnician(technicianId);
    }

    @PutMapping("/{requestId}/assign/{technicianId}")
    public MaintenanceRequest assign(@PathVariable Long requestId,
                                      @PathVariable Long technicianId) {
        return service.assignTechnician(requestId, technicianId);
    }

    @PutMapping("/{requestId}/status/{status}")
    public MaintenanceRequest updateStatus(@PathVariable Long requestId,
                                           @PathVariable String status) {
        return service.updateStatus(requestId, status);
    }
}
