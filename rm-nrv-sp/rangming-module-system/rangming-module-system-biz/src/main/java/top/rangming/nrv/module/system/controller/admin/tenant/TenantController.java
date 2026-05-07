package top.rangming.nrv.module.system.controller.admin.tenant;

import top.rangming.nrv.framework.apilog.core.annotation.ApiAccessLog;
import top.rangming.nrv.framework.common.enums.CommonStatusEnum;
import top.rangming.nrv.framework.common.pojo.CommonResult;
import top.rangming.nrv.framework.common.pojo.PageParam;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.util.object.BeanUtils;
import top.rangming.nrv.framework.excel.core.util.ExcelUtils;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;
import top.rangming.nrv.module.system.controller.admin.permission.vo.menu.MenuRespVO;
import top.rangming.nrv.module.system.controller.admin.permission.vo.menu.MenuSimpleRespVO;
import top.rangming.nrv.module.system.controller.admin.permission.vo.menu.MenuVersionSimpleRespVO;
import top.rangming.nrv.module.system.controller.admin.tenant.vo.tenant.TenantPageReqVO;
import top.rangming.nrv.module.system.controller.admin.tenant.vo.tenant.TenantRespVO;
import top.rangming.nrv.module.system.controller.admin.tenant.vo.tenant.TenantSaveReqVO;
import top.rangming.nrv.module.system.dal.dataobject.permission.MenuDO;
import top.rangming.nrv.module.system.dal.dataobject.permission.SystemTenantMenu;
import top.rangming.nrv.module.system.dal.dataobject.tenant.TenantDO;
import top.rangming.nrv.module.system.service.permission.MenuVersionService;
import top.rangming.nrv.module.system.service.tenant.TenantMenuService;
import top.rangming.nrv.module.system.service.tenant.TenantMenuServiceImpl;
import top.rangming.nrv.module.system.service.tenant.TenantService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import static top.rangming.nrv.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static top.rangming.nrv.framework.common.pojo.CommonResult.success;
import static top.rangming.nrv.framework.common.util.collection.CollectionUtils.convertList;

@Tag(name = "管理后台 - 租户")
@RestController
@RequestMapping("/system/tenant")
public class TenantController {

    @Resource
    private TenantService tenantService;
    @Resource
    private TenantMenuService tenantMenuService;
    @Resource
    private MenuVersionService menuVersionService;

    @GetMapping("/get-id-by-name")
    @PermitAll
    @TenantIgnore
    @Operation(summary = "使用租户名，获得租户编号", description = "登录界面，根据用户的租户名，获得租户编号")
    @Parameter(name = "name", description = "租户名", required = true, example = "1024")
    public CommonResult<Long> getTenantIdByName(@RequestParam("name") String name) {
        TenantDO tenant = tenantService.getTenantByName(name);
        return success(tenant != null ? tenant.getId() : null);
    }

    @GetMapping({ "simple-list" })
    @PermitAll
    @TenantIgnore
    @Operation(summary = "获取租户精简信息列表", description = "只包含被开启的租户，用于【首页】功能的选择租户选项")
    public CommonResult<List<TenantRespVO>> getTenantSimpleList() {
        List<TenantDO> list = tenantService.getTenantListByStatus(CommonStatusEnum.ENABLE.getStatus());
        return success(convertList(list, tenantDO ->
                new TenantRespVO().setId(tenantDO.getId()).setName(tenantDO.getName())));
    }

    @GetMapping("/get-by-website")
    @PermitAll
    @TenantIgnore
    @Operation(summary = "使用域名，获得租户信息", description = "登录界面，根据用户的域名，获得租户信息")
    @Parameter(name = "website", description = "域名", required = true, example = "www.iocoder.cn")
    public CommonResult<TenantRespVO> getTenantByWebsite(@RequestParam("website") String website) {
        TenantDO tenant = tenantService.getTenantByWebsite(website);
        if (tenant == null || CommonStatusEnum.isDisable(tenant.getStatus())) {
            return success(null);
        }
        return success(new TenantRespVO().setId(tenant.getId()).setName(tenant.getName()));
    }

