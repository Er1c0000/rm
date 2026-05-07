package top.rangming.dt.module.dt.service.DrivingImage;

import top.rangming.dt.module.dt.controller.admin.ImageBatchUpload.BatchUploadResultVO;
import top.rangming.dt.module.dt.dal.dataobject.ImageBatchUpload.ImageBatchUploadDTO;

public interface DrivingImageService {

    /**
     * 批量上传图片并关联到对应业务记录（教练/车辆/场地）
     *
     * @param dto 上传请求参数，包含驾校名称、图片类型、文件列表等
     * @return 上传结果，包含成功URL列表和失败文件信息
     * @throws Exception 处理过程中发生的异常（如文件读取、服务调用失败等）
     */
    BatchUploadResultVO batchUpload(ImageBatchUploadDTO dto) throws Exception;

}
