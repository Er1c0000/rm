package com.dtsp.monitor.server.web.service;

import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.request.TrainingcarRequest;
import com.dtsp.monitor.server.web.request.TrainingcarSubmitRequest;
import com.dtsp.monitor.server.web.request.TrainingcarUpdateRequest;
import com.dtsp.monitor.server.web.response.TrainingcarResponse;

/**
 * @Author tangziya
 * @Date: 2024-06-21
 * @Description:
 */
public interface TrainingCarService {

    RestResult<TrainingcarResponse> addTrainingCar(TrainingcarRequest trainingcarRequest);

    RestResult updateTrainingCar(TrainingcarUpdateRequest trainingcarRequest);

    RestResult delete(String carnum);

    RestResult transferPre(TrainingcarRequest trainingcarRequest);

    RestResult transferSubmit(TrainingcarSubmitRequest trainingcarRequest);
}

