package com.dtsp.monitor.server.web.controller;

import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.request.TrainingcarRequest;
import com.dtsp.monitor.server.web.request.TrainingcarSubmitRequest;
import com.dtsp.monitor.server.web.request.TrainingcarUpdateRequest;
import com.dtsp.monitor.server.web.response.TrainingcarResponse;
import com.dtsp.monitor.server.web.service.TrainingCarService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

/**
 * @Author tangziya
 * @Date: 2024-06-21
 * @Description:
 */
@Api(tags = "教练车信息接口")
@RestController
@RequestMapping()
public class TrainingCarController {
    @Autowired
    private TrainingCarService trainingCarService;

    @ApiOperation("C.6.2.6.1　备案教练车")
    @PostMapping("/trainingcar")
    public RestResult<TrainingcarResponse> trainingcar(@RequestBody @Valid TrainingcarRequest trainingcarRequest) {
        return trainingCarService.addTrainingCar(trainingcarRequest);
    }

    @ApiOperation("C.6.2.6.2　修改教练车")
    @PostMapping("/trainingcar/update")
    public RestResult update(@RequestBody @Valid TrainingcarUpdateRequest trainingcarRequest) {
        return trainingCarService.updateTrainingCar(trainingcarRequest);
    }

    @ApiOperation("C.6.2.6.2　删除教练车")
    @DeleteMapping("/trainingCar-{carnum}")
    public RestResult delete(@PathVariable("carnum") String carnum) {
        return trainingCarService.delete(carnum);
    }


    @ApiOperation("C.6.2.6.4　教练车转入备案")
    @PostMapping("/trainingcar/transfer/pre")
    public RestResult transferPre(@RequestBody @Valid TrainingcarRequest trainingcarRequest) {
        return trainingCarService.transferPre(trainingcarRequest);
    }


    @ApiOperation("C.6.2.6.5　教练车转入提交")
    @PostMapping("/trainingcar/transfer/submit")
    public RestResult transferSubmit(@RequestBody @Valid TrainingcarSubmitRequest trainingcarRequest) {
        return trainingCarService.transferSubmit(trainingcarRequest);
    }
}