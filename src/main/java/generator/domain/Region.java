package generator.domain;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import javax.validation.constraints.NotNull;

import java.io.Serializable;

import java.util.Date;
import io.swagger.annotations.ApiModelProperty;
import org.hibernate.validator.constraints.Length;

/**
* 地区表（省市县乡村)
* @TableName region
*/
public class Region implements Serializable {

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
    @Size(max= 20,message="编码长度不能超过20")
    @ApiModelProperty("")
    @Length(max= 20,message="编码长度不能超过20")
    private String regionCode;
    /**
    * 
    */
    @NotBlank(message="[]不能为空")
    @Size(max= 50,message="编码长度不能超过50")
    @ApiModelProperty("")
    @Length(max= 50,message="编码长度不能超过50")
    private String regionName;
    /**
    * 1. 省 2. 市 3. 县 4. 乡 5. 村
    */
    @NotNull(message="[1. 省 2. 市 3. 县 4. 乡 5. 村]不能为空")
    @ApiModelProperty("1. 省 2. 市 3. 县 4. 乡 5. 村")
    private Integer regionType;
    /**
    * 
    */
    @ApiModelProperty("")
    private Integer parentId;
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
    private void setRegionCode(String regionCode){
    this.regionCode = regionCode;
    }

    /**
    * 
    */
    private void setRegionName(String regionName){
    this.regionName = regionName;
    }

    /**
    * 1. 省 2. 市 3. 县 4. 乡 5. 村
    */
    private void setRegionType(Integer regionType){
    this.regionType = regionType;
    }

    /**
    * 
    */
    private void setParentId(Integer parentId){
    this.parentId = parentId;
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
    private String getRegionCode(){
    return this.regionCode;
    }

    /**
    * 
    */
    private String getRegionName(){
    return this.regionName;
    }

    /**
    * 1. 省 2. 市 3. 县 4. 乡 5. 村
    */
    private Integer getRegionType(){
    return this.regionType;
    }

    /**
    * 
    */
    private Integer getParentId(){
    return this.parentId;
    }

    /**
    * 
    */
    private Date getCreatedTime(){
    return this.createdTime;
    }

}
