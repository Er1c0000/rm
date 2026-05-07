package com.dtsp.monitor.server.task.service;

import com.dtsp.monitor.data.system.pub.domain.SysConfig;
import com.dtsp.monitor.server.task.common.request.SubjectGradesRequest;
import com.dtsp.monitor.server.task.common.response.SubjectGradesResponse;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/9/26 上午9:17
 * @Version 1.0
 */
public interface ISubjectGradesService {


    /**
     *  处理数据
     * @param data
     */
    public void doSubjectGradesService(SubjectGradesResponse.SubjectGradesData data);


    /**
     * 获取考试信息
     * @return
     */
    public SubjectGradesResponse getSubjectGrades(SysConfig config, SubjectGradesRequest request);

}
