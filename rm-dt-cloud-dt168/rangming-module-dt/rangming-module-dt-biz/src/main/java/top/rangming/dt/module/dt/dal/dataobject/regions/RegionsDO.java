package top.rangming.dt.module.dt.dal.dataobject.regions;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.dt.framework.mybatis.core.dataobject.BaseDO;
import top.rangming.dt.framework.tenant.core.aop.TenantIgnore;

/**
 * 驾校教学区域 DO
 *
 * @author KB
 */
@TableName("dt_region")
@KeySequence("dt_regions_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class RegionsDO extends BaseDO {

    /**
     * 自增id
     */
    @TableId
    private Integer id;
    /**
     * 培训机构编号	统一编号
     */
    private String inscode;
    /**
     * 驾校名称
     */
    private String schoolName;
    /**
     * 教学区域编号	计时平台顺序编号
     */
    private String seq;
    /**
     * 教学区域名称
     */
    private String regionsName;
    /**
     * 场地图片
     */
    private String album;
    /**
     * 教学区域地址
     */
    private String address;
    /**
     * 教学区域面积	单位:m2
     */
    private String area;
    /**
     * 教学区域类型1：科目二； 2：科目三
     */
    private Integer type;
    /**
     * 培训车型	下列编码可多选，以英文逗号分隔 A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P
     */
    private String vehicletype;
    /**
     * 多边形坐标序列	经度1，纬度1；经度2，纬度2；经度3，纬度3； ……
     */
    private String polygon;
    /**
     * 可容纳车辆数
     */
    private String totalvehnum;
    /**
     * 已投放车辆数
     */
    private String curvehnum;
    /**
     * 类型：1主训练场  2分训场
     */
    private Integer siteType;
    /**
     * 场地性质（租赁/自有）
     */
    private String regionProperty;
    /**
     * 排序
     */
    private Integer sort;
    /**
     * 备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案
     */
    private Integer syncStatus;
    /**
     * 审核状态：0-等待审核，1-审核通过， 2-审核失败，3-修改待审核
     */
    private Integer checkStatus;
    /**
     * 信息来源 1:驾校,2:计时首次提交,3:计时
     */
    private Integer sourceType;
    /**
     * 评论数量
     */
    private Integer commentNum;
    /**
     * 综合评分
     */
    private Integer commentScore;
    /**
     * 创建人
     */
    //private String createBy;
    @TableField(value = "create_by", fill = FieldFill.INSERT)
    private String creator;
    /**
     * 更新人
     */
    @TableField(value = "update_by", fill = FieldFill.INSERT)
    private String updater;
    /**
     * 删除时间
     */
    private LocalDateTime deletedAt;
    /**
     * 删除状态:delstatus  0-正常   1.删除
     */
    private Integer delstatus;
    /**
     * 文件ID
     */
    private String fileId;
    /**
     * 备案时间
     */
    private LocalDateTime syncTime;
    /**
     * 审核时间
     */
    private LocalDateTime checkTime;

    private String creditcode;

}