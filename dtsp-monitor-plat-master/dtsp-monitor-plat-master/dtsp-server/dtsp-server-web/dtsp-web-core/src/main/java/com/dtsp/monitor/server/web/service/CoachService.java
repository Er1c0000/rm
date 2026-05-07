package com.dtsp.monitor.server.web.service;

import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.request.*;
import com.dtsp.monitor.server.web.response.CoachResponse;

/**
 * @Author tangziya
 * @Date: 2024-06-21
 * @Description:
 */
public interface CoachService {

    RestResult<CoachResponse> addCoach(CoachRequest coachRequest);

    RestResult updateCoach(CoachUpdateRequest update);

    RestResult delete(String coachnum);

    RestResult  transferPre(TransferCoachRequest transferCoachRequest);

    RestResult  transferSubmit(CoachSubmitRequest coachSubmitRequest);
}
