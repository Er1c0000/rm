package com.dtsp.monitor.server.web.controller;

import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.request.ClassRecordRequest;
import com.dtsp.monitor.server.web.request.GraduationRequest;
import com.dtsp.monitor.server.web.request.TrainimginfoRequest;
import com.dtsp.monitor.server.web.request.VideoRecordRequest;
import com.dtsp.monitor.server.web.response.StuResponse;
import com.dtsp.monitor.server.web.service.ClassService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

/**
 * @Author tangziya
 * @Date: 2024-06-21
 * @Description:
 */
@Api(tags = "电子教学")
@RestController
public class ClassController {

    @Autowired
    private ClassService classService;

    @ApiOperation("C.6.3.2　电子教学日志接口")
    @PostMapping("/classrecord")
    public RestResult classrecord(@RequestBody @Valid ClassRecordRequest classRecordRequest) {
        return classService.classrecord(classRecordRequest);
    }


    @ApiOperation("C.6.3.7.1　培训过程图片资料信息接口")
    @PostMapping("/trainimginfo")
    public RestResult trainimginfo(@RequestBody @Valid TrainimginfoRequest trainimginfoRequest) {
        return classService.trainimginfo(trainimginfoRequest);
    }

    @ApiOperation("C.6.3.7.2　培训过程视频资料信息接口")
    @PostMapping("/videoRecord")
    public RestResult videoRecord(@RequestBody @Valid VideoRecordRequest videoRecordRequest) {
        return classService.videoRecord(videoRecordRequest);
    }
}