package com.dtsp.monitor.server.task.response;

import lombok.Data;

/**
 * @Description TODO    教练员年度再教育返回报文
 * @Author mlx99
 * @Date 2024/12/29 上午10:45
 * @Version 1.0
 */
@Data
public class TrainCoachCardResponse {

    private String imageUrl;

    private GradeCertificate gradeCertificate;
    /**
     * 报名时间
     */
    private String stuDate;
    private String site;
    /**
     * 考试时间
     */
    private String exam_time;

    @Data
    public static class GradeCertificate {
        private int id;
        private String certificate_code;
        private String certificate_qr_code;
        private int org_id;
        private String org_name;
        private int stu_id;
        private String stu_name;
        private long card_type;
        private String idcard;
        private String faceimg;
        private String apply_type;
        private long exam_time_ct;
        private String score_ct;
        private int status_ct;
        private long exam_time_ar;
        private String score_ar;
        private int status_ar;
        private long exam_time_all;
        private String score_all;
        private int status_all;
        private int total_score;
        private long start_time;
        private long end_time;
        private long ctime;
        private int is_audit;
        private String audit_name;
        private String audit_time;
        private String pdf_url;
        private int print_count;
        private String print_time;
        private int is_make;
        private String make_url;
        private Long make_time;
        /**
         * 报名时间
         */
        private Long bm_date;
        /**
         * 考试时间
         */
        private Long exam_time;
        /**
         * 是否参与考试
         */
        private String exam_type;
    }


}
