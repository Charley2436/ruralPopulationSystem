package generator.domain;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import javax.validation.constraints.NotNull;

import java.io.Serializable;

import java.util.Date;
import io.swagger.annotations.ApiModelProperty;
import org.hibernate.validator.constraints.Length;

/**
* 操作员表
* @TableName operator
*/
public class Operator implements Serializable {

    /**
    * 
    */
    @NotNull(message="[]不能为空")
    @ApiModelProperty("")
    private Integer id;
    /**
    * 
    */
    @NotBlank(message="[]不能为空")
    @Size(max= 50,message="编码长度不能超过50")
    @ApiModelProperty("")
    @Length(max= 50,message="编码长度不能超过50")
    private String username;
    /**
    * 
    */
    @NotBlank(message="[]不能为空")
    @Size(max= 255,message="编码长度不能超过255")
    @ApiModelProperty("")
    @Length(max= 255,message="编码长度不能超过255")
    private String password;
    /**
    * 
    */
    @NotBlank(message="[]不能为空")
    @Size(max= 50,message="编码长度不能超过50")
    @ApiModelProperty("")
    @Length(max= 50,message="编码长度不能超过50")
    private String name;
    /**
    * 
    */
    @NotBlank(message="[]不能为空")
    @Size(max= 18,message="编码长度不能超过18")
    @ApiModelProperty("")
    @Length(max= 18,message="编码长度不能超过18")
    private String idCard;
    /**
    * 1. 男 2. 女
    */
    @NotNull(message="[1. 男 2. 女]不能为空")
    @ApiModelProperty("1. 男 2. 女")
    private Integer gender;
    /**
    * 
    */
    @Size(max= 255,message="编码长度不能超过255")
    @ApiModelProperty("")
    @Length(max= 255,message="编码长度不能超过255")
    private String address;
    /**
    * 
    */
    @Size(max= 11,message="编码长度不能超过11")
    @ApiModelProperty("")
    @Length(max= 11,message="编码长度不能超过11")
    private String phone;
    /**
    * 
    */
    @ApiModelProperty("")
    private Integer workRegionId;
    /**
    * 
    */
    @ApiModelProperty("")
    private Integer isAdmin;
    /**
    * 
    */
    @ApiModelProperty("")
    private Date createdTime;

    /**
    * 
    */
    private void setId(Integer id){
    this.id = id;
    }

    /**
    * 
    */
    private void setUsername(String username){
    this.username = username;
    }

    /**
    * 
    */
    private void setPassword(String password){
    this.password = password;
    }

    /**
    * 
    */
    private void setName(String name){
    this.name = name;
    }

    /**
    * 
    */
    private void setIdCard(String idCard){
    this.idCard = idCard;
    }

    /**
    * 1. 男 2. 女
    */
    private void setGender(Integer gender){
    this.gender = gender;
    }

    /**
    * 
    */
    private void setAddress(String address){
    this.address = address;
    }

    /**
    * 
    */
    private void setPhone(String phone){
    this.phone = phone;
    }

    /**
    * 
    */
    private void setWorkRegionId(Integer workRegionId){
    this.workRegionId = workRegionId;
    }

    /**
    * 
    */
    private void setIsAdmin(Integer isAdmin){
    this.isAdmin = isAdmin;
    }

    /**
    * 
    */
    private void setCreatedTime(Date createdTime){
    this.createdTime = createdTime;
    }


    /**
    * 
    */
    private Integer getId(){
    return this.id;
    }

    /**
    * 
    */
    private String getUsername(){
    return this.username;
    }

    /**
    * 
    */
    private String getPassword(){
    return this.password;
    }

    /**
    * 
    */
    private String getName(){
    return this.name;
    }

    /**
    * 
    */
    private String getIdCard(){
    return this.idCard;
    }

    /**
    * 1. 男 2. 女
    */
    private Integer getGender(){
    return this.gender;
    }

    /**
    * 
    */
    private String getAddress(){
    return this.address;
    }

    /**
    * 
    */
    private String getPhone(){
    return this.phone;
    }

    /**
    * 
    */
    private Integer getWorkRegionId(){
    return this.workRegionId;
    }

    /**
    * 
    */
    private Integer getIsAdmin(){
    return this.isAdmin;
    }

    /**
    * 
    */
    private Date getCreatedTime(){
    return this.createdTime;
    }

}
