package top.rangming.nrv.module.nrv.admin.controller.admin.stadDriver;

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

import top.rangming.nrv.module.nrv.admin.controller.admin.stadDriver.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadDriver.StadDriverOrderSumMonthDO;
import top.rangming.nrv.module.nrv.admin.service.stadDriver.StadDriverOrderSumMonthService;

@Tag(name = "管理后台 - 驾驶员均运营情况月报")
@RestController
@RequestMapping("/nrv/stad-driver-order-sum-month")
@Validated
public class StadDriverOrderSumMonthController {

    @Resource
    private StadDriverOrderSumMonthService stadDriverOrderSumMonthService;

    @PostMapping("/create")
    @Operation(summary = "创建驾驶员均运营情况月报")
    @PreAuthorize("@ss.hasPermission('nrv:stad-driver-order-sum-month:create')")
    public CommonResult<Long> createStadDriverOrderSumMonth(@Valid @RequestBody StadDriverOrderSumMonthSaveReqVO createReqVO) {
        return success(stadDriverOrderSumMonthService.createStadDriverOrderSumMonth(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新驾驶员均运营情况月报")
    @PreAuthorize("@ss.hasPermission('nrv:stad-driver-order-sum-month:update')")
    public CommonResult<Boolean> updateStadDriverOrderSumMonth(@Valid @RequestBody StadDriverOrderSumMonthSaveReqVO updateReqVO) {
        stadDriverOrderSumMonthService.updateStadDriverOrderSumMonth(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除驾驶员均运营情况月报")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('nrv:stad-driver-order-sum-month:delete')")
    public CommonResult<Boolean> deleteStadDriverOrderSumMonth(@RequestParam("id") Long id) {
        stadDriverOrderSumMonthService.deleteStadDriverOrderSumMonth(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得驾驶员均运营情况月报")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-driver-order-sum-month:query')")
    @PermitAll
    public CommonResult<StadDriverOrderSumMonthRespVO> getStadDriverOrderSumMonth(@RequestParam("id") Long id) {
        StadDriverOrderSumMonthDO stadDriverOrderSumMonth = stadDriverOrderSumMonthService.getStadDriverOrderSumMonth(id);
        return success(BeanUtils.toBean(stadDriverOrderSumMonth, StadDriverOrderSumMonthRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得驾驶员均运营情况月报分页")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-driver-order-sum-month:query')")
    @PermitAll
    public CommonResult<PageResult<StadDriverOrderSumMonthRespVO>> getStadDriverOrderSumMonthPage(@Valid StadDriverOrderSumMonthPageReqVO pageReqVO) {
        PageResult<StadDriverOrderSumMonthDO> pageResult = stadDriverOrderSumMonthService.getStadDriverOrderSumMonthPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, StadDriverOrderSumMonthRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出驾驶员均运营情况月报 Excel")
    @PreAuthorize("@ss.hasPermission('nrv:stad-driver-order-sum-month:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportStadDriverOrderSumMonthExcel(@Valid StadDriverOrderSumMonthPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<StadDriverOrderSumMonthDO> list = stadDriverOrderSumMonthService.getStadDriverOrderSumMonthPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "驾驶员均运营情况月报.xls", "数据", StadDriverOrderSumMonthRespVO.class,
                        BeanUtils.toBean(list, StadDriverOrderSumMonthRespVO.class));
    }

}