package top.rangming.nrv.module.system.api.tenant;

import top.rangming.nrv.framework.common.pojo.CommonResult;
import top.rangming.nrv.framework.common.util.object.BeanUtils;
import top.rangming.nrv.module.system.api.tenant.dto.TenantRespDTO;
import top.rangming.nrv.module.system.controller.admin.tenant.vo.tenant.TenantRespVO;
import top.rangming.nrv.module.system.dal.dataobject.tenant.TenantDO;
import top.rangming.nrv.module.system.service.tenant.TenantService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.List;

import static top.rangming.nrv.framework.common.pojo.CommonResult.success;
@Slf4j
@RestController // 提供 RESTful API 接口，给 Feign 调用
@Validated
public class Tenant1Apiimpl implements Tenant1Api{
    @Resource
    private TenantService tenantService;
    @Override
    public CommonResult<TenantRespDTO> getTenant(Long id) {
        System.out.println("system模块Tennant1Apiimpl入参id执行！！！");
        TenantDO tenant = tenantService.getTenant(id);

        // 手动转换 DO 到 DTO
        TenantRespDTO dto = new TenantRespDTO();
        dto.setId(tenant.getId());
        dto.setName(tenant.getName());
        dto.setContactName(tenant.getContactName());
        dto.setContactUserId(tenant.getContactUserId());
        dto.setCreateTime(tenant.getCreateTime());
        System.out.println("system模块Tennant1Apiimpl返回数据dto"+dto);
        log.info("system模块Tennant1Apiimpl返回数据dto"+dto);
        return success(dto);

    }


    @Override
    public CommonResult<List<TenantRespDTO>> getTenantList(Collection<Long> ids) {
        return null;
    }

    @Override
    public CommonResult<List<TenantRespDTO>> getTenantListAll() {
        return null;
    }

    @Override
    public CommonResult<List<TenantRespDTO>> getTenantListByStatus(Integer status) {
        return null;
    }

    @Override
    public CommonResult<Boolean> validateTenant(Long id) {
        return null;
    }

    @Override
    public CommonResult<Boolean> validateTenantList(Collection<Long> ids) {
        return null;
    }



}
