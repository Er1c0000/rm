package com.dtsp.monitor.server.web.service;

import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.request.EvaluationRequest;
import com.dtsp.monitor.server.web.response.EvaluationResponse;

import java.util.List;

public interface EvaluationService {
    RestResult evaluation( EvaluationRequest evaluationRequest);

    RestResult<List<EvaluationResponse>>  evaluationquery(String inscode, String querydate);
}
