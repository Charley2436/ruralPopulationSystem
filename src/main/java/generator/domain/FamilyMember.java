package generator.domain;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.NotNull;


import java.io.Serializable;

import java.util.Date;
import io.swagger.annotations.ApiModelProperty;
import org.hibernate.validator.constraints.Length;

/**
* 家庭成员表
* @TableName family_member
*/
public class FamilyMember implements Serializable {

    /**
    * 
    */
    @NotNull(message="[]不能为空")
    @ApiModelProperty("")
    private Integer id;
    /**
    * 
    */
    @NotNull(message="[]不能为空")
    @ApiModelProperty("")
    private Integer householdId;
    /**
    * 
    */
    @NotBlank(message="[]不能为空")
    @Size(max= 50,message="编码长度不能超过50")
    @ApiModelProperty("")
    @Length(max= 50,message="编码长度不能超过50")
    private String memberName;
    /**
    * 
    */
    @NotBlank(message="[]不能为空")
    @Size(max= 18,message="编码长度不能超过18")
    @ApiModelProperty("")
    @Length(max= 18,message="编码长度不能超过18")
    private String idCard;
    /**
    * 
    */
    @Size(max= 2,message="编码长度不能超过2")
    @ApiModelProperty("")
    @Length(max= 2,message="编码长度不能超过2")
    private String gender;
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
    @Size(max= 255,message="编码长度不能超过255")
    @ApiModelProperty("")
    @Length(max= 255,message="编码长度不能超过255")
    private String workUnit;
    /**
    * 
    */
    @ApiModelProperty("")
    private Date createdTime;
    /**
    * 与户头的关系
    */
    @Size(max= 20,message="编码长度不能超过20")
    @ApiModelProperty("与户头的关系")
    @Length(max= 20,message="编码长度不能超过20")
    private String relationToHousehold;

    /**
    * 
    */
    private void setId(Integer id){
    this.id = id;
    }

    /**
    * 
    */
    private void setHouseholdId(Integer householdId){
    this.householdId = householdId;
    }

    /**
    * 
    */
    private void setMemberName(String memberName){
    this.memberName = memberName;
    }

    /**
    * 
    */
    private void setIdCard(String idCard){
    this.idCard = idCard;
    }

    /**
    * 
    */
    private void setGender(String gender){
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
    private void setWorkUnit(String workUnit){
    this.workUnit = workUnit;
    }

    /**
    * 
    */
    private void setCreatedTime(Date createdTime){
    this.createdTime = createdTime;
    }

    /**
    * 与户头的关系
    */
    private void setRelationToHousehold(String relationToHousehold){
    this.relationToHousehold = relationToHousehold;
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
    private Integer getHouseholdId(){
    return this.householdId;
    }

    /**
    * 
    */
    private String getMemberName(){
    return this.memberName;
    }

    /**
    * 
    */
    private String getIdCard(){
    return this.idCard;
    }

    /**
    * 
    */
    private String getGender(){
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
    private String getWorkUnit(){
    return this.workUnit;
    }

    /**
    * 
    */
    private Date getCreatedTime(){
    return this.createdTime;
    }

    /**
    * 与户头的关系
    */
    private String getRelationToHousehold(){
    return this.relationToHousehold;
    }

}
