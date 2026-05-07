package com.dtsp.monitor.server.web.service;

import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.request.CoachRequest;
import com.dtsp.monitor.server.web.request.ExaminerRequest;
import com.dtsp.monitor.server.web.request.ExaminerUpdateRequest;
import com.dtsp.monitor.server.web.response.CoachResponse;
import com.dtsp.monitor.server.web.response.ExaminerResponse;

/**
 * @Author tangziya
 * @Date: 2024-06-21
 * @Description:
 */
public interface ExaminerService {

    RestResult<ExaminerResponse> addExaminer(ExaminerRequest examinerRequest);

    RestResult updateExaminer(ExaminerUpdateRequest update);

    RestResult delete(String examnum);
}
