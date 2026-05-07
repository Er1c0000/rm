package com.dtsp.monitor.api.face.remote;


import com.dtsp.monitor.base.common.vo.Result;
import com.dtsp.monitor.data.entity.response.FaceSimilarity;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;

/***
 * 人脸识别服务 远程调用
 */
@FeignClient(name = "dtsp-base-face")
public interface FaceControllerClient {

    /**
     * 人脸照片对比
     *
     * @param sourceImage 原照片
     * @param targetImage 对比照片
     * @return
     */
    @PostMapping(value = "/faceVerify", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Result<FaceSimilarity> faceVerify(@RequestPart("source_image") MultipartFile sourceImage, @RequestPart("target_image") MultipartFile targetImage);


    @PostMapping(value = "/faceSimilarity", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Result<FaceSimilarity> faceSimilarity(@RequestPart("source_image") File sourceImage, @RequestPart("target_image") File targetImage);

    @PostMapping(value = "/faceCompare")
    public Result<FaceSimilarity> faceCompare(@RequestParam("sourceImage") byte [] sourceImage, @RequestParam("targetImage") byte [] targetImage);

}
