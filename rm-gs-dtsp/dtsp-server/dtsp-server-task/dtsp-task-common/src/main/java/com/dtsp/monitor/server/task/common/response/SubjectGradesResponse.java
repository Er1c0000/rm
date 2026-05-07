package com.dtsp.monitor.server.task.common.response;

import lombok.Data;

import java.util.List;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/9/26 上午9:07
 * @Version 1.0
 */
@Data
public class SubjectGradesResponse {
    /**
     * 数据集
     */
    private List<SubjectGradesData> dataList;
    /**
     * 同条数
     */
    private Long totalrows;
    /**
     * 当前页码
     */
    private Long pageindex;
    /**
     * 总页数
     */
    private Long totalpages;

    @Data
    public static class SubjectGradesData {

        private Long id;
        /**
         * 身份证
         */
        private String sfzmhm;
        /**
         * 姓名
         */
        private String ksxmi;
        /**
         * 考试科目
         */
        private String kskm;
        /**
         * 考试成绩
         */
        private Long kscj;
        /**
         * 考试时间
         */
        private Long ksrq;
        /**
         * 创建时间
         */
        private Long ctime;
    }
}
