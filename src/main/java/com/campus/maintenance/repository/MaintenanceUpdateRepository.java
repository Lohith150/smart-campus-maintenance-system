package com.campus.maintenance.repository;

import com.campus.maintenance.model.MaintenanceUpdate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MaintenanceUpdateRepository extends JpaRepository<MaintenanceUpdate, Long> {
    List<MaintenanceUpdate> findByMaintenanceRequestRequestId(Long requestId);
}
