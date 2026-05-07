package top.rangming.nrv.module.nrv.admin.controller.admin.info.company;

import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import javax.annotation.security.PermitAll;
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

import top.rangming.nrv.module.nrv.admin.controller.admin.info.company.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.info.company.CompanyInfoDO;
import top.rangming.nrv.module.nrv.admin.service.info.CompanyInfoService;

@Tag(name = "管理后台 - 网约车平台公司信息")
@RestController
@RequestMapping("/nrv/company-info")
@Validated
public class CompanyInfoController {

    @Resource
    private CompanyInfoService companyInfoService;

    @PostMapping("/create")
    @Operation(summary = "创建网约车平台公司信息")
    @PreAuthorize("@ss.hasPermission('base:company-info:create')")
    public CommonResult<Long> createCompanyInfo(@Valid @RequestBody CompanyInfoSaveReqVO createReqVO) {
        return success(companyInfoService.createCompanyInfo(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新网约车平台公司信息")
    @PreAuthorize("@ss.hasPermission('base:company-info:update')")
    public CommonResult<Boolean> updateCompanyInfo(@Valid @RequestBody CompanyInfoSaveReqVO updateReqVO) {
        companyInfoService.updateCompanyInfo(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除网约车平台公司信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('base:company-info:delete')")
    public CommonResult<Boolean> deleteCompanyInfo(@RequestParam("id") Long id) {
        companyInfoService.deleteCompanyInfo(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得网约车平台公司信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('base:company-info:query')")
    public CommonResult<CompanyInfoRespVO> getCompanyInfo(@RequestParam("id") Long id) {
        CompanyInfoDO companyInfo = companyInfoService.getCompanyInfo(id);
        return success(BeanUtils.toBean(companyInfo, CompanyInfoRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得网约车平台公司信息分页")
    @PreAuthorize("@ss.hasPermission('base:company-info:query')")
    public CommonResult<PageResult<CompanyInfoRespVO>> getCompanyInfoPage(@Valid CompanyInfoPageReqVO pageReqVO) {
        PageResult<CompanyInfoDO> pageResult = companyInfoService.getCompanyInfoPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CompanyInfoRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出网约车平台公司信息 Excel")
    @PreAuthorize("@ss.hasPermission('base:company-info:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportCompanyInfoExcel(@Valid CompanyInfoPageReqVO pageReqVO,
                                       HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CompanyInfoDO> list = companyInfoService.getCompanyInfoPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "网约车平台公司信息.xls", "数据", CompanyInfoRespVO.class,
                BeanUtils.toBean(list, CompanyInfoRespVO.class));
    }

    //车辆基本信息详情页
    @GetMapping("/base-detail")
    @Operation(summary = "获得公司信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('base:company-info:query')")
    public CommonResult<DetailBaseVO> getCompanyBaseDetail(@RequestParam("companyId") String companyId) {
        CompanyInfoDO companyInfo = companyInfoService.getCompanyInfo(companyId);
        return success(BeanUtils.toBean(companyInfo, DetailBaseVO.class));
    }

    //车辆基本信息详情页
    @GetMapping("/fare-detail")
    @Operation(summary = "获得运价信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('base:company-info:query')")
    public CommonResult<List<DetailFareVO>> getCompanyFareDetail(@RequestParam("companyId") String companyId) {
        List<DetailFareVO> detailFareVO = companyInfoService.getCompanyFareDetail(companyId);
        return success(detailFareVO);
    }

    //车辆基本信息详情页
    @GetMapping("/pay-detail")
    @Operation(summary = "获得支付信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('base:company-info:query')")
    public CommonResult<List<DetailPayVO>> getCompanyPayDetail(@RequestParam("companyId") String companyId) {

        List<DetailPayVO> detailPayVO = companyInfoService.getCompanyPayDetail(companyId);
        return success(detailPayVO);
    }

    //车辆基本信息详情页
    @GetMapping("/permit-detail")
    @Operation(summary = "获得许可信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('base:company-info:query')")
    public CommonResult<List<DetailPermitVO>> getCompanyPermitDetail(@RequestParam("companyId") String companyId) {

        List<DetailPermitVO> detailPermitVO = companyInfoService.getCompanyPermitDetail(companyId);
        return success(detailPermitVO);
    }

    //车辆基本信息详情页
    @GetMapping("/service-detail")
    @Operation(summary = "获得服务机构信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('base:company-info:query')")
    public CommonResult<List<DetailServiceVO>> getCompanyServiceDetail(@RequestParam("companyId") String companyId) {

        List<DetailServiceVO> detailServiceVO = companyInfoService.getCompanyServiceDetail(companyId);
        return success(detailServiceVO);
    }

    //车辆基本信息详情页
    @GetMapping("/simple-detail")
    @Operation(summary = "获得简介信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('base:company-info:query')")
    public CommonResult<DetailSimpleVO> getCompanySimpleDetail(@RequestParam("companyId") String companyId) {

        DetailSimpleVO detailSimpleVO = companyInfoService.getCompanySimpleDetail(companyId);
        return success(detailSimpleVO);
    }

    //车辆基本信息详情页
    @GetMapping("/stat-detail")
    @Operation(summary = "获得规模信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('base:company-info:query')")
    public CommonResult<DetailStatVO> getCompanyStatDetail(@RequestParam("companyId") String companyId) {

        DetailStatVO detailStatVO = companyInfoService.getCompanyStatDetail(companyId);
        return success(detailStatVO);
    }

    @GetMapping("/getOperateCompany")
    @Operation(summary = "获得网约车平台公司信息列表")
    @PreAuthorize("@ss.hasPermission('base:company-info:query')")
    public CommonResult<Map<String, String>> getCompanyInfo() {
        Map<String, String> companyInfos = companyInfoService.getOperateCompany();
        return success(companyInfos);
    }


}