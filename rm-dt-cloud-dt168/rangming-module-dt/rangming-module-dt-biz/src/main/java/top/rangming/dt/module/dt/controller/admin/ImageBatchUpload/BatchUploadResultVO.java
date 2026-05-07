package top.rangming.dt.module.dt.controller.admin.ImageBatchUpload;

import lombok.Data;
import java.util.ArrayList;
import java.util.List;

@Data
public class BatchUploadResultVO {
    /** 上传成功的图片URL列表 */
    private List<String> successUrls = new ArrayList<>();

    /** 上传失败的文件名及原因 */
    private List<String> failFilenames = new ArrayList<>();
}
