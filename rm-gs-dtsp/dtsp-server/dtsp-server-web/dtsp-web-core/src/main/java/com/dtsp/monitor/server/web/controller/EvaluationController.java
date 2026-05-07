package com.dtsp.monitor.server.web.controller;

import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.request.EvaluationRequest;
import com.dtsp.monitor.server.web.response.EvaluationResponse;
import com.dtsp.monitor.server.web.service.EvaluationService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

/**
 * @Author tangziya
 * @Date: 2024-06-21
 * @Description:
 */
@Api(tags = "评价信息接口")
@RestController
public class EvaluationController {

    @Autowired
    private EvaluationService evaluationService;

    @ApiOperation("C.6.3.5.1　评价信息交换接口")
    @PostMapping("/evaluation")
    public RestResult evaluation(@RequestBody @Valid EvaluationRequest evaluationRequest) {
        return evaluationService.evaluation(evaluationRequest);
    }

    @ApiOperation("C.6.3.5.2　评价信息查询接口")
    @GetMapping("/{inscode}-evaluationquery-{querydate}")
    public RestResult<List<EvaluationResponse>> evaluationquery(@PathVariable("inscode") String inscode, @PathVariable("querydate") String querydate) {
        return evaluationService.evaluationquery(inscode, querydate);
    }
}