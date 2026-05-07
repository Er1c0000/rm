package top.rangming.dt.module.dt.dal.dataobject.ImageBatchUpload;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;
import top.rangming.dt.framework.tenant.core.aop.TenantIgnore;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.List;
@TenantIgnore
@Data
public class ImageBatchUploadDTO {
    /** 驾校名称（关联dt_school.name） */
    @NotNull(message = "驾校名称不能为空")
    private String schoolName;

    /** 图片类型：coach/car/region */
    @NotNull(message = "图片类型不能为空")
    private String imageType;

    /** 批量图片文件 */
    @NotEmpty(message = "至少上传一个文件")
    private List<MultipartFile> files;
}
