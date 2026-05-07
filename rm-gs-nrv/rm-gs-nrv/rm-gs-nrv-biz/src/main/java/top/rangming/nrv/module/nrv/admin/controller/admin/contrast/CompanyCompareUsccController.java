package top.rangming.nrv.module.nrv.admin.controller.admin.contrast;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import top.rangming.nrv.framework.apilog.core.annotation.ApiAccessLog;
import top.rangming.nrv.framework.common.pojo.CommonResult;
import top.rangming.nrv.framework.common.pojo.PageParam;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.util.object.BeanUtils;
import top.rangming.nrv.framework.excel.core.util.ExcelUtils;
import top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo.CompanyCompareUsccPageReqVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo.CompanyCompareUsccRespVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo.CompanyCompareUsccSaveReqVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.contrast.CompanyCompareUsccDO;
import top.rangming.nrv.module.nrv.admin.service.contrast.CompanyCompareUsccService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.util.List;

import static top.rangming.nrv.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static top.rangming.nrv.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 公司信息有无统计")
@RestController
@RequestMapping("/nrv/company-compare-uscc")
@Validated
public class CompanyCompareUsccController {

    @Resource
    private CompanyCompareUsccService companyCompareUsccService;

    @PostMapping("/create")
    @Operation(summary = "创建公司信息有无统计")
    @PreAuthorize("@ss.hasPermission('nrv:company-compare-uscc:create')")
    public CommonResult<Long> createCompanyCompareUscc(@Valid @RequestBody CompanyCompareUsccSaveReqVO createReqVO) {
        return success(companyCompareUsccService.createCompanyCompareUscc(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新公司信息有无统计")
    @PreAuthorize("@ss.hasPermission('nrv:company-compare-uscc:update')")
    public CommonResult<Boolean> updateCompanyCompareUscc(@Valid @RequestBody CompanyCompareUsccSaveReqVO updateReqVO) {
        companyCompareUsccService.updateCompanyCompareUscc(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除公司信息有无统计")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('nrv:company-compare-uscc:delete')")
    public CommonResult<Boolean> deleteCompanyCompareUscc(@RequestParam("id") Long id) {
        companyCompareUsccService.deleteCompanyCompareUscc(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得公司信息有无统计")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('nrv:company-compare-uscc:query')")
    public CommonResult<CompanyCompareUsccRespVO> getCompanyCompareUscc(@RequestParam("id") Long id) {
        CompanyCompareUsccDO companyCompareUscc = companyCompareUsccService.getCompanyCompareUscc(id);
        return success(BeanUtils.toBean(companyCompareUscc, CompanyCompareUsccRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得公司信息有无统计分页")
//    @PreAuthorize("@ss.hasPermission('nrv:company-compare-uscc:query')")
    @PermitAll
    public CommonResult<PageResult<CompanyCompareUsccRespVO>> getCompanyCompareUsccPage(@Valid CompanyCompareUsccPageReqVO pageReqVO) {
        PageResult<CompanyCompareUsccDO> pageResult = companyCompareUsccService.getCompanyCompareUsccPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CompanyCompareUsccRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出公司信息有无统计 Excel")
    @PreAuthorize("@ss.hasPermission('nrv:company-compare-uscc:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportCompanyCompareUsccExcel(@Valid CompanyCompareUsccPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CompanyCompareUsccDO> list = companyCompareUsccService.getCompanyCompareUsccPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "公司信息有无统计.xls", "数据", CompanyCompareUsccRespVO.class,
                        BeanUtils.toBean(list, CompanyCompareUsccRespVO.class));
    }

}