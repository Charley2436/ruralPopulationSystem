// Household.java
package com.rural.population.entity;

import java.util.Date;

public class Household {
    private Integer id;
    private String householderName;
    private String idCard;
    private String gender;
    private String address;
    private Double houseArea;
    private String phone;
    private Integer familySize;
    private Integer povertyTypeId;
    private Integer regionId;
    private Integer operatorId;
    private Date createdTime;

    // 关联信息（非数据库字段）
    private String povertyTypeName;
    private String regionName;
    private String operatorName;

    public Household() {}

    public Household(String householderName, String idCard, String gender,
                     String address, Double houseArea, String phone,
                     Integer familySize, Integer povertyTypeId,
                     Integer regionId, Integer operatorId) {
        this.householderName = householderName;
        this.idCard = idCard;
        this.gender = gender;
        this.address = address;
        this.houseArea = houseArea;
        this.phone = phone;
        this.familySize = familySize;
        this.povertyTypeId = povertyTypeId;
        this.regionId = regionId;
        this.operatorId = operatorId;
    }

    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getHouseholderName() { return householderName; }
    public void setHouseholderName(String householderName) { this.householderName = householderName; }

    public String getIdCard() { return idCard; }
    public void setIdCard(String idCard) { this.idCard = idCard; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public Double getHouseArea() { return houseArea; }
    public void setHouseArea(Double houseArea) { this.houseArea = houseArea; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public Integer getFamilySize() { return familySize; }
    public void setFamilySize(Integer familySize) { this.familySize = familySize; }

    public Integer getPovertyTypeId() { return povertyTypeId; }
    public void setPovertyTypeId(Integer povertyTypeId) { this.povertyTypeId = povertyTypeId; }

    public Integer getRegionId() { return regionId; }
    public void setRegionId(Integer regionId) { this.regionId = regionId; }

    public Integer getOperatorId() { return operatorId; }
    public void setOperatorId(Integer operatorId) { this.operatorId = operatorId; }

    public Date getCreatedTime() { return createdTime; }
    public void setCreatedTime(Date createdTime) { this.createdTime = createdTime; }

    public String getPovertyTypeName() { return povertyTypeName; }
    public void setPovertyTypeName(String povertyTypeName) { this.povertyTypeName = povertyTypeName; }

    public String getRegionName() { return regionName; }
    public void setRegionName(String regionName) { this.regionName = regionName; }

    public String getOperatorName() { return operatorName; }
    public void setOperatorName(String operatorName) { this.operatorName = operatorName; }

    @Override
    public String toString() {
        return "Household [id=" + id + ", householderName=" + householderName +
                ", idCard=" + idCard + ", gender=" + gender + ", familySize=" + familySize +
                ", phone=" + phone + ", address=" + address + "]";
    }
}