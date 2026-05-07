package com.dtsp.monitor.server.web.controller;

import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.request.RegionRequest;
import com.dtsp.monitor.server.web.response.RegionReviewResponse;
import com.dtsp.monitor.server.web.service.RegionService;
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
@Api(tags = "培训机构教学区域")
@RestController
public class RegionController {
    @Autowired
    private RegionService regionService;

    @ApiOperation("C.6.2.2.1　新增修改教学区域接口")
    @PostMapping("/region")
    public RestResult region(@RequestBody @Valid RegionRequest regionRequest) {
        return regionService.addOrUpdateRegion(regionRequest);
    }

    @ApiOperation("C.6.2.2.2　教学区域审核结果查询接口")
    @GetMapping("/{inscode}-regionreview-{seq}")
    public RestResult<RegionReviewResponse> regionReview(@PathVariable("inscode")String inscode, @PathVariable("seq")String seq) {
        return regionService.regionReview(inscode, seq);
    }

    @ApiOperation("C.6.2.2.3　删除教学区域接口")
    @DeleteMapping("/{inscode}-region-{seq}")
    public RestResult delete(@PathVariable("inscode")String inscode, @PathVariable("seq")String seq) {
        return regionService.delete(inscode, seq);
    }
}