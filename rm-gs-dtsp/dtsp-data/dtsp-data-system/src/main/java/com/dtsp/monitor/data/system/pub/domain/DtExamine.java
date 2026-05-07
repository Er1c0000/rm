package com.dtsp.monitor.data.system.pub.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.dtsp.monitor.base.common.annotation.Excel;
import com.dtsp.monitor.base.common.core.domain.BaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.List;

@TableName("dt_examine")
@Data
public class DtExamine extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /** 自增id */
    private Integer id;

    /** 考核员编号	统一编号 */
    @Excel(name = "考核员编号")
    private String examnum;

    /** 培训机构编号 */
    @Excel(name = "机构编号")
    private String inscode;

    /** 驾校名称 */
    @Excel(name = "机构名称")
    private String schoolName;

    /** 姓名 */
    @Excel(name = "姓名")
    private String name;

    /** 性别	1:男性;2:女性 */
    @Excel(name = "性别", readConverterExp = "1=男性,2=女性")
    private Integer sex;

    private String sexvalue;

    /** 身份证号 */
    @Excel(name = "身份证号")
    private String idcard;

    /** 手机号码 */
    @Excel(name = "手机号码")
    private String mobile;

    /** 联系地址 */
    @Excel(name = "联系地址")
    private String address;

    /** 照片文件ID	成功上传的教练员头像文件ID */
    private String photo;

    @TableField(exist = false)
    private String photourl;//照片文件地址

    /** 指纹图片ID	成功上传的指纹图片ID */
    private String fingerprint;

    /** 驾驶证号 */
    @Excel(name = "驾驶证号")
    private String drilicence;

    /** 驾驶证初领日期	YYYYMMDD */
    @Excel(name = "驾驶证初领日期")
    private String fstdrilicdate;

    /** 职业资格证号 */
    @Excel(name = "职业资格证号")
    private String occupationno;

    /** 职业资格等级	1:一级 2:二级 3:三级 4:四级 */
    @Excel(name = "职业资格等级", readConverterExp = "1=一级,2=二级,3=三级,4=四级")
    private Integer occupationlevel;

    private String occupationlevelvalue;

    /** 准驾车型	下列编码单选： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P */
    @Excel(name = "准驾车型")
    private String dripermitted;

    /** 准教车型	下列编码单选： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P */
    @Excel(name = "准教车型")
    private String teachpermitted;

    /** 供职状态	0:在职 1:离职 */
    @Excel(name = "供职状态", readConverterExp = "0=在职,1=离职")
    private Integer employstatus;

    private String employstatusvalue;

    /** 入职日期	YYYYMMDD */
    @Excel(name = "入职日期")
    private String hiredate;

    /** 离职日期	YYYYMMDD */
    @Excel(name = "离职日期")
    private String leavedate;

    /** 排序 */
    @Excel(name = "排序")
    private Integer sort;

    /** 备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案 */
    @Excel(name = "备案状态", readConverterExp = "0=提交待备案,1=申请备案中,2=已备案,3=修改未备案,4=打回待重新备案")
    private Integer syncStatus;

    private String syncStatusvalue;

    /** 审核状态：0-等待审核，1-审核通过， 2-审核不通过，3-修改待审核 */
    @Excel(name = "审核状态", readConverterExp = "0=等待审核,1=审核通过,2=审核不通过,3=修改待审核")
    private Integer checkStatus;

    private String checkStatusvalue;

    /** 信息来源 1:驾校,2:计时首次提交,3:计时 */
    @Excel(name = "信息来源", readConverterExp = "1=驾校,2=计时首次提交,3=计时")
    private Integer sourceType;

    private String sourceTypevalue;

    /** 删除时间 */
    @Getter
    @Setter
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "删除时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime deletedAt;

    /** delstatus  0-正常   1.删除*/
    @Excel(name = "删除状态", readConverterExp = "0=正常,1=删除")
    private Integer deleted;

    private String delstatusvalue;

    /** 管辖机构ID */
    private Long jurid;

    @TableField(exist = false)
    private List<Long> jurids;

    @TableField(exist = false)
    private List<Long> schoolids;

    /** 管辖机构名称 */
    @Excel(name = "管辖机构名称")
    private String jurname;

    /** 备案时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime syncTime;

    /** 审核时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime checkTime;

    @TableField(exist = false)
    private String district;

    @TableField(exist = false)
    private String[] ids;
}