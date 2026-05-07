package com.dtsp.monitor.server.web.controller;

import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.request.StudentDelRequest;
import com.dtsp.monitor.server.web.request.StudentRequest;
import com.dtsp.monitor.server.web.request.StudentUpdateRequest;
import com.dtsp.monitor.server.web.request.TransfertRequest;
import com.dtsp.monitor.server.web.response.StuResponse;
import com.dtsp.monitor.server.web.response.StudentResponse;
import com.dtsp.monitor.server.web.response.TraininfoResponse;
import com.dtsp.monitor.server.web.service.StudentService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.Valid;

/**
 * @Author tangziya
 * @Date: 2024-06-21
 * @Description:
 */
@Api(tags = "学员信息接口")
@RestController
@RequestMapping()
public class StudentController {

    @Autowired
    private StudentService studentService;

    @ApiOperation("C.6.3.1.1　备案学员")
    @PostMapping("/student")
    public RestResult<StuResponse> student(@RequestBody @Valid StudentRequest studentRequest) {
        return studentService.addStudent(studentRequest);
    }

    @ApiOperation("C.6.3.1.1　解除备案学员")
    @DeleteMapping("/student")
    public RestResult<StuResponse> studentDel(@RequestBody @Valid StudentDelRequest studentRequest) {
        return studentService.delStudent(studentRequest);
    }

    @ApiOperation("C.6.3.1.2　修改学员")
    @PostMapping("/student/update")
    public RestResult update(@RequestBody @Valid StudentUpdateRequest studentRequest) {
        return studentService.updateStudent(studentRequest);
    }

    @ApiOperation("C.6.3.1.3　学员资料查询")
    @GetMapping("/stuinfoquery-{stunum}")
    public RestResult<StudentResponse> stuinfoquery(@PathVariable("stunum") String stunum) {
        return studentService.stuinfoquery(stunum);
    }

    @ApiOperation("C.6.3.1.4　学员培训信息查询")
    @GetMapping("/traininfo-{stunum}")
    public RestResult<TraininfoResponse> traininfo(@PathVariable("stunum") String stunum) {
        return studentService.traininfo(stunum);
    }

    @ApiOperation("C.6.3.1.5　学员跨培训机构备案")
    @GetMapping("/transfert")
    public RestResult transfert(@RequestBody TransfertRequest transfertRequest) {
        return studentService.transfert(transfertRequest);
    }

    @ApiOperation("文件资料信息上传接口")
    @PostMapping("/uploadContract")
    public RestResult uploadContract(@RequestParam("inscode") String inscode, @RequestParam("stunum") String stunum,
        MultipartFile file) {
        return studentService.uploadContract(inscode, stunum, file);
    }
}