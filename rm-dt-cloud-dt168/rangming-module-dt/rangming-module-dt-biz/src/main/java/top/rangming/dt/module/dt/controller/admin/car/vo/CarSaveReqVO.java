package top.rangming.dt.module.dt.controller.admin.car.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 车辆信息新增/修改 Request VO")
@Data
public class CarSaveReqVO {

    @Schema(description = "自增id", requiredMode = Schema.RequiredMode.REQUIRED, example = "12310")
    private Integer id;

    @Schema(description = "教练车编号	统一编号")
    private String carnum;

    @Schema(description = "培训机构编号统一编号", requiredMode = Schema.RequiredMode.REQUIRED)
    //@NotEmpty(message = "培训机构编号统一编号不能为空")
    private String inscode;

    @Schema(description = "培训机构名称", example = "王五")
    @NotEmpty(message = "培训机构名称不能为空")
    private String schoolName;

    @Schema(description = "车架号")
    private String franum;

    @Schema(description = "发动机号")
    private String engnum;

    @Schema(description = "车辆牌号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "车辆牌号不能为空")
    private String licnum;

    @Schema(description = "车牌颜色	1:蓝色 2:黄色 3:黑色 4:白色 5:绿色 9:其他", requiredMode = Schema.RequiredMode.REQUIRED)
    //@NotNull(message = "车牌颜色	1:蓝色 2:黄色 3:黑色 4:白色 5:绿色 9:其他不能为空")
    private Integer platecolor;

    @Schema(description = "照片文件ID	成功上传的教练车照片文件ID", requiredMode = Schema.RequiredMode.REQUIRED)
    //@NotEmpty(message = "照片文件ID	成功上传的教练车照片文件ID不能为空")
    private String photo;

    @Schema(description = "准许文件照片文件ID")
    private String photo1;

    @Schema(description = "图片文件id")
    private String photo2;

    @Schema(description = "图片文件id")
    private String photo3;

    @Schema(description = "行驶证文件照片文件ID")
    private String drilicenseprint;

    @Schema(description = "生产厂家	如“上汽大众”", requiredMode = Schema.RequiredMode.REQUIRED)
    //@NotEmpty(message = "生产厂家	如“上汽大众”不能为空")
    private String manufacture;

    @Schema(description = "车辆品牌	如“桑塔纳”", requiredMode = Schema.RequiredMode.REQUIRED)
   // @NotEmpty(message = "车辆品牌	如“桑塔纳”不能为空")
    private String brand;

    @Schema(description = "车辆型号	如“普通桑塔纳”、“桑塔纳2000”")
    private String model;

    @Schema(description = "培训车型	下列编码单选： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    //@NotEmpty(message = "培训车型	下列编码单选： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P不能为空")
    private String perdritype;

    @Schema(description = "购买日期	YYYYMMDD")
    private LocalDateTime buydate;

    @Schema(description = "车辆所属场地id")
    private String regionIds;

    @Schema(description = "排序")
    private Integer sort;

    @Schema(description = "备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    //@NotNull(message = "备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案不能为空")
    private Integer syncStatus;

    @Schema(description = "审核状态：0-等待审核，1-审核通过， 2-审核失败，3-修改待审核", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    //@NotNull(message = "审核状态：0-等待审核，1-审核通过， 2-审核失败，3-修改待审核不能为空")
    private Integer checkStatus;

    @Schema(description = "信息来源 1:驾校,2:计时首次提交,3:计时", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    //@NotNull(message = "信息来源 1:驾校,2:计时首次提交,3:计时不能为空")
    private Integer sourceType;

    @Schema(description = "车辆进出场地状态 0：未知 1：在围栏内 2：在围栏外")
    private Integer isOut;

    @Schema(description = "车辆位置信息；经纬度 lng,lat")
    private String location;

    @Schema(description = "车辆留守状态 0:已使用 1:留守中")
    private Integer isBehind;

    @Schema(description = "综合评分")
    private Integer commentScore;

    @Schema(description = "评论数量")
    private Integer commentNum;

    @Schema(description = "删除时间")
    private LocalDateTime deletedAt;

    @Schema(description = "拉黑状态：dict_black_status 0未拉黑  1已拉黑", example = "1")
    private Integer blackStatus;

    @Schema(description = "删除状态:delstatus  0-正常   1.删除", example = "1")
    private Integer delstatus;

    @Schema(description = "培训状态采用1位数字码，定义如下： 1:正常 2:停训", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    //@NotNull(message = "培训状态采用1位数字码，定义如下： 1:正常 2:停训不能为空")
    private Integer busistatus;

    @Schema(description = "0-停用，1-正常", example = "1")
    private Integer carStatus;

    @Schema(description = "最后在线时间")
    private LocalDateTime onlineTime;

    @Schema(description = "培训在线时间")
    private LocalDateTime pxOnlineTime;

    @Schema(description = "备案时间")
    private LocalDateTime syncTime;

    @Schema(description = "审核时间")
    private LocalDateTime checkTime;

    @Schema(description = "注册时间")
    private LocalDateTime registtime;

    @Schema(description = "报废时间")
    private LocalDateTime overtime;

    @Schema(description = "车辆类型1=燃油车,2=柴油车,3=新能源车", example = "1")
    private String cartype;

    @Schema(description = "车座数", example = "27528")
    private Integer seatCount;

    @Schema(description = "排量")
    private String displacement;

    @Schema(description = "拍档类型", example = "1")
    private String transmissionType;

    @Schema(description = "能源类型", example = "2")
    private String energyType;

    @Schema(description = "许可证号")
    private String licenseNumber;

    @Schema(description = "培训机构编号	社会统一信用代码")
    private String creditcode;

}