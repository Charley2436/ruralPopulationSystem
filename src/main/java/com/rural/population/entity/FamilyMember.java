// FamilyMember.java
package com.rural.population.entity;

import java.util.Date;

public class FamilyMember {
    private Integer id;
    private Integer householdId;
    private String name;
    private String idCard;
    private String gender;
    private String address;
    private String phone;
    private String workUnit;
    private String relationToHouseholder;
    private Date createdTime;

    // 关联信息（非数据库字段）
    private String householderName;

    public FamilyMember() {}

    public FamilyMember(Integer householdId, String name, String idCard,
                        String gender, String relationToHouseholder) {
        this.householdId = householdId;
        this.name = name;
        this.idCard = idCard;
        this.gender = gender;
        this.relationToHouseholder = relationToHouseholder;
    }

    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getHouseholdId() { return householdId; }
    public void setHouseholdId(Integer householdId) { this.householdId = householdId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getIdCard() { return idCard; }
    public void setIdCard(String idCard) { this.idCard = idCard; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getWorkUnit() { return workUnit; }
    public void setWorkUnit(String workUnit) { this.workUnit = workUnit; }

    public String getRelationToHouseholder() { return relationToHouseholder; }
    public void setRelationToHouseholder(String relationToHouseholder) {
        this.relationToHouseholder = relationToHouseholder;
    }

    public Date getCreatedTime() { return createdTime; }
    public void setCreatedTime(Date createdTime) { this.createdTime = createdTime; }

    public String getHouseholderName() { return householderName; }
    public void setHouseholderName(String householderName) { this.householderName = householderName; }

    @Override
    public String toString() {
        return "FamilyMember [id=" + id + ", name=" + name + ", idCard=" + idCard +
                ", gender=" + gender + ", relation=" + relationToHouseholder +
                ", phone=" + phone + ", workUnit=" + workUnit + "]";
    }
}