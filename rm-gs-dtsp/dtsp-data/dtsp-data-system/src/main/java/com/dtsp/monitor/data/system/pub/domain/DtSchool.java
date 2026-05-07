package com.dtsp.monitor.data.system.pub.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.dtsp.monitor.base.common.annotation.Excel;
import com.dtsp.monitor.base.common.core.domain.BaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.List;

@TableName("dt_school")
@Data
public class DtSchool extends BaseEntity{

    private static final long serialVersionUID = 1L;

    /** 自增id */
    private Long id;

    /** 培训机构编号 */
    @Excel(name = "培训机构编号")
    private String inscode;

    /** 省编码 */
    @Excel(name = "所在省份")
    @TableField(exist = false)
    private String provincename;

    private String province;

    /** 市编码 */
    @Excel(name = "所在城市")
    @TableField(exist = false)
    private String cityname;

    private String city;

    /** 区县行政区划代码/见GB/T 2260 */
    @Excel(name = "所在区/县")
    @TableField(exist = false)
    private String districtname;

    private String district;

    /** 培训机构名称/填写名称全称 */
    @Excel(name = "培训机构名称")
    private String name;

    /** 培训机构简称/填写简称 */
    @Excel(name = "培训机构简称")
    private String shortname;

    /** 培训机构介绍 */
    @Excel(name = "培训机构介绍")
    private String introduce;

    /** 经营许可证编号 */
    @Excel(name = "经营许可证编号")
    private String licnum;

    /** 经营许可日期/YYYYMMDD */
    @Excel(name = "经营许可日期")
    private String licetime;

    /** 营业执照注册号/营业执照号与社会信用代码至少有1个不为空 */
    @Excel(name = "营业执照注册号")
    private String business;

    /** 统一社会信用代码 */
    @Excel(name = "统一社会信用代码")
    private String creditcode;

    /** 驾校图片 */
    private String album;

    @TableField(exist = false)
    private String photourl;//照片文件地址

    /** 培训机构地址 */
    @Excel(name = "培训机构地址")
    private String address;

    /** 经纬度 */
    @Excel(name = "经纬度")
    private String location;

    /** 邮政编码 */
    @Excel(name = "邮政编码")
    private String postcode;

    /** 法人代表 */
    @Excel(name = "法人代表")
    private String legal;

    /** 分类等级level : 1:一级 2:二级 3:三级 */
    @Excel(name = "分类等级",readConverterExp = "1=一级,2=二级,3=三级")
    private String level;

    /** 联系人 */
    @Excel(name = "联系人")
    private String contact;

    /** 联系电话 */
    @Excel(name = "联系电话")
    private String phone;

    /** 经营范围/下列编码可多选，以英文逗号分隔： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P */
    @Excel(name = "经营范围")
    private String busiscope;

    /** 经营状态/采用1位数字码，定义如下： 1:营业 2:停业 3:整改 4:停业整顿 5:歇业 6:注销 7=停训,8=停止招生 9:其他 dict_school_busistatus */
    @Excel(name = "经营状态",readConverterExp = "1=营业,2=停业,3=整改,4=停业整顿,5=歇业,6=注销,7=停训,8=停止招生,9=其他")
    private Integer busistatus;

    @TableField(exist = false)
    private String busistatusvalue;

    /** 分类等级/1:一级 2:二级 3:三级 dict_school_level */
    @Excel(name = "分类等级",readConverterExp = "1=一级,2=二级,3=三级")
    private Integer schoollevel;

    @TableField(exist = false)
    private String schoollevelvalue;

    /** 教练员总数 */
    @Excel(name = "教练员总数")
    private String coachnumber;

    /** 考核员总数 */
    @Excel(name = "考核员总数")
    private String grasupvnum;

    /** 安全员总数 */
    @Excel(name = "安全员总数")
    private String safmngnum;

    /** 教练车总数 */
    @Excel(name = "教练车总数")
    private String tracarnum;

    /** 教室总面积 */
    @Excel(name = "教室总面积")
    private String classroom;

    /** 理论教室面积 */
    @Excel(name = "理论教室面积")
    private String thclassroom;

    /** 教练场总面积 */
    @Excel(name = "教练场总面积")
    private String praticefield;

    /** 信誉等级：dict_reputation_level 0:-- 1:B 2:A 3:AA 4:AAA */
    @Excel(name = "信誉等级",readConverterExp = "0=--,1=B,2=A,3=AA,4=AAA")
    private Integer reputationLevel;

    @TableField(exist = false)
    private String reputationLevelvalue;

    /** 信誉状态：dict_reputation_status 0:不变 1:上升 2:下降 */
    @Excel(name = "信誉状态",readConverterExp = "0=不变,1=上升,2=下降")
    private Integer reputationStatus;

    @TableField(exist = false)
    private String reputationStatusvalue;

    /** 相册 */
    @Excel(name = "相册")
    private String photos;

    /** 投诉数量 */
    @Excel(name = "投诉数量")
    private Long complaintNum;

    /** 最近投诉时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "最近投诉时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime complaintAt;

    /** 排序 */
    @Excel(name = "排序")
    private Integer sort;

    /** 备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案 */
    @Excel(name = "备案状态",readConverterExp = "0=提交待备案,1=申请备案中,2=已备案,3=修改未备案,4=打回待重新备案")
    private Integer syncStatus;

    @TableField(exist = false)
    private String syncStatusvalue;

    /** 审核状态：0-等待审核，1-审核通过， 2-审核不通过，3-修改待审核 */
    @Excel(name = "审核状态",readConverterExp = "0=等待审核,1=审核通过,2=审核不通过,3=修改待审核")
    private Integer checkStatus;

    @TableField(exist = false)
    private String checkStatusvalue;

    /** 删除时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "删除时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime deleteTime;

    /** 是否删除 0-正常，1-已删除 */
    @Excel(name = "是否删除",readConverterExp = "0=正常,1=已删除")
    private Integer deleted;

    /** 拉黑状态：dict_black_status 0未拉黑  1已拉黑 */
    @Excel(name = "拉黑状态",readConverterExp = "0=未拉黑,1=已拉黑")
    private Integer blackStatus;

    @TableField(exist = false)
    private String blackStatusvalue;

    /** 管辖机构ID */
    @TableField(exist = false)
    private Long jurid;

    @TableField(exist = false)
    private List<Long> jurids;

    @TableField(exist = false)
    private List<Long> schoolids;

    /** 管辖机构名称 */
    @Excel(name = "管辖机构名称")
    @TableField(exist = false)
    private String jurname;

    @TableField(exist = false)
    private Long userId;

    /**
     * 终端数量
     */
    @TableField(exist = false)
    private Long devCount;
    /**
     * 区域数量
     */
    @TableField(exist = false)
    private Long regCount;


    /**
     * 驾校代码（公安）
     */
    private String drivecode;

    /** 备案时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime syncTime;

    /** 审核时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime checkTime;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    @TableField(exist = false)
    private String[] ids;
}