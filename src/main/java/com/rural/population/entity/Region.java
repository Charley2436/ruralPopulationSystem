// Region.java
package com.rural.population.entity;

import java.util.Date;
import java.util.ArrayList;
import java.util.List;

public class Region {
    private Integer id;
    private String regionCode;
    private String regionName;
    private Integer regionType; // 1:省, 2:市, 3:县, 4:乡, 5:村
    private Integer parentId;
    private Date createdTime;

    // 用于树状结构
    private List<Region> children = new ArrayList<>();

    public Region() {}

    public Region(String regionCode, String regionName, Integer regionType, Integer parentId) {
        this.regionCode = regionCode;
        this.regionName = regionName;
        this.regionType = regionType;
        this.parentId = parentId;
    }

    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getRegionCode() { return regionCode; }
    public void setRegionCode(String regionCode) { this.regionCode = regionCode; }

    public String getRegionName() { return regionName; }
    public void setRegionName(String regionName) { this.regionName = regionName; }

    public Integer getRegionType() { return regionType; }
    public void setRegionType(Integer regionType) { this.regionType = regionType; }

    public Integer getParentId() { return parentId; }
    public void setParentId(Integer parentId) { this.parentId = parentId; }

    public Date getCreatedTime() { return createdTime; }
    public void setCreatedTime(Date createdTime) { this.createdTime = createdTime; }

    public List<Region> getChildren() { return children; }
    public void setChildren(List<Region> children) { this.children = children; }

    // 添加子节点
    public void addChild(Region child) {
        children.add(child);
    }

    @Override
    public String toString() {
        return getRegionTypeName() + ": " + regionName + " (" + regionCode + ")";
    }

    // 获取地区类型名称
    public String getRegionTypeName() {
        switch (regionType) {
            case 1: return "省";
            case 2: return "市";
            case 3: return "县/区";
            case 4: return "乡/镇";
            case 5: return "村";
            default: return "未知";
        }
    }
}