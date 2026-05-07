package com.dtsp.monitor.data.system.pub.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.dtsp.monitor.base.common.annotation.Excel;
import com.dtsp.monitor.base.common.core.domain.BaseEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Set;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@TableName("dt_transfer_coach")
public class DtTransferCoach extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 自增id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 教练员转入编号
     */
    @Excel(name = "教练员转入编号")
    private String transfernum;

    /**
     * 培训机构编号
     */
    @Excel(name = "培训机构编号")
    private String inscode;

    /** 管辖机构名称 */
    @Excel(name = "管辖机构名称")
    @TableField(exist = false)
    private String jurname;

    /**
     * 培训机构名称
     */
    @Excel(name = "培训机构名称")
    private String schoolName;

    /**
     * 内部唯一标识
     */
    @Excel(name = "内部唯一标识")
    private String insideMark;

    /**
     * 姓名
     */
    @Excel(name = "姓名")
    private String coachName;

    /**
     * 性别	1:男性;2:女性
     */
    @Excel(name = "性别",readConverterExp = "1=男性,2=女性")
    private Integer sex;

    /**
     * 身份证号
     */
    @Excel(name = "身份证号")
    private String idcard;

    /**
     * 手机号码
     */
    @Excel(name = "手机号码")
    private String mobile;

    /**
     * 联系地址
     */
    @Excel(name = "联系地址")
    private String address;

    /**
     * 照片文件ID	成功上传的教练员头像文件ID
     */
    private String photo;

    /**
     * 准许文件照片文件ID
     */
    private String photo1;

    /**
     * 驾驶证图片文件id
     */
    private String photo2;

    /**
     * 成功上传的留底备案图片文件ID
     */
    private String photo3;

    /**
     * 执教证证图片文件id
     */
    private String photo4;

    /**
     * 指纹图片ID	成功上传的指纹图片ID
     */
    private String fingerprint;

    /**
     * 行驶证证照片文件id
     */
    private String drilicenseprint;

    /**
     * 驾驶证号
     */
    @Excel(name = "驾驶证号")
    private String drilicence;

    /**
     * 驾驶证初领日期	YYYY-MM-DD
     */
    @Excel(name = "驾驶证初领日期")
    private String fstdrilicdate;

    /**
     * 职业资格证号
     */
    @Excel(name = "职业资格证号")
    private String occupationno;

    /**
     * 职业资格等级	1:一级 2:二级 3:三级 4:四级
     */
    @Excel(name = "职业资格等级",readConverterExp = "1=一级,2=二级,3=三级,4=四级")
    private Integer occupationlevel;

    /**
     * 准教科目
     */
    @Excel(name = "准教科目")
    private String teachingsubjects;

    /**
     * 准驾车型	下列编码单选： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P
     */
    @Excel(name = "准驾车型")
    private String dripermitted;

    /**
     * 准教车型	下列编码单选： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P
     */
    @Excel(name = "准教车型")
    private String teachpermitted;

    /**
     * 供职状态	0:在职 1:离职
     */
    @Excel(name = "供职状态",readConverterExp = "0=在职,1=离职")
    private Integer employstatus;

    /**
     * 入职日期	YYYY-MM-DD
     */
    @Excel(name = "入职日期")
    private String hiredate;

    /**
     * 离职日期	YYYY-MM-DD
     */
    @Excel(name = "离职日期")
    private String leavedate;

    /**
     * 备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案
     */
    @Excel(name = "备案状态",readConverterExp = "0=提交待备案,1=申请备案中,2=已备案,3=修改未备案,4=打回待重新备案")
    private Integer syncStatus;

    /**
     * 审核状态：0-等待审核，1-审核通过， 2-审核失败，3-修改待审核
     */
    @Excel(name = "审核状态",readConverterExp = "0=等待审核,1=审核通过,2=审核不通过,3=修改待审核")
    private Integer checkStatus;

    /**
     * 信息来源 1:驾校,2:计时首次提交,3:计时
     */
    @Excel(name = "信息来源",readConverterExp = "1=驾校,2=计时首次提交,3=计时")
    private Integer sourceType;

    /**
     * 执教卡号
     */
    private String certificateCode;

    @TableField(exist = false)
    private String[] ids;

    @TableField(exist = false)
    private String district;

    @TableField(exist = false)
    private Set<String> inscodes;

    @TableField(exist = false)
    private Long jurid;

    @TableField(exist = false)
    private List<Long> jurids;

    @TableField(exist = false)
    private List<Long> schoolids;

    @TableField(exist = false)
    private String photourl;//照片文件地址

}
