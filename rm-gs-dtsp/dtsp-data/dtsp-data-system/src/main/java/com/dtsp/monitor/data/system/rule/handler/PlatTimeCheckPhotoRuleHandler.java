package com.dtsp.monitor.data.system.rule.handler;

import cn.hutool.core.lang.UUID;
import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSONObject;
import com.dtsp.monitor.api.face.remote.FaceControllerClient;
import com.dtsp.monitor.base.common.vo.Result;
import com.dtsp.monitor.data.entity.response.FaceSimilarity;
import com.dtsp.monitor.data.system.pub.domain.DtFile;
import com.dtsp.monitor.data.system.pub.domain.DtPlatConfigTimeChecks;
import com.dtsp.monitor.data.system.pub.domain.DtTeachRecorddtl;
import com.dtsp.monitor.data.system.pub.service.IDtFileService;
import com.dtsp.monitor.data.system.rule.PlatTimeCheckRule;
import com.dtsp.monitor.data.system.rule.result.PlatTimeCheckRuleResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.util.Objects;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/10/27 下午4:06
 * @Version 1.0
 */
@Slf4j
@Service
public class PlatTimeCheckPhotoRuleHandler implements PlatTimeCheckRule {
    @Autowired
    private IDtFileService fileService;

    @Resource
    private FaceControllerClient faceControllerClient;

    @Override
    public PlatTimeCheckRuleResult checkTimeRule(DtTeachRecorddtl dtl, DtPlatConfigTimeChecks platConfigTimeChecks) {
        if (Objects.nonNull(platConfigTimeChecks) && "1".equals(platConfigTimeChecks.getConfigValue())) {
            DtFile loginInFile = fileService.selectDtFileByFilId(Long.parseLong(dtl.getPhoto1()));
            DtFile loginOutFile = fileService.selectDtFileByFilId(Long.parseLong(dtl.getPhoto3()));
            if (Objects.nonNull(loginInFile) && Objects.nonNull(loginOutFile)) {
                byte[] loginInMultipartFile = HttpUtil.downloadBytes(loginInFile.getUrl());
                byte[] loginOutFileMultipartFile = HttpUtil.downloadBytes(loginOutFile.getUrl());
                String sourceImageFileName = "sourceImageFile_" + UUID.randomUUID().toString() + ".jpg";
                String targetImageFileName = "targetImageFile_" + UUID.randomUUID().toString() + ".jpg";
                MultipartFile sourceImageFile = new MockMultipartFile(sourceImageFileName, sourceImageFileName, "image/jpg", loginInMultipartFile);
                MultipartFile targetImageFile = new MockMultipartFile(targetImageFileName, targetImageFileName, "image/jpg", loginOutFileMultipartFile);
                Result<FaceSimilarity> result = faceControllerClient.faceVerify(sourceImageFile, targetImageFile);
                log.info("人脸识别结果：result={}", JSONObject.toJSONString(result));
                if ("0".equals(result.getErrorcode())) {
                    FaceSimilarity faceSimilarity = result.getResult();
                    if (faceSimilarity.getIsSimilar()) {

                        return PlatTimeCheckRuleResult.ok();

                    } else {
                        return PlatTimeCheckRuleResult.fail("人脸比对不匹配");
                    }
                } else {
                    log.error("人脸比对出错：{}", result.getMessage());
                    return PlatTimeCheckRuleResult.fail("人脸比对出错：" + result.getMessage());
                }
            } else {
                return PlatTimeCheckRuleResult.fail("人脸照片不存在");
            }
        }
        return PlatTimeCheckRuleResult.ok();
    }

    @Override
    public String getRuleName() {
        return "is_photo_check";
    }
}
