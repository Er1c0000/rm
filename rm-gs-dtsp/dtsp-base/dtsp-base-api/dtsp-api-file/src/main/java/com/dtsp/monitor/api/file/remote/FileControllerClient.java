package com.dtsp.monitor.api.file.remote;

import com.dtsp.monitor.base.common.vo.Result;
import com.dtsp.monitor.data.entity.response.OssFile;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/***
 * 文件服务 远程调用
 */
@FeignClient(name = "dtsp-base-file")
public interface FileControllerClient {
    /**
     * 上传图片
     * @param file 是否文件
     * @param updateName 文件目录名称    支持多级目录：/file/data/
     * @param fileOfName 文件目录名称
     * @param flag 是否上传微信：0-不传，1-上传微信
     * @return
     */
    @PostMapping(value = "/upload",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    Result<List> upload(@RequestPart("file") MultipartFile file
            ,@RequestParam("updateName")String updateName,
                        @RequestParam("fileOfName")String fileOfName,
                        @RequestParam("flag")int flag);


    /**
     * 上传文件到oss
     * @param file 文件
     * @return
     */
    @PostMapping(value = "/uploadOSS",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    Result<OssFile> uploadOSS(@RequestPart("file") MultipartFile file);

    /**
     * 获取图片服务器根目录
     * @return
     */
    @PostMapping(value = "/getUploadPath")
    Result getUploadPath();
}
