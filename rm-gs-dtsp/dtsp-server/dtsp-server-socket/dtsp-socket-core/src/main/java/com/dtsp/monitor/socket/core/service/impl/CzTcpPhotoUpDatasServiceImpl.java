package com.dtsp.monitor.socket.core.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONObject;
import com.dtsp.monitor.api.file.remote.FileControllerClient;
import com.dtsp.monitor.base.common.vo.Result;
import com.dtsp.monitor.data.entity.response.OssFile;
import com.dtsp.monitor.data.system.pub.Vo.ImageResponse;
import com.dtsp.monitor.data.system.pub.domain.DtFile;
import com.dtsp.monitor.data.system.pub.domain.DtPhotoUpDatas;
import com.dtsp.monitor.data.system.pub.enums.FileTypes;
import com.dtsp.monitor.data.system.pub.service.IDtFileService;
import com.dtsp.monitor.data.system.pub.service.IDtPhotoUpDatasService;
import com.dtsp.monitor.socket.common.protocol.t808.T8900_0900_photo_up_data;
import com.dtsp.monitor.socket.core.service.CzTcpPhotoUpDatasService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.time.LocalDateTime;

/**
 * @Description TODO
 * @Author 闵立雄
 * @Date 2024/6/30 上午8:50
 * @Version 1.0
 */

@Service
public class CzTcpPhotoUpDatasServiceImpl implements CzTcpPhotoUpDatasService {
    private static final Logger log = LoggerFactory.getLogger(CzTcpPhotoUpDatasServiceImpl.class.getSimpleName());
    @Autowired
    private IDtPhotoUpDatasService photoUpDatasService;
    @Resource
    private FileControllerClient fileControllerClient;
    @Resource
    private IDtFileService fileService;


    public void insert(T8900_0900_photo_up_data request) {
        DtPhotoUpDatas photoUpDatas = new DtPhotoUpDatas();
        photoUpDatas.setMobileNo(request.getHeader().getMobileNo());
        photoUpDatas.setTerminalNo(request.getTerminalNo());
        photoUpDatas.setPhotoNum(request.getPhotoNum());
        photoUpDatas.setCreatedAt(LocalDateTime.now());

        /*
       0：中心查询的图片；
        1：紧急报警主动上传的图片；
        2：关车门后达到指定车速主动上传的图片；
        3：侧翻报警主动上传的图片；
        4：上客；
        5：定时拍照；
        6：进区域；
        7：出区域；
        8：事故疑点(紧急刹车)；
        9：开车门；
        17：学员登录拍照；
        18：学员登出拍照；
        19：学员培训过程中拍照；
        20：教练员登录拍照；
        21：教练员登出拍照
         */
        String type = "";
        if(request.getType() == 17 || request.getType() == 18 || request.getType() == 19){
            type = "stuimg";
        }
        else if(request.getType() == 20 || request.getType() == 21){
            type = "coachimg";
        }
        ImageResponse response = this.uploadImage(request.getPhotoNum(), type, request.getPhotoData());
        if(ObjectUtil.isNotEmpty(response)){
            photoUpDatas.setFileId(response.getId());
        }
        this.photoUpDatasService.save(photoUpDatas);
    }


    public ImageResponse uploadImage(String imageNo, String type, byte [] fileData) {

        if(ObjectUtil.isNotEmpty(fileData)) {
            String fileName = System.currentTimeMillis() + "_" + imageNo + ".jpg";
            try {
                MultipartFile file = new MockMultipartFile(fileName, fileName, "image/jpg", fileData);
                log.info("文件信息上传：type={}，name={}", type, file.getOriginalFilename());
                Result<OssFile> result = fileControllerClient.uploadOSS(file);
                log.info("文件信息上传,返回的结果：result={}", JSONObject.toJSONString(result));
                if (result.isSuccess()) {
                    OssFile dssFile = result.getResult();
                    DtFile dtFile = this.initDtFile(type, dssFile);
                    int i = fileService.insertDtFile(dtFile);
                    if (i > 0) {
                        ImageResponse imageResponse = new ImageResponse();
                        imageResponse.setId(dtFile.getFileId());
                        log.info("文件信息上传成功,返回的结果：id={}", imageResponse.getId());
                        return imageResponse;
                    }
                }
            } catch (Exception e) {
                log.error("保存照片数据失败。", e);
            }
        }
        return null;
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
