package com.dtsp.monitor.server.web.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.dtsp.monitor.api.file.remote.FileControllerClient;
import com.dtsp.monitor.base.common.vo.Result;
import com.dtsp.monitor.data.entity.response.OssFile;
import com.dtsp.monitor.data.system.pub.domain.DtFile;
import com.dtsp.monitor.data.system.pub.enums.FileTypes;
import com.dtsp.monitor.data.system.pub.service.IDtFileService;
import com.dtsp.monitor.server.web.common.enums.ResponseCode;
import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.response.ImageResponse;
import com.dtsp.monitor.server.web.service.ImageFileService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.time.LocalDateTime;

/**
 * @Author tangziya
 * @Date: 2024-06-22
 * @Description:
 */
@Service
public class ImageFileServiceImpl implements ImageFileService {
    private static final Logger logger = LoggerFactory.getLogger(ImageFileServiceImpl.class);


    @Resource
    private FileControllerClient fileControllerClient;
    @Resource
    private IDtFileService fileService;

    @Override
    public RestResult<ImageResponse> uploadImage(String type, MultipartFile file) {
        logger.info("文件信息上传：type={}，name={}", type, file.getOriginalFilename());
        Result<OssFile> result = fileControllerClient.uploadOSS(file);
        logger.info("文件信息上传,返回的结果：result={}", JSONObject.toJSONString(result));
        if (result.isSuccess()) {
            OssFile dssFile = result.getResult();
            DtFile dtFile = this.initDtFile(type, dssFile);
            int i = fileService.insertDtFile(dtFile);
            if (i > 0) {
                ImageResponse imageResponse = new ImageResponse();
                imageResponse.setId(dtFile.getFileId());
                return RestResult.success(imageResponse);
            }
        }
        return RestResult.fail(ResponseCode.FAILED);
    }

    private DtFile initDtFile(String type, OssFile dssFile) {
        DtFile dtFile = new DtFile();
        dtFile.setFileId(Long.valueOf(FileTypes.getCode1(type) + System.currentTimeMillis()));
        dtFile.setFileName(dssFile.getName());
        dtFile.setFilePath(dssFile.getFilePath());
        //System.out.println("name:"+dssFile.getName());
        //String[] names = dssFile.getName().split("\\.");
        //System.out.println("names大小:"+names.length);
        dtFile.setFileSubject(dssFile.getName().split("\\.")[1]);
        dtFile.setFileType(type);
        dtFile.setUrl(dssFile.getDomain() + dssFile.getFilePath());
        dtFile.setCreateTime(LocalDateTime.now());
        dtFile.setCreateBy("sys");
        dtFile.setUpdateTime(LocalDateTime.now());
        dtFile.setUpdateBy("sys");
        return dtFile;
    }
}
