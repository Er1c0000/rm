package com.dtsp.monitor.base.face.controller;


import cn.hutool.core.lang.UUID;
import com.dtsp.monitor.base.common.utils.ResultUtil;
import com.dtsp.monitor.base.common.vo.Result;
import com.dtsp.monitor.base.face.handler.FaceServerHandler;
import com.dtsp.monitor.data.entity.response.FaceSimilarity;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;

@Slf4j
@RestController
public class FaceController {


    @Autowired
    private FaceServerHandler faceServerHandler;


    @PostMapping(value = "/faceVerify", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Result<FaceSimilarity> faceVerify(@RequestPart("source_image") MultipartFile sourceImage, @RequestPart("target_image") MultipartFile targetImage) throws Exception {
        FaceSimilarity similarity = this.faceServerHandler.faceVerification(sourceImage, targetImage);
        return ResultUtil.data(similarity);
    }

    @PostMapping(value = "/faceSimilarity", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Result<FaceSimilarity> faceSimilarity(@RequestPart("source_image") File sourceImage, @RequestPart("target_image") File targetImage) throws Exception {
        FaceSimilarity similarity = this.faceServerHandler.faceVerification(sourceImage, targetImage);
        return ResultUtil.data(similarity);
    }

    @PostMapping(value = "/faceCompare")
    public Result<FaceSimilarity> faceCompare(@RequestParam("sourceImage") byte [] sourceImage, @RequestParam("sourceImage") byte [] targetImage){
        String sourceImageFileName = "sourceImageFile_"+UUID.randomUUID().toString() + ".jpg";
        String targetImageFileName = "targetImageFile"+UUID.randomUUID().toString() + ".jpg";
        MultipartFile sourceImageFile = new MockMultipartFile(sourceImageFileName, sourceImageFileName, "image/jpg", sourceImage);
        MultipartFile targetImageFile = new MockMultipartFile(targetImageFileName, targetImageFileName, "image/jpg", targetImage);
        FaceSimilarity similarity = this.faceServerHandler.faceVerification(sourceImageFile, targetImageFile);
        return ResultUtil.data(similarity);
    }


}
