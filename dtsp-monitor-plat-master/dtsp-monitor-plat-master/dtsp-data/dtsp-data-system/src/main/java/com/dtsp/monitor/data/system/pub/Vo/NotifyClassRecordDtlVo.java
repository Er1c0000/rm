package com.dtsp.monitor.data.system.pub.Vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/11/24 下午10:36
 * @Version 1.0
 */
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class NotifyClassRecordDtlVo {
    /**
     * 	是	字符型	F16	培训机构编号	统一编号
     */
    private String inscode;
    /**
     * 	是	字符型	F16	学员编号	统一编号
     */
    private String stunum;
    /**
     * 	是否	字符型	F16	教练员编号	可选，统一编号，远程教育平台不使用
     */
    private String coachnum;
    /**
     * 	是否	字符型	F16	教练车编号	可选，统一编号，远程教育平台不使用
     */
    private String carnum;
    /**
     * 	是否	字符型	F16	计时终端编号	可选，统一编号，远程教育平台不使用
     */
    private String simunum;
    /**
     * 	是	字符型	F5	平台编号	计时平台或远程教育平台编号
     */
    private String platnum;
    /**
     * 	是	字符型	F5	电子教学日志编号	平台自主编号
     */
    private String recnum;
    /**
     * 	是	字符型	F10	课程编码	见A4.2
     */
    private String subjcode;
    /**
     * 	是	数值型	V8	审核阶段
     * 	            1:第一部分；
     *             2:第二部分；
     *             3:第三部分；
     *             4:第四部分
     */
    private String chencksubject;
    /**
     * 	是	字符型	V10	审核结果
     */
    private String checkresult;
    /**
     * 是	字符型	F10	审核学时数
     */
    private String checktime;
    /**
     * 	是	字符型	V100	失败原因
     */
    private String errmsg;
}
