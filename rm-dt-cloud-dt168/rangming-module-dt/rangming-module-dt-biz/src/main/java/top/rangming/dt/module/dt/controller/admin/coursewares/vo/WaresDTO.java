package top.rangming.dt.module.dt.controller.admin.coursewares.vo;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;

@Data
public class WaresDTO {
    /** 统⼀社会信⽤代码 */
    private String creditcode;//sh_drive



    /** 班型名称 */
    private String coursename;//sh_drive_course
    /** 车型 */
    private String traintype;//sh_drive_course
    /** 课程描述 */
    private String coursedesc;//sh_drive_course
    /** 图片1 */
    private String pic1="aaaaa";//sh_drive_course

    /** 项目名称 */
    private String proname;//sh_drive_course_detail


    /** 项目类型 */
    private String setpName;//sh_drive_course_details

    /** 商品价格 课程价格=托管金额+自定义金额 */
    private BigDecimal courseamt;//sh_drive_course_details
    /** 商品数量 */
    private Long num;//sh_drive_course_detail
    /** 项目总金额 */
    private BigDecimal proamt;//sh_drive_course_detail


}
