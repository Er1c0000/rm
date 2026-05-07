package top.rangming.dt.module.dt.controller.admin.accident;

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

import top.rangming.dt.framework.common.pojo.PageParam;
import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.framework.common.pojo.CommonResult;
import top.rangming.dt.framework.common.util.object.BeanUtils;
import static top.rangming.dt.framework.common.pojo.CommonResult.success;

import top.rangming.dt.framework.excel.core.util.ExcelUtils;

import top.rangming.dt.framework.apilog.core.annotation.ApiAccessLog;
import static top.rangming.dt.framework.apilog.core.enums.OperateTypeEnum.*;

import top.rangming.dt.module.dt.controller.admin.accident.vo.*;
import top.rangming.dt.module.dt.dal.dataobject.accident.AccidentDO;
import top.rangming.dt.module.dt.service.accident.AccidentService;

@Tag(name = "管理后台 - 交通违法和事故")
@RestController
@RequestMapping("/dt168/accident")
@Validated
public class AccidentController {

    @Resource
    private AccidentService accidentService;

    @PostMapping("/create")
    @Operation(summary = "创建交通违法和事故")
    @PreAuthorize("@ss.hasPermission('dt:accident:create')")
    public CommonResult<Integer> createAccident(@Valid @RequestBody AccidentSaveReqVO createReqVO) {
        return success(accidentService.createAccident(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新交通违法和事故")
    @PreAuthorize("@ss.hasPermission('dt:accident:update')")
    public CommonResult<Boolean> updateAccident(@Valid @RequestBody AccidentSaveReqVO updateReqVO) {
        accidentService.updateAccident(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除交通违法和事故")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('dt:accident:delete')")
    public CommonResult<Boolean> deleteAccident(@RequestParam("id") Integer id) {
        accidentService.deleteAccident(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得交通违法和事故")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('dt:accident:query')")
    public CommonResult<AccidentRespVO> getAccident(@RequestParam("id") Integer id) {
        AccidentDO accident = accidentService.getAccident(id);
        return success(BeanUtils.toBean(accident, AccidentRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得交通违法和事故分页")
//    @PreAuthorize("@ss.hasPermission('dt:accident:query')")
    @PermitAll
    public CommonResult<PageResult<AccidentRespVO>> getAccidentPage(@Valid AccidentPageReqVO pageReqVO) {
        PageResult<AccidentDO> pageResult = accidentService.getAccidentPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, AccidentRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出交通违法和事故 Excel")
    @PreAuthorize("@ss.hasPermission('dt:accident:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportAccidentExcel(@Valid AccidentPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<AccidentDO> list = accidentService.getAccidentPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "交通违法和事故.xls", "数据", AccidentRespVO.class,
                        BeanUtils.toBean(list, AccidentRespVO.class));
    }

    @PostMapping("/rate/query")
    @Operation(summary = "查询驾校指定月份的违法率和事故率")
    @PermitAll
    public CommonResult<AccidentRateStatRespVO> queryAccidentRates(@Valid @RequestBody AccidentRateQueryReqVO queryReqVO) {
        return success(accidentService.queryAccidentRates(queryReqVO));
    }

}