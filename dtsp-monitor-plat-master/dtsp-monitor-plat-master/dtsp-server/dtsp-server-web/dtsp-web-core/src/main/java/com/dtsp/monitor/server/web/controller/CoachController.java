package com.dtsp.monitor.server.web.controller;

import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.request.CoachRequest;
import com.dtsp.monitor.server.web.request.CoachSubmitRequest;
import com.dtsp.monitor.server.web.request.CoachUpdateRequest;
import com.dtsp.monitor.server.web.request.TransferCoachRequest;
import com.dtsp.monitor.server.web.response.CoachResponse;
import com.dtsp.monitor.server.web.service.CoachService;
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
@Api(tags = "教练员信息接口")
@RestController
@RequestMapping()
public class CoachController {
    @Autowired
    private CoachService coachService;

    @ApiOperation("C.6.2.3.1　备案教练员")
    @PostMapping("/coach")
    public RestResult<CoachResponse> coach(@RequestBody @Valid CoachRequest coachRequest) {
        return coachService.addCoach(coachRequest);
    }

    @ApiOperation("C.6.2.3.2　修改教练员")
    @PostMapping("/coach/update")
    public RestResult update(@RequestBody @Valid CoachUpdateRequest update) {
        return coachService.updateCoach(update);
    }

    @ApiOperation("C.6.2.3.3　删除教练员")
    @DeleteMapping("/coach-{coachnum}")
    public RestResult delete(@PathVariable("coachnum") String coachnum) {
        return coachService.delete(coachnum);
    }


    @ApiOperation("C.6.2.3.4　教练员转入备案")
    @PostMapping("/coach/transfer/pre")
    public RestResult transferPre(@RequestBody @Valid TransferCoachRequest transferCoachRequest) {
        return coachService.transferPre(transferCoachRequest);
    }


    @ApiOperation("C.6.2.3.5　教练员转入提交")
    @PostMapping("/coach/transfer/submit")
    public RestResult transferSubmit(@RequestBody @Valid CoachSubmitRequest coachSubmitRequest) {
        return coachService.transferSubmit(coachSubmitRequest);
    }

}