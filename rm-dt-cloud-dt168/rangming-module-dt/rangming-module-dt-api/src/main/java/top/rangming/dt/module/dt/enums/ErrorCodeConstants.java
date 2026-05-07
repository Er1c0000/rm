package top.rangming.dt.module.dt.enums;

import top.rangming.dt.framework.common.exception.ErrorCode;

public interface ErrorCodeConstants {
    ErrorCode CAR_NOT_EXISTS = new ErrorCode(0,"车辆信息不存在");
    ErrorCode COACH_NOT_EXISTS = new ErrorCode(1,"教练信息不存在");
    ErrorCode DEVICE_NOT_EXISTS = new ErrorCode(2,"设备信息不存在");
    ErrorCode EXAMINE_NOT_EXISTS = new ErrorCode(3,"考核员信息不存在");
    ErrorCode REGIONS_NOT_EXISTS = new ErrorCode(4,"场地信息不存在");
    ErrorCode SCHOOL_NOT_EXISTS = new ErrorCode(5,"驾校信息不存在");
    ErrorCode SECURITY_NOT_EXISTS = new ErrorCode(6,"安全员信息不存在");
    ErrorCode STUDENT_NOT_EXISTS = new ErrorCode(7,"学员信息不存在");
    ErrorCode TEACH_SUBJECT_NOT_EXISTS = new ErrorCode(8, "学员阶段培训不存在");
    ErrorCode ACCIDENT_NOT_EXISTS = new ErrorCode(9, "交通违法和事故不存在");
    ErrorCode QUALITY_EVALUATION_NOT_EXISTS = new ErrorCode(10, "质量信誉考核不存在");
    ErrorCode ARTICLE_NOT_EXISTS = new ErrorCode(11, "文章管理不存在");
    ErrorCode EVALUATION_NOT_EXISTS = new ErrorCode(12, "评价信息不存在");
}
