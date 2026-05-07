package top.rangming.nrv.module.nrv.admin.controller.admin.contrast;

import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import javax.annotation.security.PermitAll;
import javax.validation.constraints.*;
import javax.validation.*;
import javax.servlet.http.*;
import java.util.*;
import java.io.IOException;

import top.rangming.nrv.framework.common.pojo.PageParam;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.CommonResult;
import top.rangming.nrv.framework.common.util.object.BeanUtils;
import static top.rangming.nrv.framework.common.pojo.CommonResult.success;

import top.rangming.nrv.framework.excel.core.util.ExcelUtils;

import top.rangming.nrv.framework.apilog.core.annotation.ApiAccessLog;
import static top.rangming.nrv.framework.apilog.core.enums.OperateTypeEnum.*;

import top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.contrast.CompanyCompareResultDO;
import top.rangming.nrv.module.nrv.admin.service.contrast.CompanyCompareResultService;

@Tag(name = "管理后台 - 公司信息比对结果")
@RestController
@RequestMapping("/nrv/company-compare-result")
@Validated
public class CompanyCompareResultController {

    @Resource
    private CompanyCompareResultService companyCompareResultService;

    @PostMapping("/create")
    @Operation(summary = "创建公司信息比对结果")
//    @PreAuthorize("@ss.hasPermission('nrv:company-compare-result:create')")
    public CommonResult<Long> createCompanyCompareResult(@Valid @RequestBody CompanyCompareResultSaveReqVO createReqVO) {
        return success(companyCompareResultService.createCompanyCompareResult(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新公司信息比对结果")
//    @PreAuthorize("@ss.hasPermission('nrv:company-compare-result:update')")
    public CommonResult<Boolean> updateCompanyCompareResult(@Valid @RequestBody CompanyCompareResultSaveReqVO updateReqVO) {
        companyCompareResultService.updateCompanyCompareResult(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除公司信息比对结果")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('nrv:company-compare-result:delete')")
    public CommonResult<Boolean> deleteCompanyCompareResult(@RequestParam("id") Long id) {
        companyCompareResultService.deleteCompanyCompareResult(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得公司信息比对结果")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('nrv:company-compare-result:query')")
    @PermitAll
    public CommonResult<CompanyCompareResultRespVO> getCompanyCompareResult(@RequestParam("id") Long id) {
        CompanyCompareResultDO companyCompareResult = companyCompareResultService.getCompanyCompareResult(id);
        return success(BeanUtils.toBean(companyCompareResult, CompanyCompareResultRespVO.class));
    }

    @GetMapping("/get-diff-by-no")
    @Operation(summary = "获得公司信息比对结果")
    @Parameter(name = "companyId", description = "公司id", required = true, example = "1200DDCX3307")
//    @PreAuthorize("@ss.hasPermission('nrv:company-compare-result:query')")
    @PermitAll
    public CommonResult<CompanyCompareResultRespVO> getCompanyCompareResult(@RequestParam("companyId") String companyId) {
        CompanyCompareResultDO companyCompareResult = companyCompareResultService.getCompanyCompareResultById(companyId);
        return success(BeanUtils.toBean(companyCompareResult, CompanyCompareResultRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得公司信息比对结果分页")
//    @PreAuthorize("@ss.hasPermission('nrv:company-compare-result:query')")
    @PermitAll
    public CommonResult<PageResult<CompanyCompareResultRespVO>> getCompanyCompareResultPage(@Valid CompanyCompareResultPageReqVO pageReqVO) {
        PageResult<CompanyCompareResultDO> pageResult = companyCompareResultService.getCompanyCompareResultPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CompanyCompareResultRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出公司信息比对结果 Excel")
    @PreAuthorize("@ss.hasPermission('nrv:company-compare-result:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportCompanyCompareResultExcel(@Valid CompanyCompareResultPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CompanyCompareResultDO> list = companyCompareResultService.getCompanyCompareResultPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "公司信息比对结果.xls", "数据", CompanyCompareResultRespVO.class,
                        BeanUtils.toBean(list, CompanyCompareResultRespVO.class));
    }

}