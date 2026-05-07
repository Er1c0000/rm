package top.rangming.dt.module.dt.dal.dataobject.car;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.dt.framework.mybatis.core.dataobject.BaseDO;
import top.rangming.dt.framework.tenant.core.aop.TenantIgnore;

/**
 * 车辆信息 DO
 *
 * @author KB
 */
@TableName("dt_training_car")
@KeySequence("dt_car_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class CarDO extends BaseDO {

    /**
     * 自增id
     */
    @TableId
    private Integer id;
    /**
     * 教练车编号	统一编号
     */
    private String carnum;
    /**
     * 培训机构编号统一编号
     */
    private String inscode;
    /**
     * 培训机构名称
     */
    private String schoolName;
    /**
     * 车架号
     */
    private String franum;
    /**
     * 发动机号
     */
    private String engnum;
    /**
     * 车辆牌号
     */
    private String licnum;
    /**
     * 车牌颜色	1:蓝色 2:黄色 3:黑色 4:白色 5:绿色 9:其他
     */
    private Integer platecolor;
    /**
     * 照片文件ID	成功上传的教练车照片文件ID
     */
    private String photo;
    /**
     * 准许文件照片文件ID
     */
    private String photo1;
    /**
     * 图片文件id
     */
    private String photo2;
    /**
     * 图片文件id
     */
    private String photo3;
    /**
     * 行驶证文件照片文件ID
     */
    private String drilicenseprint;
    /**
     * 生产厂家	如“上汽大众”
     */
    private String manufacture;
    /**
     * 车辆品牌	如“桑塔纳”
     */
    private String brand;
    /**
     * 车辆型号	如“普通桑塔纳”、“桑塔纳2000”
     */
    private String model;
    /**
     * 培训车型	下列编码单选： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P
     */
    private String perdritype;
    /**
     * 购买日期	YYYYMMDD
     */
    private LocalDateTime buydate;
    /**
     * 车辆所属场地id
     */
    private String regionIds;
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
     * 车辆进出场地状态 0：未知 1：在围栏内 2：在围栏外
     */
    private Integer isOut;
    /**
     * 车辆位置信息；经纬度 lng,lat
     */
    private String location;
    /**
     * 车辆留守状态 0:已使用 1:留守中
     */
    private Integer isBehind;
    /**
     * 综合评分
     */
    private Integer commentScore;
    /**
     * 评论数量
     */
    private Integer commentNum;
    /**
     * 删除时间
     */
    private LocalDateTime deletedAt;
    /**
     * 拉黑状态：dict_black_status 0未拉黑  1已拉黑
     */
    private Integer blackStatus;
    /**
     * 删除状态:delstatus  0-正常   1.删除
     */
    private Integer delstatus;
    /**
     * 培训状态采用1位数字码，定义如下： 1:正常 2:停训
     */
    private Integer busistatus;
    /**
     * 0-停用，1-正常
     */
    private Integer carStatus;
    /**
     * 最后在线时间
     */
    private LocalDateTime onlineTime;
    /**
     * 培训在线时间
     */
    private LocalDateTime pxOnlineTime;
    /**
     * 备案时间
     */
    private LocalDateTime syncTime;
    /**
     * 审核时间
     */
    private LocalDateTime checkTime;
    /**
     * 注册时间
     */
    private LocalDateTime registtime;
    /**
     * 报废时间
     */
    private LocalDateTime overtime;
    /**
     * 车辆类型1=燃油车,2=柴油车,3=新能源车
     */
    private String cartype;
    /**
     * 车座数
     */
    private Integer seatCount;
    /**
     * 排量
     */
    private String displacement;
    /**
     * 拍档类型
     */
    private String transmissionType;
    /**
     * 能源类型
     */
    private String energyType;
    /**
     * 许可证号
     */
    private String licenseNumber;

    private String creditcode;


}