package top.rangming.nrv.module.nrv.admin.controller.admin.stadAdl;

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

import top.rangming.nrv.module.nrv.admin.controller.admin.stadAdl.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadAdl.StadAdlDriverYearDO;
import top.rangming.nrv.module.nrv.admin.service.stadAdl.StadAdlDriverYearService;

@Tag(name = "管理后台 - 行政审批驾驶员年龄汇总")
@RestController
@RequestMapping("/nrv/stad-adl-driver-year")
@Validated
public class StadAdlDriverYearController {

    @Resource
    private StadAdlDriverYearService stadAdlDriverYearService;

    @PostMapping("/create")
    @Operation(summary = "创建行政审批驾驶员年龄汇总")
    @PreAuthorize("@ss.hasPermission('nrv.admin:stad-adl-driver-year:create')")
    public CommonResult<Integer> createStadAdlDriverYear(@Valid @RequestBody StadAdlDriverYearSaveReqVO createReqVO) {
        return success(stadAdlDriverYearService.createStadAdlDriverYear(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新行政审批驾驶员年龄汇总")
    @PreAuthorize("@ss.hasPermission('nrv.admin:stad-adl-driver-year:update')")
    public CommonResult<Boolean> updateStadAdlDriverYear(@Valid @RequestBody StadAdlDriverYearSaveReqVO updateReqVO) {
        stadAdlDriverYearService.updateStadAdlDriverYear(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除行政审批驾驶员年龄汇总")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('nrv.admin:stad-adl-driver-year:delete')")
    public CommonResult<Boolean> deleteStadAdlDriverYear(@RequestParam("id") Integer id) {
        stadAdlDriverYearService.deleteStadAdlDriverYear(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得行政审批驾驶员年龄汇总")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('nrv.admin:stad-adl-driver-year:query')")
    @PermitAll
    public CommonResult<StadAdlDriverYearRespVO> getStadAdlDriverYear(@RequestParam("id") Integer id) {
        StadAdlDriverYearDO stadAdlDriverYear = stadAdlDriverYearService.getStadAdlDriverYear(id);
        return success(BeanUtils.toBean(stadAdlDriverYear, StadAdlDriverYearRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得行政审批驾驶员年龄汇总分页")
//    @PreAuthorize("@ss.hasPermission('nrv.admin:stad-adl-driver-year:query')")
    @PermitAll
    public CommonResult<PageResult<StadAdlDriverYearRespVO>> getStadAdlDriverYearPage(@Valid StadAdlDriverYearPageReqVO pageReqVO) {
        PageResult<StadAdlDriverYearDO> pageResult = stadAdlDriverYearService.getStadAdlDriverYearPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, StadAdlDriverYearRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出行政审批驾驶员年龄汇总 Excel")
    @PreAuthorize("@ss.hasPermission('nrv.admin:stad-adl-driver-year:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportStadAdlDriverYearExcel(@Valid StadAdlDriverYearPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<StadAdlDriverYearDO> list = stadAdlDriverYearService.getStadAdlDriverYearPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "行政审批驾驶员年龄汇总.xls", "数据", StadAdlDriverYearRespVO.class,
                        BeanUtils.toBean(list, StadAdlDriverYearRespVO.class));
    }

}