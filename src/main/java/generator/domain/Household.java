package generator.domain;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;

import java.math.BigDecimal;
import java.util.Date;
import io.swagger.annotations.ApiModelProperty;
import org.hibernate.validator.constraints.Length;

/**
* 户头表
* @TableName household
*/
public class Household implements Serializable {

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
    private String headName;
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
    private BigDecimal homeArea;
    /**
    * 
    */
    @ApiModelProperty("")
    private Integer population;
    /**
    * 
    */
    @ApiModelProperty("")
    private Integer povertyTypeId;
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
    private void setHeadName(String headName){
    this.headName = headName;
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
    private void setHomeArea(BigDecimal homeArea){
    this.homeArea = homeArea;
    }

    /**
    * 
    */
    private void setPopulation(Integer population){
    this.population = population;
    }

    /**
    * 
    */
    private void setPovertyTypeId(Integer povertyTypeId){
    this.povertyTypeId = povertyTypeId;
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
    private String getHeadName(){
    return this.headName;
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
    private BigDecimal getHomeArea(){
    return this.homeArea;
    }

    /**
    * 
    */
    private Integer getPopulation(){
    return this.population;
    }

    /**
    * 
    */
    private Integer getPovertyTypeId(){
    return this.povertyTypeId;
    }

    /**
    * 
    */
    private Date getCreatedTime(){
    return this.createdTime;
    }

}
