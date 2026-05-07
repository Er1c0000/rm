package com.dtsp.monitor.base.file.service;

public interface IUploadImgService {

    /**
     * 将图片上传到云
     * @param imgPath       图片物理路径
     * @param token         云请求token
     * @return  返回图片云路径
     */
    String sendImageToCloud(String imgPath, String token) throws Exception;

}
