package com.dtsp.monitor.server.web.controller;

import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.response.ImageResponse;
import com.dtsp.monitor.server.web.service.ImageFileService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

/**
 * @Author tangziya
 * @Date: 2024-06-21
 * @Description:
 */
@Api(tags = "文件资料信息")
@RestController
@RequestMapping()
public class FileController {
    @Autowired
    private ImageFileService imageFileService;

    @ApiOperation("文件资料信息上传接口")
    @PostMapping("/imageup/{type}")
    public RestResult<ImageResponse> imageup(@PathVariable("type")String type, MultipartFile file) {
        return imageFileService.uploadImage(type,file);
    }
}