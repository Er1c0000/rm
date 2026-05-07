package top.rangming.nrv.module.nrv.admin.controller.admin.adl.company;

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

import top.rangming.nrv.module.nrv.admin.controller.admin.adl.company.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.adl.company.AdlCompanyDO;
import top.rangming.nrv.module.nrv.admin.service.adl.company.AdlCompanyService;

@Tag(name = "管理后台 - 企业信息")
@RestController
@RequestMapping("/nrv/adl-company")
@Validated
public class AdlCompanyController {

    @Resource
    private AdlCompanyService adlCompanyService;

    @PostMapping("/create")
    @Operation(summary = "创建企业信息")
    @PreAuthorize("@ss.hasPermission('nrv:adl-company:create')")
    public CommonResult<Long> createAdlCompany(@Valid @RequestBody AdlCompanySaveReqVO createReqVO) {
        return success(adlCompanyService.createAdlCompany(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新企业信息")
    @PreAuthorize("@ss.hasPermission('nrv:adl-company:update')")
    public CommonResult<Boolean> updateAdlCompany(@Valid @RequestBody AdlCompanySaveReqVO updateReqVO) {
        adlCompanyService.updateAdlCompany(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除企业信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('nrv:adl-company:delete')")
    public CommonResult<Boolean> deleteAdlCompany(@RequestParam("id") Long id) {
        adlCompanyService.deleteAdlCompany(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得企业信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('nrv:adl-company:query')")
    public CommonResult<AdlCompanyDO> getAdlCompany(@RequestParam("id") Long id) {
        AdlCompanyDO adlCompany = adlCompanyService.getAdlCompany(id);
        return success(adlCompany);
    }

    @GetMapping("/page")
    @Operation(summary = "获得企业信息分页")
//    @PreAuthorize("@ss.hasPermission('nrv:adl-company:query')")
    @PermitAll
    public CommonResult<PageResult<AdlCompanyRespVO>> getAdlCompanyPage(@Valid AdlCompanyPageReqVO pageReqVO) {
        PageResult<AdlCompanyDO> pageResult = adlCompanyService.getAdlCompanyPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, AdlCompanyRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出企业信息 Excel")
    @PreAuthorize("@ss.hasPermission('nrv:adl-company:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportAdlCompanyExcel(@Valid AdlCompanyPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<AdlCompanyDO> list = adlCompanyService.getAdlCompanyPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "企业信息.xls", "数据", AdlCompanyRespVO.class,
                        BeanUtils.toBean(list, AdlCompanyRespVO.class));
    }


    @GetMapping("/stats")
    @Operation(summary = "查询企业统计信息")
//    @PreAuthorize("@ss.hasPermission('nrv:adl-company:query')")
    @PermitAll
    public CommonResult<Map<String, Long>> getCompanyStats() {
        return success(adlCompanyService.getCompanyStats());
    }

}