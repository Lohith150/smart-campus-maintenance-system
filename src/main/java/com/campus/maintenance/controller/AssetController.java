package com.campus.maintenance.controller;

import com.campus.maintenance.model.Asset;
import com.campus.maintenance.service.AssetService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assets")
@CrossOrigin
public class AssetController {

    private final AssetService assetService;

    public AssetController(AssetService assetService) {
        this.assetService = assetService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Asset addAsset(@Valid @RequestBody Asset asset) {
        return assetService.addAsset(asset);
    }

    @GetMapping
    public List<Asset> getAllAssets() {
        return assetService.getAllAssets();
    }

    @GetMapping("/{id}")
    public Asset getAssetById(@PathVariable Long id) {
        return assetService.getAssetById(id);
    }

    @PutMapping("/{id}")
    public Asset updateAsset(@PathVariable Long id, @Valid @RequestBody Asset asset) {
        return assetService.updateAsset(id, asset);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteAsset(@PathVariable Long id) {
        assetService.deleteAsset(id);
    }

    @GetMapping("/department/{departmentId}")
    public List<Asset> getByDepartment(@PathVariable Long departmentId) {
        return assetService.getAssetsByDepartment(departmentId);
    }

    @GetMapping("/type/{assetType}")
    public List<Asset> getByType(@PathVariable String assetType) {
        return assetService.getAssetsByType(assetType);
    }

    @GetMapping("/status/{status}")
    public List<Asset> getByStatus(@PathVariable String status) {
        return assetService.getAssetsByStatus(status);
    }
}
