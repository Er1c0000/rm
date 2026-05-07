package top.rangming.dt.module.dt.service.DrivingImage;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.IoUtil;
import cn.hutool.core.util.StrUtil;
import top.rangming.dt.framework.common.exception.ServiceException;
import top.rangming.dt.framework.common.pojo.CommonResult;

import top.rangming.dt.module.dt.controller.admin.ImageBatchUpload.BatchUploadResultVO;
import top.rangming.dt.module.dt.dal.dataobject.ImageBatchUpload.ImageBatchUploadDTO;
import top.rangming.dt.module.dt.dal.dataobject.regions.RegionsDO;
import top.rangming.dt.module.dt.dal.mysql.car.CarMapper;
import top.rangming.dt.module.dt.dal.mysql.coach.CoachMapper;
import top.rangming.dt.module.dt.dal.mysql.regions.RegionsMapper;
import top.rangming.dt.module.dt.dal.mysql.school.SchoolMapper;
import top.rangming.dt.module.infra.api.file.FileApi;
import top.rangming.dt.module.infra.api.file.dto.FileCreateReqDTO;
import com.alibaba.fastjson.JSON;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class DrivingImageServiceImpl implements DrivingImageService {

    private final FileApi fileApi;
    private final SchoolMapper schoolMapper;
    private final CoachMapper coachMapper;
    private final CarMapper carMapper;
    private final RegionsMapper regionMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public BatchUploadResultVO batchUpload(ImageBatchUploadDTO dto) throws Exception {
        BatchUploadResultVO result = new BatchUploadResultVO();

        // 1. 通过驾校名称查询creditcode（核心关联字段）
        String creditcode = schoolMapper.selectCreditCodeByName(dto.getSchoolName());
        if (StrUtil.isEmpty(creditcode)) {
            throw new Exception("驾校不存在或未配置creditcode：" + dto.getSchoolName());
        }

        // 2. 遍历文件处理
        for (MultipartFile file : dto.getFiles()) {
            String filename = StrUtil.emptyToDefault(file.getOriginalFilename(), "unknown-file");
            try {
                // 3. 文件校验
                validateFile(file);

                // 4. 生成存储目录
                String directory = getStorageDirectory(dto.getImageType(), dto.getSchoolName());

                // 5. 调用infra上传
                String fileUrl = uploadToInfra(file, directory);
                if (StrUtil.isEmpty(fileUrl)) {
                    result.getFailFilenames().add(filename + "（infra返回空URL）");
                    continue;
                }

                // 6. 生成唯一标识并校验业务关联
                String uniqueKey = getUniqueKey(dto.getImageType(), filename, creditcode);
                if (!checkBusinessRelation(dto.getImageType(), uniqueKey)) {
                    result.getFailFilenames().add(filename + "（未找到关联业务记录）");
                    continue;
                }

                // 7. 更新数据库
                updateDtDatabase(dto.getImageType(), uniqueKey, fileUrl);
                result.getSuccessUrls().add(fileUrl);

            } catch (ServiceException e) {
                result.getFailFilenames().add(filename + "（业务错误：" + e.getMessage() + "）");
                log.warn("文件处理失败（{}）：{}", filename, e.getMessage());
            } catch (Exception e) {
                result.getFailFilenames().add(filename + "（系统错误：" + e.getMessage() + "）");
                log.error("文件处理异常（{}）", filename, e);
            }
        }


        // 新增日志：汇总处理结果
        log.info("批次上传完成：成功{}个文件，失败{}个文件（驾校：{}，类型：{}）",
                result.getSuccessUrls().size(),
                result.getFailFilenames().size(),
                dto.getSchoolName(),
                dto.getImageType());
        return result;
    }

    /** 校验文件合法性 */
    private void validateFile(MultipartFile file) {
        // 新增：校验文件内容是否为空
        if (file.isEmpty()) {
            try {
                throw new Exception("文件内容不能为空");
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        if (file.getSize() > 10 * 1024 * 1024) {
            try {
                throw new Exception("文件过大，最大支持10MB");
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        String contentType = file.getContentType();
        if (contentType == null || !contentType.startsWith("image/")) {
            try {
                throw new Exception("仅支持图片类型文件（jpg/png）");
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    /** 生成infra存储目录 */
    private String getStorageDirectory(String imageType, String schoolName) {
        return String.format("driving-images/%s/%s",
                schoolName.replace("/", "-"), // 防止目录注入
                imageType);
    }

    /** 调用infra上传文件 */
    private String uploadToInfra(MultipartFile file, String directory) throws Exception {
        FileCreateReqDTO uploadReq = new FileCreateReqDTO()
                .setContent(IoUtil.readBytes(file.getInputStream()))
                .setName(file.getOriginalFilename())
                .setDirectory(directory)
                .setType(file.getContentType());

        CommonResult<String> uploadResult = fileApi.createFile(uploadReq);
        String url = uploadResult.getData();
        log.info("文件上传成功，返回URL: {}", url); // 新增日志
        uploadResult.checkError();
        return uploadResult.getData();
    }

    /** 生成基于creditcode的唯一业务标识 */
    private String getUniqueKey(String imageType, String filename, String creditcode) {
        String nameWithoutExt = FileUtil.mainName(filename);
        if ("coach".equals(imageType)) {
            return creditcode + "_" + nameWithoutExt; // creditcode_教练姓名
        } else if ("car".equals(imageType)) {
            String uniqueKey = creditcode + "_" + nameWithoutExt;
            // 新增日志：打印文件名提取的车牌号和生成的唯一标识
            log.info("生成车辆唯一标识：文件名={}, 提取的车牌号={}, uniqueKey={}",
                    filename, nameWithoutExt, uniqueKey);
            return uniqueKey;
        } else { // region
            return creditcode; // 直接使用creditcode（场地一对一）
        }
    }

    /** 校验业务记录是否存在 */
    private boolean checkBusinessRelation(String imageType, String uniqueKey) {
        String[] parts = uniqueKey.split("_", 2);
        String creditcode = parts[0];
        String target = parts.length > 1 ? parts[1] : ""; // 车牌号/教练姓名

        if ("coach".equals(imageType)) {
            //打印日志：打印查询条件和匹配结果

            int count=coachMapper.countByCreditCodeAndName(creditcode, parts[1]);
            log.info("校验教练是否存在：creditcode={}, 教练姓名={}, 匹配到的记录数={}",creditcode, target,count);
            return count > 0;
        } else if ("car".equals(imageType)) {

//            int testCount = carMapper.countByCreditCodeAndLicensePlate(
//                    "9137140077841823X9", "鲁NF958学");
//            log.info("硬编码参数测试结果: {}", testCount);
//
//            int directCount = carMapper.countByCreditCodeAndLicensePlate(creditcode, "鲁NF958学");
//            log.info("直接查询验证结果: {}", directCount);
            // 新增日志：打印查询条件和计数结果
            int count = carMapper.countByCreditCodeAndLicensePlate(creditcode, target);
            log.info("校验车辆是否存在：creditcode={}, 车牌号={}, 匹配到的记录数={}",
                    creditcode, target, count);
            return count > 0;
        } else { // region
            return regionMapper.countByCreditCode(creditcode) > 0;
        }
    }

    /** 更新数据库记录 */
    private void updateDtDatabase(String imageType, String uniqueKey, String fileUrl) {
        String[] parts = uniqueKey.split("_", 2);
        String creditcode = parts[0];
        String target = parts.length > 1 ? parts[1] : "";
        if ("coach".equals(imageType)) {
            coachMapper.updatePhotoByCreditCodeAndName(creditcode, parts[1], fileUrl);
        } else if ("car".equals(imageType)) {
            // 新增日志：打印更新条件
            log.info("准备更新车辆图片：creditcode={}, 车牌号={}, URL={}",
                    creditcode, target, fileUrl);
            // 执行更新并获取影响行数
            int rows = carMapper.updatePhotoByCreditCodeAndLicensePlate(creditcode, target, fileUrl);
            // 新增日志：打印更新结果
            log.info("车辆图片更新完成：影响行数={}（creditcode={}, 车牌号={}）",
                    rows, creditcode, target);

        }else if("region".equals(imageType)) {
            RegionsDO region = regionMapper.selectByCreditCode(creditcode);
            List<String> photos = JSON.parseArray(region.getAlbum(), String.class);
            if (photos == null) {
                photos = new ArrayList<>();
            }
            photos.add(fileUrl);
            regionMapper.updatePhotosByCreditCode(creditcode, JSON.toJSONString(photos));
        }
    }
}
