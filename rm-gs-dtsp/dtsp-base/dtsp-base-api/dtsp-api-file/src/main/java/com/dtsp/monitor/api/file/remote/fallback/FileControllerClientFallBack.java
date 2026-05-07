package com.dtsp.monitor.api.file.remote.fallback;

import com.dtsp.monitor.api.file.remote.FileControllerClient;
import com.dtsp.monitor.base.common.utils.ResultUtil;
import com.dtsp.monitor.base.common.vo.Result;
import com.dtsp.monitor.data.entity.response.OssFile;
import feign.hystrix.FallbackFactory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * @Description: TODO
 * @Author: mlx
 * @Date: 2023/3/15 16:38
 */
@Slf4j
@Component
public class FileControllerClientFallBack implements FallbackFactory<FileControllerClient> {

    @Override
    public FileControllerClient create(Throwable cause) {
        log.error(cause.getMessage());
        return new FileControllerClient() {
            @Override
            public Result<List> upload(MultipartFile file,String updateName
                    ,String fileOfName,int flag) {
                return ResultUtil.error("服务繁忙，请稍后再试");
            }

            @Override
            public Result<OssFile> uploadOSS(MultipartFile file) {
                return ResultUtil.error("服务繁忙，请稍后再试");
            }

            @Override
            public Result getUploadPath() {
                return ResultUtil.error("服务繁忙，请稍后再试");
            }
        };
    }
}
