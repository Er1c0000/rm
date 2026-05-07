package top.rangming.dt.module.dt.controller.admin.student.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import javax.validation.constraints.NotNull;

/**
 * 加密请求参数VO（仅包含加密的业务数据）
 */
@Data
public class EncryptedJpRequestVO {

    @Schema(description = "SM4加密后的业务数据（十六进制字符串）",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "E1F2A3B4C5D6E7F8A9B0C1D2E3F4A5B6...")
    @NotNull(message = "encryptedData不能为空")
    private String encryptedData; // 仅包含加密的业务参数（JpStatusNotificationReqVO的JSON）
}
