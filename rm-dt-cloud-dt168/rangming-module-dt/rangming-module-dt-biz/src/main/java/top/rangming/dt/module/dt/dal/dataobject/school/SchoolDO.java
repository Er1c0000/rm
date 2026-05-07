package top.rangming.dt.module.dt.dal.dataobject.school;


import lombok.*;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.dt.framework.mybatis.core.dataobject.BaseDO;
import top.rangming.dt.framework.tenant.core.aop.TenantIgnore;

/**
 * 培训机构表，即驾校 DO
 *
 * @author KB
 */
@TableName("dt_school")
@KeySequence("dt_school_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class SchoolDO extends BaseDO {

    /**
     * 自增id
     */
    @TableId
    private Integer id;
    /**
     * 培训机构编号
     */
    private String inscode;
    /**
     * 关联 system_area 表的 id, 通常存储最末级，如区县ID
     */
    private Integer areaId;
    /**
     * 培训机构名称/填写名称全称
     */
    private String schoolname;
    /**
     * 培训机构简称/填写简称
     */
    private String shortname;
    /**
     * 培训机构介绍
     */
    private String introduce;
    /**
     * 经营许可证编号
     */
    private String licnum;
    /**
     * 经营许可日期/YYYY-MM-DD
     */
    private LocalDateTime licetime;
    /**
     * 营业执照注册号/营业执照号与社会信用代码至少有1个不为空
     */
    private String business;
    /**
     * 统一社会信用代码
     */
    private String creditcode;
    /**
     * 驾校图片
     */
    private String album;
    /**
     * 培训机构地址
     */
    private String address;
    /**
     * 经纬度
     */
    private String location;
    /**
     * 法人代表
     */
    private String legal;
    /**
     * 联系人
     */
    private String contact;
    /**
     * 联系电话
     */
    private String phone;
    /**
     * 经营范围/下列编码可多选，以英文逗号分隔： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P
     */
    private String busiscope;
    /**
     * 经营状态/采用1位数字码，定义如下： 1:营业 2:停业 3:整改 4:停业整顿 5:歇业 6:注销 7=停训,8=停止招生9:其他 dict_school_busistatus
     */
    private Integer busistatus;
    /**
     * 分类等级/1:一级 2:二级 3:三级 dict_school_level
     */
    private Integer schoollevel;
    /**
     * 教练员总数
     */
    private String coachnumber;
    /**
     * 考核员总数
     */
    private String grasupvnum;
    /**
     * 安全员总数
     */
    private String safmngnum;
    /**
     * 教练车总数
     */
    private String tracarnum;
    /**
     * 教室总面积
     */
    private String classroom;
    /**
     * 理论教室面积
     */
    private String thclassroom;
    /**
     * 教练场总面积
     */
    private String praticefield;
    /**
     * 信誉等级：dict_reputation_level 0:-- 1:B 2:A 3:AA 4:AAA
     */
    private Integer reputationLevel;
    /**
     * 信誉状态：dict_reputation_status 0:不变 1:上升 2:下降
     */
    private Integer reputationStatus;
    /**
     * 相册
     */
    private String photos;
    /**
     * 投诉数量
     */
    private Integer complaintNum;
    /**
     * 最近投诉时间
     */
    private LocalDateTime complaintAt;
    /**
     * 排序
     */
    private Integer sort;
    /**
     * 备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案 5.解除备案
     */
    private Integer syncStatus;
    /**
     * 审核状态：0-等待审核，1-审核通过， 2-审核失败，3-修改待审核
     */
    private Integer checkStatus;
    /**
     * 删除时间
     */
    private LocalDateTime deleteTime;
    /**
     * 拉黑状态：dict_black_status 0未拉黑  1已拉黑
     */
    private Integer blackStatus;
    /**
     * 管辖机构ID
     */
    private Integer jurid;
    /**
     * 驾校代码（公安）
     */
    private String drivecode;
    /**
     * 备案时间
     */
    private LocalDateTime syncTime;
    /**
     * 审核时间
     */
    private LocalDateTime checkTime;

//    private double longitude;
//
//    private double latitude;
    @TableField(exist = false) // MyBatis-Plus 注解
    private Double distance;

    private double longitude;

    private double latitude;

    // 新增临时字段（非数据库字段）
    @TableField(exist = false) // 标记为非数据库字段
    private String subject2PassRate;

    @TableField(exist = false)
    private String subject3PassRate;

    @TableField("online_store_status")
    private Integer onlineStoreStatus;
    // 在 SchoolDO 实体类中新增两个字段（示例）
    @TableField(exist = false) // 标记为非数据库字段
    private String subject1PassRate; // 科一通过率
    @TableField(exist = false) // 标记为非数据库字段
    private String subject4PassRate; // 科四通过率

    @TableField(exist = false) // MyBatis-Plus 注解
    private double lessThanDistance;

    // 新增四个科目通过率字段
    @TableField(exist = false) // MyBatis-Plus 注解
    private Double subject1Rate;  // 科目一平均通过率

    @TableField(exist = false) // MyBatis-Plus 注解
    private Double subject2Rate;  // 科目二平均通过率

    @TableField(exist = false) // MyBatis-Plus 注解
    private Double subject3Rate;  // 科目三平均通过率

    @TableField(exist = false) // MyBatis-Plus 注解
    private Double subject4Rate;  // 科目四平均通过率

    //legal_person_name
    private String legalPersonName;
    //legal_person_id
    private String legalPersonId;
    //legal_person_phone
    private String legalPersonPhone;
    //bank_name
    private String bankName;
    //bank_province
    private String bankProvince;
    //bank_city
    private String bankCity;
    //bank_branch
    private String bankBranch;
    //company_account_name
    private String companyAccountName;
    //company_account_number
    private String companyAccountNumber;
    //timing_institution
    private String timingInstitution;

    private String email;

    private LocalDateTime establish_date;

    private double registerCapital;

    private String website;

    private String busisLicense;
    private String driveLicense;
    private String legalCard1;
    private String legalCard2;

    private Integer EsEnterpriseId;





}