package com.dtsp.monitor.server.web.controller;

import com.dtsp.monitor.data.system.pub.domain.DtComplaint;
import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.request.ComplaintRequest;
import com.dtsp.monitor.server.web.request.EvaluationRequest;
import com.dtsp.monitor.server.web.response.ComplaintResponse;
import com.dtsp.monitor.server.web.service.ComplaintService;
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
@Api(tags = "投诉信息接口")
@RestController
public class ComplaintController {

    @Autowired
    private ComplaintService complaintService;

    @ApiOperation("C.6.3.5.1　评价信息交换接口")
    @PostMapping("/complaint")
    public RestResult complaint(@RequestBody @Valid ComplaintRequest complaintRequest) {
        return complaintService.complaint(complaintRequest);
    }

    @ApiOperation("C.6.3.5.2　评价信息查询接口")
    @GetMapping("/{inscode}-complaintquery-{querydate}")
    public RestResult<List<ComplaintResponse>> complaintquery(@PathVariable("inscode") String inscode, @PathVariable("querydate") String querydate) {
        return complaintService.complaintquery(inscode, querydate);
    }
}