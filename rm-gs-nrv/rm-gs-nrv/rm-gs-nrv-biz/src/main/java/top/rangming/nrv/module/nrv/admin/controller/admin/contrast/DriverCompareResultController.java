package top.rangming.nrv.module.nrv.admin.controller.admin.contrast;

import com.fasterxml.jackson.core.JsonProcessingException;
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

import top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.contrast.DriverCompareResultDO;
import top.rangming.nrv.module.nrv.admin.service.contrast.DriverCompareResultService;

@Tag(name = "管理后台 - 司机信息比对结果")
@RestController
@RequestMapping("/nrv/driver-compare-result")
@Validated
public class DriverCompareResultController {

    @Resource
    private DriverCompareResultService driverCompareResultService;

    @PostMapping("/create")
    @Operation(summary = "创建司机信息比对结果")
    @PreAuthorize("@ss.hasPermission('nrv:driver-compare-result:create')")
    public CommonResult<Long> createDriverCompareResult(@Valid @RequestBody DriverCompareResultSaveReqVO createReqVO) {
        return success(driverCompareResultService.createDriverCompareResult(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新司机信息比对结果")
    @PreAuthorize("@ss.hasPermission('nrv:driver-compare-result:update')")
    public CommonResult<Boolean> updateDriverCompareResult(@Valid @RequestBody DriverCompareResultSaveReqVO updateReqVO) {
        driverCompareResultService.updateDriverCompareResult(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除司机信息比对结果")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('nrv:driver-compare-result:delete')")
    public CommonResult<Boolean> deleteDriverCompareResult(@RequestParam("id") Long id) {
        driverCompareResultService.deleteDriverCompareResult(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得司机信息比对结果")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('nrv:driver-compare-result:query')")
    public CommonResult<DriverCompareResultRespVO> getDriverCompareResult(@RequestParam("id") Long id) throws JsonProcessingException {
        DriverCompareResultDO driverCompareResult = driverCompareResultService.getDriverCompareResult(id);
        return success(BeanUtils.toBean(driverCompareResult, DriverCompareResultRespVO.class));
    }

    @GetMapping("/get-diff-by-no")
    @Operation(summary = "获得司机信息比对结果")
    @Parameter(name = "licenseNo", description = "驾驶证号", required = true, example = "220282199501203250")
    @PreAuthorize("@ss.hasPermission('nrv:driver-compare-result:query')")
    public CommonResult<DriverCompareResultRespVO> getDriverCompareResultByNo(@RequestParam("licenseNo") String licenseNo) throws JsonProcessingException {
        DriverCompareResultDO driverCompareResult = driverCompareResultService.getDriverCompareResultByNo(licenseNo);
        return success(BeanUtils.toBean(driverCompareResult, DriverCompareResultRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得司机信息比对结果分页")
    @PreAuthorize("@ss.hasPermission('nrv:driver-compare-result:query')")
    public CommonResult<PageResult<DriverCompareResultRespVO>> getDriverCompareResultPage(@Valid DriverCompareResultPageReqVO pageReqVO) {
        PageResult<DriverCompareResultDO> pageResult = driverCompareResultService.getDriverCompareResultPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, DriverCompareResultRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出司机信息比对结果 Excel")
    @PreAuthorize("@ss.hasPermission('nrv:driver-compare-result:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDriverCompareResultExcel(@Valid DriverCompareResultPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<DriverCompareResultDO> list = driverCompareResultService.getDriverCompareResultPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "司机信息比对结果.xls", "数据", DriverCompareResultRespVO.class,
                        BeanUtils.toBean(list, DriverCompareResultRespVO.class));
    }

    @GetMapping("/group-by-area")
    @PreAuthorize("@ss.hasPermission('nrv:driver-compare-result:query')")
    public CommonResult<List<Map<String, Object>>> getGroupByArea() {
        List<Map<String, Object>> result = driverCompareResultService.groupByAreaCount();
        return success(result);
    }

}