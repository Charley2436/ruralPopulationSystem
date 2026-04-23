// PovertyType.java
package com.rural.population.entity;

import java.util.Date;

public class PovertyType {
    private Integer id;
    private String typeName;
    private String description;
    private Date createdTime;

    public PovertyType() {}

    public PovertyType(String typeName, String description) {
        this.typeName = typeName;
        this.description = description;
    }

    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getTypeName() { return typeName; }
    public void setTypeName(String typeName) { this.typeName = typeName; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Date getCreatedTime() { return createdTime; }
    public void setCreatedTime(Date createdTime) { this.createdTime = createdTime; }

    @Override
    public String toString() {
        return "PovertyType [id=" + id + ", typeName=" + typeName +
                ", description=" + description + ", createdTime=" + createdTime + "]";
    }
}