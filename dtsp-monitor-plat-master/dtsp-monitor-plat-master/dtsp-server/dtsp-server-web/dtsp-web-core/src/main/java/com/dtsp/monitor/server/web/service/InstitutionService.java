package com.dtsp.monitor.server.web.service;

import com.dtsp.monitor.data.system.pub.domain.DtSchool;
import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.request.DeviceRequest;
import com.dtsp.monitor.server.web.request.InstitutionRequest;
import com.dtsp.monitor.server.web.request.InstitutionUpdateRequest;
import com.dtsp.monitor.server.web.request.TrainingcarRequest;
import com.dtsp.monitor.server.web.response.DeviceResponse;
import com.dtsp.monitor.server.web.response.InstitutionResponse;
import com.dtsp.monitor.server.web.response.TrainingcarResponse;

/**
 * @Author tangziya
 * @Date: 2024-06-21
 * @Description:
 */
public interface InstitutionService {

    RestResult<InstitutionResponse> addInstitution(InstitutionRequest institutionRequest);

    RestResult updateInstitution(InstitutionUpdateRequest update);

    RestResult<DtSchool> queryschoolStatus(String inscode);

}
