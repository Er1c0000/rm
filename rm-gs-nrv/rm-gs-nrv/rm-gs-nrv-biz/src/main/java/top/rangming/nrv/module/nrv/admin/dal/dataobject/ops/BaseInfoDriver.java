package top.rangming.nrv.module.nrv.admin.dal.dataobject.ops;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.Data;

import java.util.Date;
@Data
@TableName("base_info_driver")
public class BaseInfoDriver extends Model<BaseInfoDriver> {

    @TableId(
            value = "id",
            type = IdType.AUTO
    )
    private Long id;
    @TableField("company_id")
    private String companyId;
    private Integer address;
    @TableField("driver_name")
    private String driverName;
    @TableField("driver_phone")
    private String driverPhone;
    @TableField("driver_gender")
    private String driverGender;
    @TableField("driver_birthday")
    private Long driverBirthday;
    @TableField("driver_nationality")
    private String driverNationality;
    @TableField("driver_nation")
    private String driverNation;
    @TableField("driver_marital_status")
    private String driverMaritalStatus;
    @TableField("driver_language_level")
    private String driverLanguageLevel;
    @TableField("driver_education")
    private String driverEducation;
    @TableField("driver_census")
    private String driverCensus;
    @TableField("driver_address")
    private String driverAddress;
    @TableField("driver_contact_address")
    private String driverContactAddress;
    @TableField("photo_id")
    private String photoId;
    @TableField("license_id")
    private String licenseId;
    @TableField("license_photo_id")
    private String licensePhotoId;
    @TableField("driver_type")
    private String driverType;
    @TableField("get_driver_license_date")
    private Long getDriverLicenseDate;
    @TableField("driver_license_on")
    private Long driverLicenseOn;
    @TableField("driver_license_off")
    private Long driverLicenseOff;
    @TableField("taxi_driver")
    private Integer taxiDriver;
    @TableField("certificate_no")
    private String certificateNo;
    @TableField("network_car_issue_organization")
    private String networkCarIssueOrganization;
    @TableField("network_car_issue_date")
    private Long networkCarIssueDate;
    @TableField("get_network_car_proof_date")
    private Long getNetworkCarProofDate;
    @TableField("network_car_proof_on")
    private Long networkCarProofOn;
    @TableField("network_car_proof_off")
    private Long networkCarProofOff;
    @TableField("register_date")
    private Long registerDate;
    @TableField("full_time_driver")
    private Integer fullTimeDriver;
    @TableField("in_driver_blacklist")
    private Integer inDriverBlacklist;
    @TableField("commercial_type")
    private Integer commercialType;
    @TableField("contract_company")
    private String contractCompany;
    @TableField("contract_on")
    private Long contractOn;
    @TableField("contract_off")
    private Long contractOff;
    @TableField("emergency_contact")
    private String emergencyContact;
    @TableField("emergency_contact_phone")
    private String emergencyContactPhone;
    @TableField("emergency_contact_address")
    private String emergencyContactAddress;
    private Integer state;
    private Integer flag;
    @TableField("update_time")
    private Long updateTime;
    private String reserved;
    @TableField("insert_time")
    private Date insertTime;
    @TableField("modify_time")
    private Date modifyTime;
}