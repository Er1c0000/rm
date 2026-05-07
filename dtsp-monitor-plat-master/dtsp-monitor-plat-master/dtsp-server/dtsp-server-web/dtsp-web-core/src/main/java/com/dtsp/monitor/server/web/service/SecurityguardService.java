package com.dtsp.monitor.server.web.service;

import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.request.CoachRequest;
import com.dtsp.monitor.server.web.request.SecurityguardRequest;
import com.dtsp.monitor.server.web.request.SecurityguardUpdateRequest;
import com.dtsp.monitor.server.web.response.SecurityguardResponse;

/**
 * @Author tangziya
 * @Date: 2024-06-21
 * @Description:
 */
public interface SecurityguardService {

    RestResult<SecurityguardResponse> addSecurityguard(SecurityguardRequest securityguardRequest);

    RestResult updateSecurityguard(SecurityguardUpdateRequest securityguardRequest);

    RestResult delete(String secunum);
}
