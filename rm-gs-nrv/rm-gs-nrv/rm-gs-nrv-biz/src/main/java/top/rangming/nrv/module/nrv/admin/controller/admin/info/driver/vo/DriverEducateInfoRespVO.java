package top.rangming.nrv.module.nrv.admin.controller.admin.info.driver.vo;
import lombok.Data;


@Data
public class DriverEducateInfoRespVO {

    /**
     * 主键 ID
     */
    private Long id;

    /**
     * 公司标识
     */
    private String companyId;

    private String companyName;

    /**
     * 注册地行政区划
     */
    private Integer address;

    /**
     * 机动车驾驶证号
     */
    private String licenseId;

    /**
     * 培训课程名称
     */
    private String courseName;

    /**
     * 培训课程日期（bigint 类型，通常为时间戳）
     */
    private Long courseDate;

    /**
     * 培训开始时间
     */
    private String startTime;

    /**
     * 培训结束时间
     */
    private String stopTime;

    /**
     * 培训时长
     */
    private Integer duration;

    /**
     * 更新时间（bigint 类型，时间戳）
     */
    private Long updateTime;
}