    @PostMapping("/create")
    @Operation(summary = "创建租户")
    @PreAuthorize("@ss.hasPermission('system:tenant:create')")
    public CommonResult<Long> createTenant(@Valid @RequestBody TenantSaveReqVO createReqVO) {
        return success(tenantService.createTenant(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新租户")
    @PreAuthorize("@ss.hasPermission('system:tenant:update')")
    public CommonResult<Boolean> updateTenant(@Valid @RequestBody TenantSaveReqVO updateReqVO) {
        tenantService.updateTenant(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除租户")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:tenant:delete')")
    public CommonResult<Boolean> deleteTenant(@RequestParam("id") Long id) {
        tenantService.deleteTenant(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得租户")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:tenant:query')")
    public CommonResult<TenantRespVO> getTenant(@RequestParam("id") Long id) {
        TenantDO tenant = tenantService.getTenant(id);
        return success(BeanUtils.toBean(tenant, TenantRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得租户分页")
    @PreAuthorize("@ss.hasPermission('system:tenant:query')")
    public CommonResult<PageResult<TenantRespVO>> getTenantPage(@Valid TenantPageReqVO pageVO) {
        PageResult<TenantDO> pageResult = tenantService.getTenantPage(pageVO);
        return success(BeanUtils.toBean(pageResult, TenantRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出租户 Excel")
    @PreAuthorize("@ss.hasPermission('system:tenant:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportTenantExcel(@Valid TenantPageReqVO exportReqVO, HttpServletResponse response) throws IOException {
        exportReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<TenantDO> list = tenantService.getTenantPage(exportReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "租户.xls", "数据", TenantRespVO.class,
                BeanUtils.toBean(list, TenantRespVO.class));
    }

    @GetMapping("/get-tenantMenu")
    @Operation(summary = "获得租户菜单列表")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:tenant:query')")
    public CommonResult<List<MenuRespVO>> getSimpleTenantMenu(@RequestParam("tenantId") Long tenantId) {
        List<MenuDO> list = tenantMenuService.getByTenantId(tenantId);
        list.sort(Comparator.comparing(MenuDO::getSort));
        return success(BeanUtils.toBean(list, MenuRespVO.class));
    }

    @PutMapping("/update-tenantMenu")
    @Operation(summary = "更新租户菜单")
    @PreAuthorize("@ss.hasPermission('system:tenant:update')")
    public CommonResult<Boolean> updateTenantMenu(@RequestParam("tenantId") Long tenantId,
                                                  @RequestParam(value = "versionName", defaultValue = "default") String versionName,
                                                  @Valid @RequestBody List<MenuDO> menuVOs) {
        List<SystemTenantMenu> systemTenantMenus = menuVOs.stream().map(menuDO -> {
            SystemTenantMenu systemTenantMenu = tenantMenuService.convertToTenantMenu(menuDO);
            systemTenantMenu.setTenantId(tenantId);
            return systemTenantMenu;
        }).collect(Collectors.toList());
        tenantMenuService.updateBatch(systemTenantMenus);
        menuVersionService.saveMenuVersion(versionName, tenantId);
        return success(true);
    }

    @GetMapping("/get-menuVersionList")
    @Operation(summary = "获得租户菜单版本")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:tenant:query')")
    public CommonResult<List<MenuVersionSimpleRespVO>> getSimpleTenantMenuVersioList(@RequestParam("tenantId") Long tenantId) {
        List<MenuVersionSimpleRespVO> menuVersionSimpleRespVOS = menuVersionService.selectListByTenantId(tenantId);
        return success(menuVersionSimpleRespVOS);
    }

    @GetMapping("/get-menuVersion")
    @Operation(summary = "获得指定版本的菜单")
    @PreAuthorize("@ss.hasPermission('system:tenant:query')")
    public CommonResult<List<MenuDO>> getTenantMenuVersion(@RequestParam("versionId") Long versionId) {
        List<MenuDO> menuDOS = menuVersionService.selectMenuByVersion(versionId);
        return success(menuDOS);
    }

    @PutMapping("/rollback-menuVersion")
    @Operation(summary = "回滚指定版本的菜单")
    @PreAuthorize("@ss.hasPermission('system:tenant:query')")
    public CommonResult rollbackMenuVersion(@RequestParam("versionId") Long versionId) {
        menuVersionService.rollbackMenuByVersion(versionId);
        return CommonResult.success(null);
    }
}
