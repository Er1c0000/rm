package top.rangming.dt.module.dt.controller.admin.ImageBatchUpload;

import top.rangming.dt.framework.common.pojo.CommonResult;

import top.rangming.dt.module.dt.dal.dataobject.ImageBatchUpload.ImageBatchUploadDTO;
import top.rangming.dt.module.dt.service.DrivingImage.DrivingImageService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import java.util.List;

@RestController
@RequestMapping("/dt168/image")
@Validated
@Tag(name = "管理后台 - 驾校图片上传")
public class DrivingImageController {

    @Resource
    private DrivingImageService drivingImageService;

    /**
     * 批量上传驾校图片（教练/车辆/场地）
     * 前端/脚本通过multipart/form-data格式提交
     */
    @PostMapping("/batch-upload")
    @Operation(summary = "批量上传驾校图片")
    @PermitAll
    public CommonResult<BatchUploadResultVO> batchUpload(
            @RequestParam("schoolName") String schoolName, // 驾校名称（关联dt_school表）
            @RequestParam("imageType") String imageType,   // 类型：coach/car/region
            @RequestParam("files") List<MultipartFile> files) throws Exception {

        // 构建DTO并调用服务层
        ImageBatchUploadDTO dto = new ImageBatchUploadDTO();
        dto.setSchoolName(schoolName);
        dto.setImageType(imageType);
        dto.setFiles(files);

        return CommonResult.success(drivingImageService.batchUpload(dto));
    }
}
