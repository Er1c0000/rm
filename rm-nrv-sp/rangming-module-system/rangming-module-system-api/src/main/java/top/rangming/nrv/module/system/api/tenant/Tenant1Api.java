package top.rangming.nrv.module.system.api.tenant;

import top.rangming.nrv.framework.common.pojo.CommonResult;
import top.rangming.nrv.framework.common.util.collection.CollectionUtils;
import top.rangming.nrv.module.system.api.tenant.dto.TenantRespDTO;
import top.rangming.nrv.module.system.enums.ApiConstants;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@FeignClient(name = ApiConstants.NAME)
@Tag(name = "RPC 服务 - 租户管理")
public interface Tenant1Api {

    String PREFIX = ApiConstants.PREFIX + "/tenant";

    @GetMapping("/admin-api/system/tenant1/get")
    @Operation(summary = "通过租户 ID 查询租户")
    @Parameter(name = "id", description = "租户编号", example = "1", required = true)
    CommonResult<TenantRespDTO> getTenant(@RequestParam("id") Long id);

    @GetMapping(PREFIX + "/list")
    @Operation(summary = "通过租户 ID 查询租户列表")
    @Parameter(name = "ids", description = "租户编号数组", example = "1,2", required = true)
    CommonResult<List<TenantRespDTO>> getTenantList(@RequestParam("ids") Collection<Long> ids);

    @GetMapping(PREFIX + "/list-all")
    @Operation(summary = "获取所有租户列表")
    CommonResult<List<TenantRespDTO>> getTenantListAll();

    @GetMapping(PREFIX + "/list-by-status")
    @Operation(summary = "通过状态查询租户列表")
    @Parameter(name = "status", description = "租户状态", example = "1", required = true)
    CommonResult<List<TenantRespDTO>> getTenantListByStatus(@RequestParam("status") Integer status);

    @GetMapping(PREFIX + "/validate")
    @Operation(summary = "校验租户是否有效")
    @Parameter(name = "id", description = "租户编号", example = "1", required = true)
    CommonResult<Boolean> validateTenant(@RequestParam("id") Long id);

    /**
     * 获得租户 Map
     *
     * @param ids 租户编号数组
     * @return 租户 Map
     */
    default Map<Long, TenantRespDTO> getTenantMap(Collection<Long> ids) {
        List<TenantRespDTO> tenants = getTenantList(ids).getCheckedData();
        return CollectionUtils.convertMap(tenants, TenantRespDTO::getId);
    }

    /**
     * 校验租户是否有效
     *
     * @param id 租户编号
     */
    default void validateTenantExists(Long id) {
        validateTenantList(Collections.singleton(id));
    }

    @GetMapping(PREFIX + "/validate-list")
    @Operation(summary = "校验租户列表是否有效")
    @Parameter(name = "ids", description = "租户编号数组", example = "1,2", required = true)
    CommonResult<Boolean> validateTenantList(@RequestParam("ids") Collection<Long> ids);



}
