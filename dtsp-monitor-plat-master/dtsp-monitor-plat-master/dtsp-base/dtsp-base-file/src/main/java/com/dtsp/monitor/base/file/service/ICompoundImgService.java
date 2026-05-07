package com.dtsp.monitor.base.file.service;

/**
 * 电子卡合成
 */
public interface ICompoundImgService {

    /**
     * 合成图片
     * @param backgroundUrl          背景图地址
     * @param logoUrl   头像地址
     * @param custindo      卡片打印信息（透传）
     * @return
     */
    String comPoundImg(String backgroundUrl, String logoUrl, String[] custindo) throws Exception;

    /**
     * 获取图片相对目录
     * @param schoolcode
     * @param type
     * @param imgType
     * @return
     */
    String getImgDestPath(String schoolcode, String type, String imgType);

}
