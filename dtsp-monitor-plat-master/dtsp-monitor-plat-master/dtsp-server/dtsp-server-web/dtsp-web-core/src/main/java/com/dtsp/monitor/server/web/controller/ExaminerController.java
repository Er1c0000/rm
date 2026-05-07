package com.dtsp.monitor.server.web.controller;

import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.request.ExaminerRequest;
import com.dtsp.monitor.server.web.request.ExaminerUpdateRequest;
import com.dtsp.monitor.server.web.response.ExaminerResponse;
import com.dtsp.monitor.server.web.service.ExaminerService;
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
@Api(tags = "考核员信息接口")
@RestController
@RequestMapping()
public class ExaminerController {
    @Autowired
    private ExaminerService examinerService;

    @ApiOperation("C.6.2.3.1　备案考核员")
    @PostMapping("/examiner")
    public RestResult<ExaminerResponse> examiner(@RequestBody @Valid ExaminerRequest examinerRequest) {
        return examinerService.addExaminer(examinerRequest);
    }

    @ApiOperation("C.6.2.3.2　修改考核员")
    @PostMapping("/examiner/update")
    public RestResult update(@RequestBody @Valid ExaminerUpdateRequest update) {
        return examinerService.updateExaminer(update);
    }

    @ApiOperation("C.6.2.3.3　删除考核员")
    @DeleteMapping("/examiner-{examnum}")
    public RestResult delete(@PathVariable("examnum") String examnum) {
        return examinerService.delete(examnum);
    }
}