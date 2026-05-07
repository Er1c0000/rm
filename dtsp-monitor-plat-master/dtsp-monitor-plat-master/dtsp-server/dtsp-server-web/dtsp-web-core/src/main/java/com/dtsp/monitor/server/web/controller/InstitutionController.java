package com.dtsp.monitor.server.web.controller;

import cn.hutool.core.util.ObjectUtil;
import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.request.InstitutionRequest;
import com.dtsp.monitor.server.web.request.InstitutionUpdateRequest;
import com.dtsp.monitor.server.web.response.InstitutionResponse;
import com.dtsp.monitor.server.web.service.InstitutionService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

/**
 * @Author tangziya
 * @Date: 2024-06-21
 * @Description:
 */
@Api(tags = "培训机构")
@RestController
@RequestMapping()
public class InstitutionController {
    @Autowired
    private InstitutionService driTraInstitutionService;

    @ApiOperation("C.6.2.1.1　备案培训机构接口")
    @PostMapping("/institution")
    public RestResult<InstitutionResponse> institution(@RequestBody @Valid InstitutionRequest institutionRequest) {
        if(ObjectUtil.isEmpty(institutionRequest.getBusiness()) && ObjectUtil.isEmpty(institutionRequest.getCreditcode())){
            return RestResult.error("请输入营业执照注册号或统一社会信用代码");
        }
        return driTraInstitutionService.addInstitution(institutionRequest);
    }

    @ApiOperation("C.6.2.1.2　修改培训机构接口")
    @PostMapping("/institution/update")
    public RestResult update(@RequestBody @Valid InstitutionUpdateRequest institutionRequest) {
        return driTraInstitutionService.updateInstitution(institutionRequest);
    }
}