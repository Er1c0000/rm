package top.rangming.dt.module.system.controller.admin.menuscheme;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import top.rangming.dt.framework.apilog.core.annotation.ApiAccessLog;
import top.rangming.dt.framework.common.pojo.CommonResult;
import top.rangming.dt.framework.common.pojo.PageParam;
import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.framework.common.util.object.BeanUtils;
import top.rangming.dt.framework.excel.core.util.ExcelUtils;
import top.rangming.dt.module.system.controller.admin.menuscheme.vo.MenuSchemePageReqVO;
import top.rangming.dt.module.system.controller.admin.menuscheme.vo.MenuSchemeRespVO;
import top.rangming.dt.module.system.controller.admin.menuscheme.vo.MenuSchemeSaveReqVO;
import top.rangming.dt.module.system.controller.admin.permission.vo.menu.MenuRespVO;
import top.rangming.dt.module.system.controller.admin.permission.vo.menu.MenuVersionSimpleRespVO;
import top.rangming.dt.module.system.dal.dataobject.menuscheme.MenuSchemeDO;
import top.rangming.dt.module.system.dal.dataobject.permission.MenuDO;
import top.rangming.dt.module.system.dal.dataobject.permission.MenuSchemeItem;
import top.rangming.dt.module.system.service.menuscheme.MenuSchemeService;
import top.rangming.dt.module.system.service.permission.MenuVersionService;
import top.rangming.dt.module.system.service.tenant.MenuSchemeItemService;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import static top.rangming.dt.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static top.rangming.dt.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 菜单方案")
@RestController
@RequestMapping("/system/menu-scheme")
@Validated
public class MenuSchemeController {

    @Resource
    private MenuSchemeService menuSchemeService;
    @Resource
    private MenuSchemeItemService menuSchemeItemService;
    @Resource
    private MenuVersionService menuVersionService;

    @PostMapping("/create")
    @Operation(summary = "创建菜单方案")
    @PreAuthorize("@ss.hasPermission('system:menu-scheme:create')")
    public CommonResult<Long> createMenuScheme(@Valid @RequestBody MenuSchemeSaveReqVO createReqVO) {
        return success(menuSchemeService.createMenuScheme(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新菜单方案")
    @PreAuthorize("@ss.hasPermission('system:menu-scheme:update')")
    public CommonResult<Boolean> updateMenuScheme(@Valid @RequestBody MenuSchemeSaveReqVO updateReqVO) {
        menuSchemeService.updateMenuScheme(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除菜单方案")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('system:menu-scheme:delete')")
    public CommonResult<Boolean> deleteMenuScheme(@RequestParam("id") Long id) {
        menuSchemeService.deleteMenuScheme(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得菜单方案")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:menu-scheme:query')")
    public CommonResult<MenuSchemeRespVO> getMenuScheme(@RequestParam("id") Long id) {
        MenuSchemeDO menuScheme = menuSchemeService.getMenuScheme(id);
        return success(BeanUtils.toBean(menuScheme, MenuSchemeRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得菜单方案分页")
    @PreAuthorize("@ss.hasPermission('system:menu-scheme:query')")
    public CommonResult<PageResult<MenuSchemeRespVO>> getMenuSchemePage(@Valid MenuSchemePageReqVO pageReqVO) {
        PageResult<MenuSchemeDO> pageResult = menuSchemeService.getMenuSchemePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, MenuSchemeRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出菜单方案 Excel")
    @PreAuthorize("@ss.hasPermission('system:menu-scheme:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportMenuSchemeExcel(@Valid MenuSchemePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<MenuSchemeDO> list = menuSchemeService.getMenuSchemePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "菜单方案.xls", "数据", MenuSchemeRespVO.class,
                        BeanUtils.toBean(list, MenuSchemeRespVO.class));
    }

    @GetMapping("/get-schemeMenu")
    @Operation(summary = "获得菜单定制列表")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:tenant:query')")
    public CommonResult<List<MenuRespVO>> getSimpleTenantMenu(@RequestParam("schemeId") Long schemeId) {
        List<MenuDO> list = menuSchemeItemService.getByMenuSchemeId(schemeId);
        list.sort(Comparator.comparing(MenuDO::getSort));
        return success(BeanUtils.toBean(list, MenuRespVO.class));
    }

    @PutMapping("/update-schemeMenu")
    @Operation(summary = "更新菜单方案")
    @PreAuthorize("@ss.hasPermission('system:tenant:update')")
    public CommonResult<Boolean> updateTenantMenu(@RequestParam("schemeId") Long schemeId,
                                                  @RequestParam(value = "versionName", defaultValue = "default") String versionName,
                                                  @Valid @RequestBody List<MenuDO> menuVOs) {
        List<MenuSchemeItem> menuSchemeItems = menuVOs.stream().map(menuDO -> {
            MenuSchemeItem menuSchemeItem = menuSchemeItemService.convertToMenuSchemeItem(menuDO);
            menuSchemeItem.setMenuSchemeId(schemeId);
            return menuSchemeItem;
        }).collect(Collectors.toList());
        menuSchemeItemService.updateBatch(menuSchemeItems);
        menuVersionService.saveMenuVersion(versionName, schemeId);
        return success(true);
    }

    @GetMapping("/simple-list-by-package")
    @Operation(summary = "通过packageId获得菜单方案")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:menu-scheme:query')")
    public CommonResult<List<MenuSchemeDO>> getSimpleListByPackage(@RequestParam("packageId") Long packageId) {
        List<MenuSchemeDO> menuSchemeDOList = menuSchemeService.getMenuSchemeByPackageId(packageId);
        return success(menuSchemeDOList);
    }



    @GetMapping("/get-menuVersionList")
    @Operation(summary = "获得租户菜单版本")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:tenant:query')")
    public CommonResult<List<MenuVersionSimpleRespVO>> getSimpleTenantMenuVersioList(@RequestParam("schemeId") Long menuSchemeId) {
        List<MenuVersionSimpleRespVO> menuVersionSimpleRespVOS = menuVersionService.selectListByMenuSchemeId(menuSchemeId);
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
        return success(null);
    }

}