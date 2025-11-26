package com.carbon.monitoring.backend.entity;

import java.time.LocalDateTime;

public class Emission {
    Integer emissionId;
    String companyId;
    String companyName;
    Integer equipmentId;
    String equipmentName;
    double emissionData;
    String dataSource;
    LocalDateTime createdAt;

    public Integer getEmissionId() {
        return emissionId;
    }

    public void setEmissionId(Integer emissionId) {
        this.emissionId = emissionId;
    }

    public String getCompanyId() {
        return companyId;
    }

    public void setCompanyId(String companyId) {
        this.companyId = companyId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public Integer getEquipmentId() {
        return equipmentId;
    }

    public void setEquipmentId(Integer equipmentId) {
        this.equipmentId = equipmentId;
    }

    public String getEquipmentName() {
        return equipmentName;
    }

    public void setEquipmentName(String equipmentName) {
        this.equipmentName = equipmentName;
    }

    public double getEmissionData() {
        return emissionData;
    }

    public void setEmissionData(double emissionData) {
        this.emissionData = emissionData;
    }

    public String getDataSource() {
        return dataSource;
    }

    public void setDataSource(String dataSource) {
        this.dataSource = dataSource;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
