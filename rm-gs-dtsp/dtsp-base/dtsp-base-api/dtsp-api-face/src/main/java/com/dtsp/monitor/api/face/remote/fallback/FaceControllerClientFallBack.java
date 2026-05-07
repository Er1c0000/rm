package com.dtsp.monitor.api.face.remote.fallback;


import com.dtsp.monitor.api.face.remote.FaceControllerClient;
import com.dtsp.monitor.base.common.utils.ResultUtil;
import com.dtsp.monitor.base.common.vo.Result;
import com.dtsp.monitor.data.entity.response.FaceSimilarity;
import feign.hystrix.FallbackFactory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;

/**
 * @Description: TODO
 * @Author: mlx
 * @Date: 2023/3/15 16:38
 */
@Slf4j
@Component
public class FaceControllerClientFallBack implements FallbackFactory<FaceControllerClient> {

    @Override
    public FaceControllerClient create(Throwable cause) {
        log.error(cause.getMessage());
        return new FaceControllerClient() {
            @Override
            public Result<FaceSimilarity> faceVerify(MultipartFile sourceImage, MultipartFile targetImage) {
                return ResultUtil.error("服务繁忙，请稍后再试");
            }

            @Override
            public Result<FaceSimilarity> faceSimilarity(File sourceImage, File targetImage) {
                return ResultUtil.error("服务繁忙，请稍后再试");
            }

            @Override
            public Result<FaceSimilarity> faceCompare(byte[] sourceImage, byte[] targetImage) {
                return ResultUtil.error("服务繁忙，请稍后再试");
            }
        };
    }
}
