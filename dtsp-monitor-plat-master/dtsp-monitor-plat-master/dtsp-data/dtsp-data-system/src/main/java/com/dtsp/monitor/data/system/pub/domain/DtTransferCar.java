package com.dtsp.monitor.data.system.pub.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.dtsp.monitor.base.common.annotation.Excel;
import com.dtsp.monitor.base.common.core.domain.BaseEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@TableName("dt_transfer_car")
public class DtTransferCar extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /** 自增id */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 教练车转入编号 */
    @Excel(name = "教练车转入编号")
    private String transfernum;

    /** 培训机构编号统一编号 */
    @Excel(name = "培训机构编号")
    private String inscode;

    /** 培训机构名称 */
    @Excel(name = "培训机构名称")
    private String schoolName;

    /** 车架号 */
    @Excel(name = "车架号")
    private String franum;

    /** 发动机号 */
    @Excel(name = "发动机号")
    private String engnum;

    /** 车辆牌号 */
    @Excel(name = "车辆牌号")
    private String licnum;

    /** 车牌颜色	1:蓝色 2:黄色 3:黑色 4:白色 5:绿色 9:其他 */
    @Excel(name = "车牌颜色",readConverterExp = "1=蓝色,2=黄色,3=黑色,4=白色,5=绿色,9=其他")
    private Integer platecolor;

    /** 照片文件ID	成功上传的教练车照片文件ID */
    private String photo;

    /** 准许文件照片文件ID */
    private String photo1;

    /** 成功上传的留底备案图片文件ID */
    private String photo2;

    /** 行车证文件照片文件ID */
    private String photo3;

    /** 行驶证文件照片文件ID */
    private String drilicenseprint;

    /** 生产厂家	如“上汽大众” */
    @Excel(name = "生产厂家")
    private String manufacture;

    /** 车辆品牌	如“桑塔纳” */
    @Excel(name = "车辆品牌")
    private String brand;

    /** 车辆型号	如“普通桑塔纳”、“桑塔纳2000” */
    @Excel(name = "车辆型号")
    private String model;

    /** 培训车型	下列编码单选： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P */
    @Excel(name = "培训车型")
    private String perdritype;

    /** 购买日期	YYYYMMDD */
    @Excel(name = "购买日期")
    private String buydate;

    /** 车辆所属场地id */
    private String regionIds;

    /** 备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案 */
    @Excel(name = "备案状态",readConverterExp = "0=提交待备案,1=申请备案中,2=已备案,3=修改未备案,4=打回待重新备案")
    private Integer syncStatus;

    /** 审核状态：0-等待审核，1-审核通过， 2-审核失败，3-修改待审核 */
    @Excel(name = "审核状态",readConverterExp = "0=等待审核,1=审核通过,2=审核不通过,3=修改待审核")
    private Integer checkStatus;

    /** 信息来源 1:驾校,2:计时首次提交,3:计时 */
    @Excel(name = "信息来源",readConverterExp = "1=驾校,2=计时首次提交,3=计时")
    private Integer sourceType;

    @TableField(exist = false)
    private String[] ids;

    /** 管辖机构ID */
    @TableField(exist = false)
    private Long jurid;

    @TableField(exist = false)
    private List<Long> jurids;

    @TableField(exist = false)
    private List<Long> schoolids;

    /** 管辖机构名称 */
    @Excel(name = "管辖机构名称")
    @TableField(exist = false)
    private String jurname;

    @TableField(exist = false)
    private String district;

    @TableField(exist = false)
    private String photourl;//照片文件地址
}
