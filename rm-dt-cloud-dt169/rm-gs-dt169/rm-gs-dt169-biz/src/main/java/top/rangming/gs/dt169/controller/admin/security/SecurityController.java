package top.rangming.gs.dt169.controller.admin.security;

import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import javax.validation.*;
import javax.servlet.http.*;
import java.util.*;
import java.io.IOException;

import top.rangming.gs.framework.common.pojo.PageParam;
import top.rangming.gs.framework.common.pojo.PageResult;
import top.rangming.gs.framework.common.pojo.CommonResult;
import top.rangming.gs.framework.common.util.object.BeanUtils;

import static top.rangming.gs.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static top.rangming.gs.framework.common.pojo.CommonResult.success;

import top.rangming.gs.framework.excel.core.util.ExcelUtils;

import top.rangming.gs.framework.apilog.core.annotation.ApiAccessLog;

import top.rangming.gs.dt169.controller.admin.security.vo.SecurityPageReqVO;
import top.rangming.gs.dt169.controller.admin.security.vo.SecurityRespVO;
import top.rangming.gs.dt169.controller.admin.security.vo.SecuritySaveReqVO;
import top.rangming.gs.dt169.dal.dataobject.security.SecurityDO;
import top.rangming.gs.dt169.service.security.SecurityService;

@Tag(name = "管理后台 - 安全员")
@RestController
@RequestMapping("/dt169/security")
@Validated
public class SecurityController {

    @Resource
    private SecurityService securityService;

    @PostMapping("/create")
    @Operation(summary = "创建安全员")
    @PreAuthorize("@ss.hasPermission('dt:security:create')")
    public CommonResult<Integer> createSecurity(@Valid @RequestBody SecuritySaveReqVO createReqVO) {
        return success(securityService.createSecurity(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新安全员")
    @PreAuthorize("@ss.hasPermission('dt:security:update')")
    public CommonResult<Boolean> updateSecurity(@Valid @RequestBody SecuritySaveReqVO updateReqVO) {
        securityService.updateSecurity(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除安全员")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('dt:security:delete')")
    public CommonResult<Boolean> deleteSecurity(@RequestParam("id") Integer id) {
        securityService.deleteSecurity(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得安全员")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('dt:security:query')")
    public CommonResult<SecurityRespVO> getSecurity(@RequestParam("id") Integer id) {
        SecurityDO security = securityService.getSecurity(id);
        return success(BeanUtils.toBean(security, SecurityRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得安全员分页")
    @PreAuthorize("@ss.hasPermission('dt:security:query')")
    public CommonResult<PageResult<SecurityRespVO>> getSecurityPage(@Valid SecurityPageReqVO pageReqVO) {
        PageResult<SecurityDO> pageResult = securityService.getSecurityPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SecurityRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出安全员 Excel")
    @PreAuthorize("@ss.hasPermission('dt:security:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportSecurityExcel(@Valid SecurityPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<SecurityDO> list = securityService.getSecurityPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "安全员.xls", "数据", SecurityRespVO.class,
                        BeanUtils.toBean(list, SecurityRespVO.class));
    }

}