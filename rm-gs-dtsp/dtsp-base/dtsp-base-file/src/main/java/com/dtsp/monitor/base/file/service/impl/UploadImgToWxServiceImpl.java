package com.dtsp.monitor.base.file.service.impl;

import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.dtsp.monitor.base.file.service.ICompoundImgService;
import com.dtsp.monitor.base.file.service.IUploadImgService;
import com.dtsp.monitor.base.file.utils.HttpFormUtil;
import com.dtsp.monitor.base.file.utils.img.ImageUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

/**
 * 上传到微信卡券
 */
@Slf4j
@Service
public class UploadImgToWxServiceImpl implements IUploadImgService, ICompoundImgService {

    private static String [] IMG_TYPE = {"png","jpg"};

    @Value("${file.path}")
    private String fileUploadPath;

    @Override
    public String getImgDestPath(String schoolcode, String type, String imgType) {
        String imgFilePath=File.separator+ type +File.separator+schoolcode+File.separator+ imgType +File.separator;
        return imgFilePath;
    }

    @Override
    public String sendImageToCloud(String filePath, String token) throws Exception{
        //上传临时图片素材
        String uploadurl = "https://api.weixin.qq.com/cgi-bin/media/uploadimg?access_token=ACCESS_TOKEN";
        uploadurl = uploadurl.replace("ACCESS_TOKEN",token);
        Map<String,String> map = new HashMap<>(16);
        map.put("imgname", filePath);
        log.info("上传图片素材-->"+filePath);
        log.info("上传图片服务器-->"+uploadurl);
        String result = HttpFormUtil.formUpload(uploadurl,null,map);
        log.info("返回报文:{}",result);
        JSONObject resultJson = JSONObject.parseObject(result);
        if(null != resultJson.get("errcode")){
            log.info("上传失败："+resultJson.toJSONString());
            throw new Exception("上传文件失败，错误信息："+resultJson.getString("errmsg"));
        }
        log.info("上传卡片背景图片：{}",resultJson.getString("url"));
        return resultJson.getString("url");
    }

    @Override
    public String comPoundImg(String backgroundUrl, String logoUrl, String[] custindo) throws Exception{

        String bigFilename = fileUploadPath + File.separator +  backgroundUrl;
        //String smallPath = filePath+ "/dcode/"+schoolcode+"/"+idno + ".png";
        if(StrUtil.isNotBlank(logoUrl)){
            logoUrl = logoUrl.split("\\?")[0];
        }
        String smallPath = fileUploadPath + File.separator + logoUrl;
        log.info("背景图地址：{}",bigFilename);
        log.info("头像地址：{}",smallPath);
        isFileExists(bigFilename);    //判断背景图和个人头像是否存在
        File f = new File(smallPath);
        String outFilePath = f.getParent() + File.separator +"card"+ File.separator +f.getName()+".jpg";
        String imgpath = ImageUtil.overlapImage(bigFilename,smallPath,outFilePath,custindo,true);
        return imgpath;
    }

    /**
     * 判断文件是否存在
     * @param filePath
     * @throws Exception
     */
    private void isFileExists(String ... filePath) throws Exception{
        for (String path : filePath){
            File file = new File(path);
            if(!file.exists()){
                log.info("相关图片文件不存在："+path);
                throw new Exception("相关图片文件不存在");
            }
        }
    }

    /**
     *   获取头像路径
     * @param path  目录
     * @param name  文件名称
     * @param types 文件可能的类型后缀
     * @throws Exception
     */
    private String getPhotoPath(String path,String name, String [] types) throws Exception{
        for (String t : types){
            String des = path + name + "."+t;
            File file = new File(des);
            if(file.exists()){
                return des;
            }
        }
        return path + name + ".png";
    }
}
