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
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadCompany.StadCompanyOrderAllowMonthDO;
import top.rangming.nrv.module.nrv.admin.service.stadCompany.StadCompanyOrderAllowMonthService;

@Tag(name = "管理后台 - 订单许可情况月报")
@RestController
@RequestMapping("/nrv/stad-company-order-allow-month")
@Validated
public class StadCompanyOrderAllowMonthController {

    @Resource
    private StadCompanyOrderAllowMonthService stadCompanyOrderAllowMonthService;

    @PostMapping("/create")
    @Operation(summary = "创建订单许可情况月报")
    @PreAuthorize("@ss.hasPermission('nrv:stad-company-order-allow-month:create')")
    public CommonResult<Long> createStadCompanyOrderAllowMonth(@Valid @RequestBody StadCompanyOrderAllowMonthSaveReqVO createReqVO) {
        return success(stadCompanyOrderAllowMonthService.createStadCompanyOrderAllowMonth(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新订单许可情况月报")
    @PreAuthorize("@ss.hasPermission('nrv:stad-company-order-allow-month:update')")
    public CommonResult<Boolean> updateStadCompanyOrderAllowMonth(@Valid @RequestBody StadCompanyOrderAllowMonthSaveReqVO updateReqVO) {
        stadCompanyOrderAllowMonthService.updateStadCompanyOrderAllowMonth(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除订单许可情况月报")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('nrv:stad-company-order-allow-month:delete')")
    public CommonResult<Boolean> deleteStadCompanyOrderAllowMonth(@RequestParam("id") Long id) {
        stadCompanyOrderAllowMonthService.deleteStadCompanyOrderAllowMonth(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得订单许可情况月报")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-company-order-allow-month:query')")
    @PermitAll
    public CommonResult<StadCompanyOrderAllowMonthRespVO> getStadCompanyOrderAllowMonth(@RequestParam("id") Long id) {
        StadCompanyOrderAllowMonthDO stadCompanyOrderAllowMonth = stadCompanyOrderAllowMonthService.getStadCompanyOrderAllowMonth(id);
        return success(BeanUtils.toBean(stadCompanyOrderAllowMonth, StadCompanyOrderAllowMonthRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得订单许可情况月报分页")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-company-order-allow-month:query')")
    @PermitAll
    public CommonResult<PageResult<StadCompanyOrderAllowMonthRespVO>> getStadCompanyOrderAllowMonthPage(@Valid StadCompanyOrderAllowMonthPageReqVO pageReqVO) {
        PageResult<StadCompanyOrderAllowMonthDO> pageResult = stadCompanyOrderAllowMonthService.getStadCompanyOrderAllowMonthPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, StadCompanyOrderAllowMonthRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出订单许可情况月报 Excel")
    @PreAuthorize("@ss.hasPermission('nrv:stad-company-order-allow-month:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportStadCompanyOrderAllowMonthExcel(@Valid StadCompanyOrderAllowMonthPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<StadCompanyOrderAllowMonthDO> list = stadCompanyOrderAllowMonthService.getStadCompanyOrderAllowMonthPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "订单许可情况月报.xls", "数据", StadCompanyOrderAllowMonthRespVO.class,
                        BeanUtils.toBean(list, StadCompanyOrderAllowMonthRespVO.class));
    }

}