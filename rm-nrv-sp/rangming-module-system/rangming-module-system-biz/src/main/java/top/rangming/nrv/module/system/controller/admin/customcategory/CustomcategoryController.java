package top.rangming.nrv.module.system.controller.admin.customcategory;

import top.rangming.nrv.framework.common.enums.CommonStatusEnum;
import top.rangming.nrv.framework.tenant.core.context.TenantContextHolder;
import top.rangming.nrv.module.system.dal.dataobject.customcategory.CustomcategoryAndValueDO;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import javax.validation.constraints.*;
import javax.validation.*;
import javax.servlet.http.*;
import java.util.*;
import java.io.IOException;
import java.util.stream.Collectors;

import top.rangming.nrv.framework.common.pojo.PageParam;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.CommonResult;
import top.rangming.nrv.framework.common.util.object.BeanUtils;
import static top.rangming.nrv.framework.common.pojo.CommonResult.success;

import top.rangming.nrv.framework.excel.core.util.ExcelUtils;

import top.rangming.nrv.framework.apilog.core.annotation.ApiAccessLog;
import static top.rangming.nrv.framework.apilog.core.enums.OperateTypeEnum.*;
import static top.rangming.nrv.framework.common.util.collection.CollectionUtils.convertList;

import top.rangming.nrv.module.system.controller.admin.customcategory.vo.*;
import top.rangming.nrv.module.system.dal.dataobject.customcategory.CustomcategoryDO;
import top.rangming.nrv.module.system.dal.dataobject.customcategory.CustomcategoryValueDO;
import top.rangming.nrv.module.system.service.customcategory.CustomcategoryService;

@Tag(name = "管理后台 - 系统自定义分类")
@RestController
@RequestMapping("/system/customcategory")
@Validated
public class CustomcategoryController {

    @Resource
    private CustomcategoryService customcategoryService;

    @PostMapping("/create")
    @Operation(summary = "创建系统自定义分类")
    @PreAuthorize("@ss.hasPermission('system:customcategory:create')")
    public CommonResult<Long> createCustomcategory(@Valid @RequestBody CustomcategorySaveReqVO createReqVO) {
        return success(customcategoryService.createCustomcategory(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新系统自定义分类")
    @PreAuthorize("@ss.hasPermission('system:customcategory:update')")
    public CommonResult<Boolean> updateCustomcategory(@Valid @RequestBody CustomcategorySaveReqVO updateReqVO) {
        customcategoryService.updateCustomcategory(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除系统自定义分类")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('system:customcategory:delete')")
    public CommonResult<Boolean> deleteCustomcategory(@RequestParam("id") Long id) {
        customcategoryService.deleteCustomcategory(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得系统自定义分类")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:customcategory:query')")
    public CommonResult<CustomcategoryRespVO> getCustomcategory(@RequestParam("id") Long id) {
        CustomcategoryDO customcategory = customcategoryService.getCustomcategory(id);
        return success(BeanUtils.toBean(customcategory, CustomcategoryRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得系统自定义分类分页")
    @PreAuthorize("@ss.hasPermission('system:customcategory:query')")
    public CommonResult<PageResult<CustomcategoryRespVO>> getCustomcategoryPage(@Valid CustomcategoryPageReqVO pageReqVO,
                                                                                @RequestParam("serviceTableId") Long serviceTableId) {
        PageResult<CustomcategoryDO> pageResult = customcategoryService.getCustomcategoryPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CustomcategoryRespVO.class));
    }





    @GetMapping("/export-excel")
    @Operation(summary = "导出系统自定义分类 Excel")
    @PreAuthorize("@ss.hasPermission('system:customcategory:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportCustomcategoryExcel(@Valid CustomcategoryPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CustomcategoryDO> list = customcategoryService.getCustomcategoryPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "系统自定义分类.xls", "数据", CustomcategoryRespVO.class,
                        BeanUtils.toBean(list, CustomcategoryRespVO.class));
    }

    // ==================== 子表（系统自定义分类值） ====================

    @GetMapping("/customcategory-value/page")
    @Operation(summary = "获得系统自定义分类值分页")
    @Parameter(name = "customcategoryId", description = "自定义分类编号")
    @PreAuthorize("@ss.hasPermission('system:customcategory:query')")
    public CommonResult<PageResult<CustomcategoryValueDO>> getCustomcategoryValuePage(PageParam pageReqVO,
                                                                                        @RequestParam("customcategoryId") Long customcategoryId) {
        return success(customcategoryService.getCustomcategoryValuePage(pageReqVO, customcategoryId));
    }

    @PostMapping("/customcategory-value/create")
    @Operation(summary = "创建系统自定义分类值")
    @PreAuthorize("@ss.hasPermission('system:customcategory:create')")
    public CommonResult<Long> createCustomcategoryValue(@Valid @RequestBody CustomcategoryValueDO customcategoryValue) {
        return success(customcategoryService.createCustomcategoryValue(customcategoryValue));
    }

    @PutMapping("/customcategory-value/update")
    @Operation(summary = "更新系统自定义分类值")
    @PreAuthorize("@ss.hasPermission('system:customcategory:update')")
    public CommonResult<Boolean> updateCustomcategoryValue(@Valid @RequestBody CustomcategoryValueDO customcategoryValue) {
        customcategoryService.updateCustomcategoryValue(customcategoryValue);
        return success(true);
    }

    @DeleteMapping("/customcategory-value/delete")
    @Parameter(name = "id", description = "编号", required = true)
    @Operation(summary = "删除系统自定义分类值")
    @PreAuthorize("@ss.hasPermission('system:customcategory:delete')")
    public CommonResult<Boolean> deleteCustomcategoryValue(@RequestParam("id") Long id) {
        customcategoryService.deleteCustomcategoryValue(id);
        return success(true);
    }

	@GetMapping("/customcategory-value/get")
	@Operation(summary = "获得系统自定义分类值")
	@Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('system:customcategory:query')")
	public CommonResult<CustomcategoryValueDO> getCustomcategoryValue(@RequestParam("id") Long id) {
	    return success(customcategoryService.getCustomcategoryValue(id));
	}

    // ==================== 其他模块调用 ====================

    @GetMapping("/simple-map")
    @Operation(summary = "获得精简版系统自定义分类和对应值的map")
    @PreAuthorize("@ss.hasPermission('system:customcategory:query')")
    public CommonResult<Map<String,List<CustomcategoryAndValueDO>>> getCustomcategoryAndValue(@RequestParam("serviceTableId") Long serviceTableId) {
        Map<String, List<CustomcategoryAndValueDO>> map = customcategoryService.getCustomcategoryAndValue(serviceTableId, TenantContextHolder.getRequiredTenantId());
        return success(map);
    }

}