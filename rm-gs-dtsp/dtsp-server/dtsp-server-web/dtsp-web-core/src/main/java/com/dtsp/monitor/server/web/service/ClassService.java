package com.dtsp.monitor.server.web.service;

import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.request.*;
import com.dtsp.monitor.server.web.response.CoachResponse;

/**
 * @Author tangziya
 * @Date: 2024-06-21
 * @Description:
 */
public interface ClassService {

    RestResult classrecord(ClassRecordRequest classRecordRequest);

    RestResult trainimginfo(TrainimginfoRequest trainimginfoRequest);

    RestResult videoRecord(VideoRecordRequest videoRecordRequest);
}
