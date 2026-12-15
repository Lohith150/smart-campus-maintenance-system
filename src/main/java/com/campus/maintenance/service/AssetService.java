package com.campus.maintenance.service;

import com.campus.maintenance.model.Asset;
import com.campus.maintenance.model.Department;
import com.campus.maintenance.repository.AssetRepository;
import com.campus.maintenance.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AssetService {

    private final AssetRepository assetRepository;
    private final DepartmentRepository departmentRepository;

    public AssetService(AssetRepository assetRepository,
                        DepartmentRepository departmentRepository) {
        this.assetRepository = assetRepository;
        this.departmentRepository = departmentRepository;
    }

    public Asset addAsset(Asset asset) {
        Long departmentId = asset.getDepartment().getDepartmentId();
        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found: " + departmentId));

        asset.setDepartment(department);
        asset.setStatus("ACTIVE");
        return assetRepository.save(asset);
    }

    public List<Asset> getAllAssets() {
        return assetRepository.findAll();
    }

    public Asset getAssetById(Long id) {
        return assetRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Asset not found: " + id));
    }

    public Asset updateAsset(Long id, Asset updatedAsset) {
        Asset asset = getAssetById(id);
        asset.setAssetName(updatedAsset.getAssetName());
        asset.setAssetType(updatedAsset.getAssetType());
        asset.setLocation(updatedAsset.getLocation());

        Long departmentId = updatedAsset.getDepartment().getDepartmentId();
        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found: " + departmentId));

        asset.setDepartment(department);
        return assetRepository.save(asset);
    }

    public void deleteAsset(Long id) {
        assetRepository.delete(getAssetById(id));
    }

    public List<Asset> getAssetsByDepartment(Long departmentId) {
        return assetRepository.findByDepartmentDepartmentId(departmentId);
    }

    public List<Asset> getAssetsByType(String assetType) {
        return assetRepository.findByAssetType(assetType);
    }

    public List<Asset> getAssetsByStatus(String status) {
        return assetRepository.findByStatus(status);
    }
}
