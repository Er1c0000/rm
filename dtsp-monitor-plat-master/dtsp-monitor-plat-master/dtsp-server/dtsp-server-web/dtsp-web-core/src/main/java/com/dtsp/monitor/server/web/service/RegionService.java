package com.dtsp.monitor.server.web.service;

import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.request.*;
import com.dtsp.monitor.server.web.response.*;

/**
 * @Author tangziya
 * @Date: 2024-06-21
 * @Description:
 */
public interface RegionService {

    RestResult addOrUpdateRegion(RegionRequest regionRequest);

    RestResult<RegionReviewResponse> regionReview(String inscode, String seq);

    RestResult delete(String inscode, String seq);
}
