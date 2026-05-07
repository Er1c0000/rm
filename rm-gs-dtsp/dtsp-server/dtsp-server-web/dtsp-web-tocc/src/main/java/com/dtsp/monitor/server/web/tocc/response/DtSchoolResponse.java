package com.dtsp.monitor.server.web.tocc.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class DtSchoolResponse implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 自增id */
    private Long id;

    /** 培训机构编号 */
    private String inscode;
    //省份代码
    private String province;

    //城市代码
    private String city;

    //所在区/县代码
    private String district;

    /** 培训机构名称/填写名称全称 */
    private String schoolname;

    /** 培训机构简称/填写简称 */
    private String shortname;

    /** 培训机构介绍 */
    private String introduce;

    /** 经营许可证编号 */
    private String licnum;

    /** 经营许可日期/YYYYMMDD */
    private String licetime;

    /** 营业执照注册号/营业执照号与社会信用代码至少有1个不为空 */
    private String business;

    /** 统一社会信用代码 */
    private String creditcode;

    /** 驾校图片 */
    private String album;

    /** 培训机构地址 */
    private String address;

    /** 经纬度 */
    private String location;

    /** 邮政编码 */
    private String postcode;

    /** 法人代表 */
    private String legal;

    /** 联系人 */
    private String contact;

    /** 联系电话 */
    private String phone;

    /** 经营范围/下列编码可多选，以英文逗号分隔： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P */
    private String busiscope;

    /** 经营状态/采用1位数字码，定义如下： 1:营业 2:停业 3:整改 4:停业整顿 5:歇业 6:注销 7=停训,8=停止招生 9:其他 dict_school_busistatus */
    private Integer busistatus;


    /** 分类等级/1:一级 2:二级 3:三级 dict_school_level */
    private Integer schoollevel;

    /** 教练员总数 */
    private String coachnumber;

    /** 考核员总数 */
    private String grasupvnum;

    /** 安全员总数 */
    private String safmngnum;

    /** 教练车总数 */
    private String tracarnum;

    /** 教室总面积 */
    private String classroom;

    /** 理论教室面积 */
    private String thclassroom;

    /** 教练场总面积 */
    private String praticefield;

    /** 信誉等级：dict_reputation_level 0:-- 1:B 2:A 3:AA 4:AAA */
    private Integer reputationLevel;


    /** 信誉状态：dict_reputation_status 0:不变 1:上升 2:下降 */
    private Integer reputationStatus;

    /** 相册 */
    private String photos;

    /** 投诉数量 */
    private Long complaintNum;

    /** 最近投诉时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime complaintAt;

    /** 排序 */
    private Integer sort;

    /** 备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案 */
    private Integer syncStatus;

    /** 审核状态：0-等待审核，1-审核通过， 2-审核不通过，3-修改待审核 */
    private Integer checkStatus;

    private String checkStatusvalue;

    /** 删除时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime deleteTime;

    /** 拉黑状态：dict_black_status 0未拉黑  1已拉黑 */
    private Integer blackStatus;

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

}