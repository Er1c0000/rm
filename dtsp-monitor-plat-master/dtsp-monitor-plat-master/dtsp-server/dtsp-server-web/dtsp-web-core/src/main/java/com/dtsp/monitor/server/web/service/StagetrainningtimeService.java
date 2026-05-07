package com.dtsp.monitor.server.web.service;

import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.request.GraduationRequest;
import com.dtsp.monitor.server.web.request.StageTrainningRequest;
import com.dtsp.monitor.server.web.response.StagetrainningtimereviewResponse;

public interface StagetrainningtimeService {

    RestResult stagetrainningtime(StageTrainningRequest stageTrainningRequest);

    RestResult<StagetrainningtimereviewResponse> stagetrainningtimereview(String stunum, Integer subject);

    RestResult  graduation(GraduationRequest graduationRequest);
}
