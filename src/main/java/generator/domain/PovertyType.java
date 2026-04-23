package generator.domain;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import javax.validation.constraints.NotNull;

import java.io.Serializable;

import java.util.Date;
import io.swagger.annotations.ApiModelProperty;
import org.hibernate.validator.constraints.Length;

/**
* 贫困种类表
* @TableName poverty_type
*/
public class PovertyType implements Serializable {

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
    private String typeName;
    /**
    * 
    */
    @Size(max= 255,message="编码长度不能超过255")
    @ApiModelProperty("")
    @Length(max= 255,message="编码长度不能超过255")
    private String description;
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
    private void setTypeName(String typeName){
    this.typeName = typeName;
    }

    /**
    * 
    */
    private void setDescription(String description){
    this.description = description;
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
    private String getTypeName(){
    return this.typeName;
    }

    /**
    * 
    */
    private String getDescription(){
    return this.description;
    }

    /**
    * 
    */
    private Date getCreatedTime(){
    return this.createdTime;
    }

}
