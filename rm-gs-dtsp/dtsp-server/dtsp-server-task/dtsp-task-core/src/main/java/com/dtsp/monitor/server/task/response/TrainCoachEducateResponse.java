package com.dtsp.monitor.server.task.response;

import lombok.Data;

import java.util.List;

/**
 * @Description TODO    教练员年度再教育返回报文
 * @Author mlx99
 * @Date 2024/12/29 上午10:45
 * @Version 1.0
 */
@Data
public class TrainCoachEducateResponse {

    private TrainStudySummary trainStudySummary;

    private List<TrainStudyTbLogs> trainStudyTbLogs;

    @Data
    public static class TrainStudySummary {
        private int id;
        private int dept_id;
        private String dept_name;
        private int stu_id;
        private String stu_name;
        private String idcard;
        private String tb_code;
        private String tb_name;
        private Long business_type;
        private Long tb_duration;
        private Long study_duration;
        private Long offline_duration;
        private Long is_finish;
        private Long start_time;
        private Long end_time;
        private String update_ctime;
        private Long ctime;
    }

    @Data
    public static class TrainStudyTbLogs {
        private int id;
        private String out_id;
        private int dept_id;
        private String dept_name;
        private String code;
        private int stu_id;
        private String stu_name;
        private String idcard;
        private String tb_code;
        private String tb_name;
        private int business_type;
        private String video_name;
        private long video_long;
        private long study_duration;
        private long start_time;
        private long end_time;
        private String ip;
        private String remark;
        private String imgList;
        private String images;
        private long upload_time;
        private long ctime;
    }



}
