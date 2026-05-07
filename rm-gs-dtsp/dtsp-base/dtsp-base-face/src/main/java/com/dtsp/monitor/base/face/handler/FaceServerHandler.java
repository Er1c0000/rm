package com.dtsp.monitor.base.face.handler;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.dtsp.monitor.base.common.utils.file.FileUtils;
import com.dtsp.monitor.base.face.config.FaceConfig;
import com.dtsp.monitor.base.face.constant.FaceConstant;
import com.dtsp.monitor.base.face.response.FaceResult;
import com.dtsp.monitor.data.entity.response.FaceSimilarity;
import com.dtsp.monitor.data.system.pub.domain.SysConfig;
import com.dtsp.monitor.data.system.pub.mapper.SysConfigMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/7/15 上午9:18
 * @Version 1.0
 */
@Slf4j
@Component
public class FaceServerHandler {


    @Autowired
    private FaceConfig faceConfig;
    @Autowired
    private SysConfigMapper configMapper;



    public FaceSimilarity faceVerification(MultipartFile sourceImage, MultipartFile targetImage){
        FaceSimilarity similarity = new FaceSimilarity();
        similarity.setIsSimilar(false);
        similarity.setSimilarity(0.00);
        try {
            return faceVerification(FileUtils.toFile(sourceImage), FileUtils.toFile(targetImage));
        } catch (IOException e){
            log.error("人脸比对失败", e);
        }
        return similarity;
    }

    public FaceSimilarity faceVerification(File sourceImage, File targetImage){
        FaceSimilarity similarity = new FaceSimilarity();
        similarity.setIsSimilar(false);
        similarity.setSimilarity(0.00);
        String url = faceConfig.getEndpoint() + "/verification/verify";
        String result = HttpUtil.createPost(url)
                .timeout(30 * 1000)
                .header("Content-Type", "multipart/form-data")
                .header("x-api-key", faceConfig.getSecretKey())
                .form("source_image", sourceImage)
                .form("target_image", targetImage)
                .execute().body();
        log.info("face-verify: {}", result);
        if(ObjectUtil.isEmpty(result)){
            return similarity;
        }
        JSONObject json = JSONUtil.parseObj(result);
        if(ObjectUtil.isEmpty(json.get("result"))){
            return similarity;
        }
        JSONArray faceResultArray = JSONUtil.parseArray(json.get("result"));
        FaceResult faceResult = JSONUtil.toBean(JSONUtil.toJsonStr(faceResultArray.get(0)), FaceResult.class);
        List<FaceResult.FaceMatches> faceMatchesList = faceResult.getFace_matches();
        if(faceMatchesList.size() > 0){
            FaceResult.FaceMatches faceMatches = faceMatchesList.get(0);
            Double similar = faceMatches.getSimilarity();
            similarity.setSimilarity(similar);
            SysConfig config = this.configMapper.checkConfigKeyUnique(FaceConstant.FACE_SIMILARITY_KEY);
            if(ObjectUtil.isNotEmpty(config)) {
                double similarVal = Double.valueOf(config.getConfigValue());
                if(similar >= similarVal){
                    similarity.setIsSimilar(true);
                }
            }
        }
        return similarity;
    }

    public static void main(String[] args) {

        //人脸识别
        //faceRecognition();
        //人脸校验
        //faceVerification();
    }

    private static void faceRecognition(){
        String url = "http://27.128.175.127:6570/api/v1/recognition/recognize?face_plugins=landmarks, gender, age, pose";
        String upResult = HttpUtil.createPost(url)
                .timeout(30 * 1000)
                .header("Content-Type", "multipart/form-data")
                .header("x-api-key", "428d1f25-9396-45a5-ac6b-5fa609668280")
                .form("file", new File("D:\\mlx.jpg"))
                .execute().body();
        System.out.println(upResult);
    }



}
