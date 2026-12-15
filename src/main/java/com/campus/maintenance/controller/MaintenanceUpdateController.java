package com.campus.maintenance.controller;

import com.campus.maintenance.model.MaintenanceUpdate;
import com.campus.maintenance.service.MaintenanceUpdateService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/maintenance-updates")
@CrossOrigin
public class MaintenanceUpdateController {

    private final MaintenanceUpdateService service;

    public MaintenanceUpdateController(MaintenanceUpdateService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MaintenanceUpdate add(@RequestBody MaintenanceUpdate update) {
        return service.addUpdate(update);
    }

    @GetMapping
    public List<MaintenanceUpdate> getAll() {
        return service.getAllUpdates();
    }

    @GetMapping("/{id}")
    public MaintenanceUpdate getById(@PathVariable Long id) {
        return service.getUpdateById(id);
    }

    @PutMapping("/{id}")
    public MaintenanceUpdate update(@PathVariable Long id,
                                    @RequestBody MaintenanceUpdate update) {
        return service.updateUpdate(id, update);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.deleteUpdate(id);
    }

    @GetMapping("/request/{requestId}")
    public List<MaintenanceUpdate> byRequest(@PathVariable Long requestId) {
        return service.getByRequest(requestId);
    }
}
