package com.dtsp.monitor.server.web.controller;

import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.request.SecurityguardRequest;
import com.dtsp.monitor.server.web.request.SecurityguardUpdateRequest;
import com.dtsp.monitor.server.web.response.SecurityguardResponse;
import com.dtsp.monitor.server.web.service.SecurityguardService;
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
@Api(tags = "安全员信息接口")
@RestController
@RequestMapping()
public class SecurityguardController {
    @Autowired
    private SecurityguardService securityguardService;

    @ApiOperation("C.6.2.5.1　备案安全员")
    @PostMapping("/securityguard")
    public RestResult<SecurityguardResponse> securityguard(@RequestBody @Valid SecurityguardRequest securityguardRequest) {
        return securityguardService.addSecurityguard(securityguardRequest);
    }

    @ApiOperation("C.6.2.5.2　修改安全员")
    @PostMapping("/securityguard/update")
    public RestResult update(@RequestBody @Valid SecurityguardUpdateRequest update) {
        return securityguardService.updateSecurityguard(update);
    }

    @ApiOperation("C.6.2.5.3　删除安全员")
    @DeleteMapping("/securityguard-{secunum}")
    public RestResult delete(@PathVariable("secunum")String secunum) {
        return securityguardService.delete(secunum);
    }
}