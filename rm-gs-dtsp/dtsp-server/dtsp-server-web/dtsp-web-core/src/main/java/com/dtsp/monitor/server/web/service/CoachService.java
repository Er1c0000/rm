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

    /**
     * 备案及修改教练员
     * @param coachRequest 教练员请求对象
     * @return 操作结果
     */
    RestResult<CoachResponse> saveOrUpdateCoach(CoachRequest coachRequest);

    RestResult<CoachResponse> addCoach(CoachRequest coachRequest);

    RestResult updateCoach(CoachUpdateRequest update);

    RestResult delete(String coachnum);

    RestResult  transferPre(TransferCoachRequest transferCoachRequest);

    RestResult  transferSubmit(CoachSubmitRequest coachSubmitRequest);
}
