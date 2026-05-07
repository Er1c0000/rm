package top.rangming.nrv.module.nrv.admin.controller.admin.stadCompany;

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

import top.rangming.nrv.module.nrv.admin.controller.admin.stadCompany.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadCompany.StadCompanyServiceDO;
import top.rangming.nrv.module.nrv.admin.service.stadCompany.StadCompanyServiceService;

@Tag(name = "管理后台 - 企业营运数据")
@RestController
@RequestMapping("/nrv/stad-company-service")
@Validated
public class StadCompanyServiceController {

    @Resource
    private StadCompanyServiceService stadCompanyServiceService;

    @PostMapping("/create")
    @Operation(summary = "创建企业营运数据")
    @PreAuthorize("@ss.hasPermission('nrv:stad-company-service:create')")
    public CommonResult<Long> createStadCompanyService(@Valid @RequestBody StadCompanyServiceSaveReqVO createReqVO) {
        return success(stadCompanyServiceService.createStadCompanyService(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新企业营运数据")
    @PreAuthorize("@ss.hasPermission('nrv:stad-company-service:update')")
    public CommonResult<Boolean> updateStadCompanyService(@Valid @RequestBody StadCompanyServiceSaveReqVO updateReqVO) {
        stadCompanyServiceService.updateStadCompanyService(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除企业营运数据")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('nrv:stad-company-service:delete')")
    public CommonResult<Boolean> deleteStadCompanyService(@RequestParam("id") Long id) {
        stadCompanyServiceService.deleteStadCompanyService(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得企业营运数据")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-company-service:query')")
    @PermitAll
    public CommonResult<StadCompanyServiceRespVO> getStadCompanyService(@RequestParam("id") Long id) {
        StadCompanyServiceDO stadCompanyService = stadCompanyServiceService.getStadCompanyService(id);
        return success(BeanUtils.toBean(stadCompanyService, StadCompanyServiceRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得企业营运数据分页")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-company-service:query')")
    @PermitAll
    public CommonResult<PageResult<StadCompanyServiceRespVO>>  getStadCompanyServicePage(@Valid StadCompanyServicePageReqVO pageReqVO) {
        PageResult<StadCompanyServiceDO> pageResult = stadCompanyServiceService.getStadCompanyServicePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, StadCompanyServiceRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出企业营运数据 Excel")
    @PreAuthorize("@ss.hasPermission('nrv:stad-company-service:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportStadCompanyServiceExcel(@Valid StadCompanyServicePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<StadCompanyServiceDO> list = stadCompanyServiceService.getStadCompanyServicePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "企业营运数据.xls", "数据", StadCompanyServiceRespVO.class,
                        BeanUtils.toBean(list, StadCompanyServiceRespVO.class));
    }

}