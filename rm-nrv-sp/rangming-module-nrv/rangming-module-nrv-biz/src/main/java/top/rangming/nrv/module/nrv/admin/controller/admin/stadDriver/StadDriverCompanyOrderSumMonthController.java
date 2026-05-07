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
import top.rangming.nrv.module.nrv.admin.controller.admin.stadDriver.vo.StadDriverCompanyOrderSumMonthPageReqVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadDriver.vo.StadDriverCompanyOrderSumMonthRespVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadDriver.vo.StadDriverCompanyOrderSumMonthSaveReqVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadDriver.StadDriverCompanyOrderSumMonthDO;
import top.rangming.nrv.module.nrv.admin.service.stadDriver.StadDriverCompanyOrderSumMonthService;

import static top.rangming.nrv.framework.apilog.core.enums.OperateTypeEnum.*;

//import top.rangming.nrv.module.nrv.controller.admin.stadDriver.vo.*;
//import top.rangming.nrv.module.nrv.dal.dataobject.stadDriver.StadDriverCompanyOrderSumMonthDO;
//import top.rangming.nrv.module.nrv.service.stadDriver.StadDriverCompanyOrderSumMonthService;

@Tag(name = "管理后台 - 以企业维度的驾驶员均运营情况月报")
@RestController
@RequestMapping("/nrv/stad-driver-company-order-sum-month")
@Validated
public class StadDriverCompanyOrderSumMonthController {

    @Resource
    private StadDriverCompanyOrderSumMonthService stadDriverCompanyOrderSumMonthService;

    @PostMapping("/create")
    @Operation(summary = "创建以企业维度的驾驶员均运营情况月报")
    @PreAuthorize("@ss.hasPermission('nrv:stad-driver-company-order-sum-month:create')")
    public CommonResult<Long> createStadDriverCompanyOrderSumMonth(@Valid @RequestBody StadDriverCompanyOrderSumMonthSaveReqVO createReqVO) {
        return success(stadDriverCompanyOrderSumMonthService.createStadDriverCompanyOrderSumMonth(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新以企业维度的驾驶员均运营情况月报")
    @PreAuthorize("@ss.hasPermission('nrv:stad-driver-company-order-sum-month:update')")
    public CommonResult<Boolean> updateStadDriverCompanyOrderSumMonth(@Valid @RequestBody StadDriverCompanyOrderSumMonthSaveReqVO updateReqVO) {
        stadDriverCompanyOrderSumMonthService.updateStadDriverCompanyOrderSumMonth(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除以企业维度的驾驶员均运营情况月报")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('nrv:stad-driver-company-order-sum-month:delete')")
    public CommonResult<Boolean> deleteStadDriverCompanyOrderSumMonth(@RequestParam("id") Long id) {
        stadDriverCompanyOrderSumMonthService.deleteStadDriverCompanyOrderSumMonth(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得以企业维度的驾驶员均运营情况月报")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-driver-company-order-sum-month:query')")
    @PermitAll
    public CommonResult<StadDriverCompanyOrderSumMonthRespVO> getStadDriverCompanyOrderSumMonth(@RequestParam("id") Long id) {
        StadDriverCompanyOrderSumMonthDO stadDriverCompanyOrderSumMonth = stadDriverCompanyOrderSumMonthService.getStadDriverCompanyOrderSumMonth(id);
        return success(BeanUtils.toBean(stadDriverCompanyOrderSumMonth, StadDriverCompanyOrderSumMonthRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得以企业维度的驾驶员均运营情况月报分页")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-driver-company-order-sum-month:query')")
    @PermitAll
    public CommonResult<PageResult<StadDriverCompanyOrderSumMonthRespVO>> getStadDriverCompanyOrderSumMonthPage(@Valid StadDriverCompanyOrderSumMonthPageReqVO pageReqVO) {
        PageResult<StadDriverCompanyOrderSumMonthDO> pageResult = stadDriverCompanyOrderSumMonthService.getStadDriverCompanyOrderSumMonthPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, StadDriverCompanyOrderSumMonthRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出以企业维度的驾驶员均运营情况月报 Excel")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-driver-company-order-sum-month:export')")
    @PermitAll
    @ApiAccessLog(operateType = EXPORT)
    public void exportStadDriverCompanyOrderSumMonthExcel(@Valid StadDriverCompanyOrderSumMonthPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<StadDriverCompanyOrderSumMonthDO> list = stadDriverCompanyOrderSumMonthService.getStadDriverCompanyOrderSumMonthPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "以企业维度的驾驶员均运营情况月报.xls", "数据", StadDriverCompanyOrderSumMonthRespVO.class,
                        BeanUtils.toBean(list, StadDriverCompanyOrderSumMonthRespVO.class));
    }

}