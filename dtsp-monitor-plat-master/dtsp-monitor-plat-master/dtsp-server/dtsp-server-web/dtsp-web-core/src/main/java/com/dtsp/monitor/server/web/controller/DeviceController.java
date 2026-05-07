package com.dtsp.monitor.server.web.controller;

import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.request.DevassignRequest;
import com.dtsp.monitor.server.web.request.DeviceRequest;
import com.dtsp.monitor.server.web.response.DeviceResponse;
import com.dtsp.monitor.server.web.service.DeviceService;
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
@Api(tags = "计时终端信息接口")
@RestController
@RequestMapping()
public class DeviceController {

    @Autowired
    private DeviceService deviceService;

    @ApiOperation("C.6.2.8.1　备案计时终端")
    @PostMapping("/device")
    public RestResult<DeviceResponse> device(@RequestBody @Valid DeviceRequest deviceRequest) {
        return deviceService.addDevice(deviceRequest);
    }

    @ApiOperation("C.6.2.8.2　车载计程计时终端绑定接口")
    @PostMapping("/devassign")
    public RestResult devassign(@RequestBody @Valid DevassignRequest devassignRequest) {
        return deviceService.devassign(devassignRequest);
    }


    @ApiOperation("C.6.2.8.3　车载计程计时终端解绑接口")
    @PostMapping("/devRembinding")
    public RestResult devRembinding(@RequestBody @Valid DevassignRequest devassignRequest) {
        return deviceService.devRembinding(devassignRequest);
    }


    @ApiOperation("C.6.2.8.4　删除计时终端")
    @DeleteMapping("/device-{devnum}")
    public RestResult delete(@PathVariable("devnum") String devnum) {
        return deviceService.delete(devnum);
    }



}