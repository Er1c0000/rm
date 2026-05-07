package top.rangming.nrv.module.system.api.customcategory.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;



/**
 * <p>
 * 用户实体对应表 user
 * </p>
 *
 * @author hubin
 * @since 2018-08-11
 */
@Schema(description = "RPC 服务 - 数据标识符 Response DTO")
@Data
@Accessors(chain = true)
public class Customcategoryvalue { // 实现序列化接口确保网络传输兼容性[12](@ref)

    @Schema(description = "唯一主键 ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long id;

    @Schema(description = "关联业务表的数据记录id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long dataId;

    @Schema(description = "自定义分类 ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long customcategoryId;

    @Schema(description = "自定义分类值 ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "0")
    private Long valueId;
}
