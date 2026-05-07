package top.rangming.dt.module.dt.controller.admin.coursewares.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 课程和课程明细关联对象 sh_drive_course_detail
 *
 * @author rena
 * @date 2025-05-14
 */
@Data
public class ShDriveCourseDetail
{

    private Long id;

    private String proname;

    private Long courseDetailsId;


    private Long courseid;

    private String coursename;

    private String coursedesc;


    private String coursecode;


    private Long driveId;


    private String driveName;


    private String traintype;


    private BigDecimal trustamt;


    private BigDecimal nottgAmt;


    private BigDecimal courseamt;

    private BigDecimal proamt;


    private Long status;

    private String dsamount;


    private String pxday;//N个工作日通知乙方参加培训

    private String ksday;//N个工作日通知乙方参加考试

    private String content1;


    private String content2;


    private String pic1;


    private String pic2;


    private String pic3;

    private String isfront;


    private String isrequired;


    private LocalDateTime begdate;


    private LocalDateTime enddate;

    /** 阶段id */
    private Long setpId;

    /** 阶段名称 */
    private String setpName;

    /** 商品数量 */
    private Long num;


}
