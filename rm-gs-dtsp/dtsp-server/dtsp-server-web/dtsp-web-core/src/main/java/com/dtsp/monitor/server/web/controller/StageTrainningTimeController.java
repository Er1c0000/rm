package com.dtsp.monitor.server.web.controller;

import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.request.GraduationRequest;
import com.dtsp.monitor.server.web.request.StageTrainningRequest;
import com.dtsp.monitor.server.web.response.StagetrainningtimereviewResponse;
import com.dtsp.monitor.server.web.service.StagetrainningtimeService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

/**
 * @Author tangziya
 * @Date: 2024-07-09
 * @Description:
 */
@Api(tags = "学时信息接口")
@RestController
public class StageTrainningTimeController {

    @Autowired
    private StagetrainningtimeService stagetrainningtimeService;

    @ApiOperation("C.6.3.3.1　阶段培训记录上报接口")
    @PostMapping("/stagetrainningtime")
    public RestResult stagetrainningtime(@RequestBody @Valid StageTrainningRequest stageTrainningRequest) {
        return stagetrainningtimeService.stagetrainningtime(stageTrainningRequest);
    }

    @ApiOperation("C.6.3.3.2　阶段学时审核结果查询信息接口")
    @GetMapping("/{stunum}-stagetrainningtimereview-{subject}")
    public RestResult<StagetrainningtimereviewResponse> stagetrainningtimereview(@PathVariable("stunum") String stunum, @PathVariable("subject") Integer subject) {
        return stagetrainningtimeService.stagetrainningtimereview(stunum, subject);
    }

    @ApiOperation("C.6.3.4　结业信息接口")
    @PostMapping("/graduation")
    public RestResult graduation(@RequestBody @Valid GraduationRequest graduationRequest) {
        return stagetrainningtimeService.graduation(graduationRequest);
    }

}