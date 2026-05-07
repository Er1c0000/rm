package top.rangming.gs.dttrr.dal.dataobject;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import top.rangming.dt.framework.tenant.core.db.TenantBaseDO;

import java.time.LocalDateTime;

/**
 * 电子教学日志数据对象
 *
 * @Author [您的名字]
 * @Date: [当前日期]
 * @Description: 电子教学日志数据实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("dt_teach_record")
public class DtTeachRecord extends TenantBaseDO {

    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 教学记录编号
     */
    private String recordNo;

    /**
     * 教练ID
     */
    private Long coachId;

    /**
     * 学员ID
     */
    private Long studentId;

    /**
     * 车辆ID
     */
    private Long carId;

    /**
     * 教学开始时间
     */
    private LocalDateTime startTime;

    /**
     * 教学结束时间
     */
    private LocalDateTime endTime;

    /**
     * 教学时长（分钟）
     */
    private Integer duration;

    /**
     * 教学地点
     */
    private String location;

    /**
     * 教学内容
     */
    private String content;

    /**
     * 教学评价
     */
    private String evaluation;

    /**
     * 教学状态（0-待审核，1-有效，2-无效）
     */
    private Integer status;

    /**
     * 审核人ID
     */
    private Long auditorId;

    /**
     * 审核时间
     */
    private LocalDateTime auditTime;

    /**
     * 审核意见
     */
    private String auditComment;

    /**
     * 是否有效（0-无效，1-有效）
     */
    private Boolean isValid;

    /**
     * 备注
     */
    private String remark;
}
