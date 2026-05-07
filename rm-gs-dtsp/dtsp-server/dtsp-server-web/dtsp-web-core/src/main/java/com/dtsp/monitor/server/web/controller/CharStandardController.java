package com.dtsp.monitor.server.web.controller;

import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.request.CharStandardRequest;
import com.dtsp.monitor.server.web.response.StuResponse;
import com.dtsp.monitor.server.web.service.CharStandardService;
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
@Api(tags = "收费标准信息接口")
@RestController
public class CharStandardController {

    @Autowired
    private CharStandardService charStandardService;

    @ApiOperation("C.6.2.7.1　备案及修改收费标准")
    @PostMapping("/CharStandard")
    public RestResult charStandard(@RequestBody @Valid CharStandardRequest charStandardRequest) {
        return charStandardService.charStandard(charStandardRequest);
    }

    @ApiOperation("C.6.2.7.2　删除收费标准")
    @DeleteMapping("/{inscode}- CharStandard -{seq}")
    public RestResult delete(@PathVariable("inscode")String inscode,@PathVariable("seq")String seq) {
        return charStandardService.delete(inscode,seq);
    }
}