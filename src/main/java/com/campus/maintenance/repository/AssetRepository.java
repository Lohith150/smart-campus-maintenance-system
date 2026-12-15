package com.campus.maintenance.repository;

import com.campus.maintenance.model.Asset;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AssetRepository extends JpaRepository<Asset, Long> {
    List<Asset> findByDepartmentDepartmentId(Long departmentId);
    List<Asset> findByAssetType(String assetType);
    List<Asset> findByStatus(String status);
}
