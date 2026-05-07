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
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadCompany.StadCompanyBaseRunMonthDO;
import top.rangming.nrv.module.nrv.admin.service.stadCompany.StadCompanyBaseRunMonthService;

@Tag(name = "管理后台 - 平台基本运行情况月")
@RestController
@RequestMapping("/nrv/stad-company-base-run-month")
@Validated
public class StadCompanyBaseRunMonthController {

    @Resource
    private StadCompanyBaseRunMonthService stadCompanyBaseRunMonthService;

    @PostMapping("/create")
    @Operation(summary = "创建平台基本运行情况月")
    @PreAuthorize("@ss.hasPermission('nrv:stad-company-base-run-month:create')")
    public CommonResult<Long> createStadCompanyBaseRunMonth(@Valid @RequestBody StadCompanyBaseRunMonthSaveReqVO createReqVO) {
        return success(stadCompanyBaseRunMonthService.createStadCompanyBaseRunMonth(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新平台基本运行情况月")
    @PreAuthorize("@ss.hasPermission('nrv:stad-company-base-run-month:update')")
    public CommonResult<Boolean> updateStadCompanyBaseRunMonth(@Valid @RequestBody StadCompanyBaseRunMonthSaveReqVO updateReqVO) {
        stadCompanyBaseRunMonthService.updateStadCompanyBaseRunMonth(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除平台基本运行情况月")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('nrv:stad-company-base-run-month:delete')")
    public CommonResult<Boolean> deleteStadCompanyBaseRunMonth(@RequestParam("id") Long id) {
        stadCompanyBaseRunMonthService.deleteStadCompanyBaseRunMonth(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得平台基本运行情况月")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-company-base-run-month:query')")
    @PermitAll
    public CommonResult<StadCompanyBaseRunMonthRespVO> getStadCompanyBaseRunMonth(@RequestParam("id") Long id) {
        StadCompanyBaseRunMonthDO stadCompanyBaseRunMonth = stadCompanyBaseRunMonthService.getStadCompanyBaseRunMonth(id);
        return success(BeanUtils.toBean(stadCompanyBaseRunMonth, StadCompanyBaseRunMonthRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得平台基本运行情况月分页")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-company-base-run-month:query')")
    @PermitAll
    public CommonResult<PageResult<StadCompanyBaseRunMonthRespVO>> getStadCompanyBaseRunMonthPage(@Valid StadCompanyBaseRunMonthPageReqVO pageReqVO) {
        PageResult<StadCompanyBaseRunMonthDO> pageResult = stadCompanyBaseRunMonthService.getStadCompanyBaseRunMonthPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, StadCompanyBaseRunMonthRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出平台基本运行情况月 Excel")
    @PreAuthorize("@ss.hasPermission('nrv:stad-company-base-run-month:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportStadCompanyBaseRunMonthExcel(@Valid StadCompanyBaseRunMonthPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<StadCompanyBaseRunMonthDO> list = stadCompanyBaseRunMonthService.getStadCompanyBaseRunMonthPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "平台基本运行情况月.xls", "数据", StadCompanyBaseRunMonthRespVO.class,
                        BeanUtils.toBean(list, StadCompanyBaseRunMonthRespVO.class));
    }

}