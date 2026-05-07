package com.dtsp.monitor.data.system.pub.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.dtsp.monitor.base.common.annotation.Excel;
import com.dtsp.monitor.base.common.core.domain.BaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 学员对象 dt_student
 *
 * @author sh
 * @date 2024-06-25
 */
@TableName("dt_student")
@Data
public class DtStudent extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 自增id
     */
    private Integer id;

    /**
     * 学员编号	统一编号
     */
    @Excel(name = "学员编号")
    private String stunum;

    /**
     * 培训机构编号	统一编号
     */
    @Excel(name = "培训机构编号")
    private String inscode;

    /**
     * 驾校名称
     */
    @Excel(name = "驾校名称")
    private String schoolName;

    /**
     * 证件类型	1:身份证 2:护照 3:军官证 4:驾驶证 5:其他 dict_card_type
     */
    @Excel(name = "证件类型",readConverterExp = "1=身份证,2=护照,3=军官证,4:驾驶证,5:其他")
    private Integer cardtype;

    /**
     * 证件号
     */
    @Excel(name = "证件号")
    private String idcard;

    /**
     * 国籍
     */
    @Excel(name = "国籍")
    private String nationality;

    /**
     * 姓名
     */
    @Excel(name = "姓名")
    private String name;

    /**
     * 性别	1:男性;2:女性 dict_sex
     */
    @Excel(name = "性别",readConverterExp = "1=男性,2=女性")
    private Integer sex;

    /**
     * 手机号码
     */
    @Excel(name = "手机号码")
    private String phone;

    /**
     * 联系地址
     */
    @Excel(name = "联系地址")
    private String address;

    /**
     * 照片文件ID	成功上传的学员头像照片文件ID
     */
    private String photo;

    /**
     * 准许文件照片文件ID
     */
    private String photo1;

    @TableField(exist = false)
    private String photourl;//照片文件地址
    /**
     * 指纹图片ID
     */
    private String fingerprint;

    /**
     * 业务类型	0:初领 1:增领 9:其他 dict_business_type
     */
    @Excel(name = "业务类型",readConverterExp = "0=初领,1=增领,9=其他")
    private Integer busitype;

    /**
     * 驾驶证号
     */
    @Excel(name = "驾驶证号")
    private String drilicnum;

    /**
     * 驾驶证初领日期	YYYYMMDD
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "驾驶证初领日期", width = 30, dateFormat = "yyyy-MM-dd")
    private String fstdrilicdate;

    /**
     * 原准驾车型	下列编码单选： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P
     */
    @Excel(name = "原准驾车型")
    private String perdritype;

    /**
     * 培训车型	下列编码单选： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P
     */
    @Excel(name = "培训车型")
    private String traintype;

    /**
     * 报名时间	YYYYMMDD
     */
    @Excel(name = "报名时间")
    private String applydate;

    /**
     * 排序
     */
    @Excel(name = "排序")
    private Integer sort;

    /**
     * 总培训学时
     */
    @Excel(name = "总培训学时")
    private Integer totalStudyTime;

    /**
     * 当前已完成的培训学时
     */
    @Excel(name = "当前已完成的培训学时")
    private Integer nowStudyTime;

    /**
     * 总培训里程
     */
    @Excel(name = "总培训里程")
    private Integer totalStudyKm;

    /**
     * 当前已完成的培训里程
     */
    @Excel(name = "当前已完成的培训里程")
    private Integer nowStudyKm;

    /**
     * 报名金额
     */
    @Excel(name = "报名金额")
    private BigDecimal applyFee;

    /**
     * 银行账户
     */
    @Excel(name = "银行账户")
    private String bankAccount;

    /**
     * 余额
     */
    @Excel(name = "余额")
    private BigDecimal balance;

    /**
     * 是否评价：0 未评价 1已评价
     */
    @Excel(name = "是否评价",readConverterExp = "0=未评价,1=已评价")
    private Integer isComment;

    /**
     * 学员类型：1-首次学车学员 2-其他驾校转学学员
     */
    @Excel(name = "学员类型",readConverterExp = "1=首次学车学员,2=其他驾校转学学员")
    private Integer type;

    /**
     * 学员状态：1-正在学习，2-正在申请退学，3-正在申请转学中，4-已退学，5-已结业
     */
    @Excel(name = "学员状态",readConverterExp = "1=正在学习,2=正在申请退学,3=正在申请转学中,4=已退学,5=已结业")
    private Integer status;

    /**
     * 备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案
     */
    @Excel(name = "备案状态",readConverterExp = "0=提交待备案,1=申请备案中,2=已备案,3=修改未备案,4=打回待重新备案")
    private Integer syncStatus;

    /**
     * 学员来源：1-监管平台，2-计时平台
     */
    @Excel(name = "学员来源",readConverterExp = "1=监管平台,2=计时平台")
    private Integer sourcesType;

    /**
     * 删除时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "删除时间", width = 30, dateFormat = "yyyy-MM-dd")
    private LocalDateTime deletedAt;

    @TableField(exist = false)
    private String[] ids;

    @TableField(exist = false)
    private Long jurid;

    @TableField(exist = false)
    private List<Long> jurids;

    @TableField(exist = false)
    private List<Long> schoolids;

    /** 备案时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime syncTime;

    @TableField(exist = false)
    private String district;

    /**
     * 关联的用户端会员ID (对应 member_user.id)
     */
    private Long member_user_id;

    /**
     * 缴费状态：1-部分付款（对应JP的部分支付） 2-已付款（对应JP的支付完成） 3-退款中 4-已退款（JP退学） 5-资金冻结中（JP未结算、部分结算） 6-资金解冻完毕（JP结算完成）
     */
    @Excel(name = "缴费状态", readConverterExp = "1=部分付款,2=已付款,3=退款中,4=已退款,5=资金冻结中,6=资金解冻完毕")
    private Integer pay_status;

    /**
     * 是否删除
     */
    private Boolean deleted;

    /**
     * 租户编号
     */
    private Long tenant_id;

    /**
     * 驾校统一社会信用代码
     */
    private String creditcode;

    /**
     * 报名订单号
     */
    private String enroll_id;

    /**
     * 报名订单编号（合同编号）
     */
    private String contractno;

    /**
     * 学员卡类型：-1：二维码；-2：其他
     */
    private String Ocardtype;

    /**
     * 学员卡号码：卡号或二维码信息
     */
    private String Ocardpid;

    /**
     * 学员卡状态：-0：未绑定；-1绑定
     */
    private String Ocardstu;

    /**
     * 是否外省学员：-0本省；-1外省
     */
    private String isotherprovince;

    /**
     * 开班日期: YYYYMMDD表示班期
     */
    @TableField("Openingdate")
    private String openingdate;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 创建人
     */
    private String createBy;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    /**
     * 更新人
     */
    private String updateBy;
}
