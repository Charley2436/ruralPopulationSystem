// Operator.java
package com.rural.population.entity;

import java.util.Date;

public class Operator {
    private Integer id;
    private String username;
    private String password;
    private String name;
    private String idCard;
    private String gender;
    private String address;
    private String phone;
    private String email;
    private Integer workRegionId;
    private Boolean isAdmin;
    private Date createdTime;

    // 关联的地区名称（非数据库字段）
    private String workRegionName;

    public Operator() {}

    public Operator(String username, String password, String name,
                    String idCard, String gender, Boolean isAdmin) {
        this.username = username;
        this.password = password;
        this.name = name;
        this.idCard = idCard;
        this.gender = gender;
        this.isAdmin = isAdmin;
    }

    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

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

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Integer getWorkRegionId() { return workRegionId; }
    public void setWorkRegionId(Integer workRegionId) { this.workRegionId = workRegionId; }

    public Boolean getIsAdmin() { return isAdmin; }
    public void setIsAdmin(Boolean isAdmin) { this.isAdmin = isAdmin; }

    public Date getCreatedTime() { return createdTime; }
    public void setCreatedTime(Date createdTime) { this.createdTime = createdTime; }

    public String getWorkRegionName() { return workRegionName; }
    public void setWorkRegionName(String workRegionName) { this.workRegionName = workRegionName; }

    // 判断是否是管理员
    public boolean isAdmin() {
        return isAdmin != null && isAdmin;
    }

    @Override
    public String toString() {
        return "Operator [id=" + id + ", username=" + username + ", name=" + name +
                ", gender=" + gender + ", phone=" + phone + ", isAdmin=" + isAdmin + "]";
    }
}