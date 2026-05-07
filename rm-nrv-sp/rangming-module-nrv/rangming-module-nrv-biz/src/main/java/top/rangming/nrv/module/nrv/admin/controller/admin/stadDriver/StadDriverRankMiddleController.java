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
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadDriver.StadDriverRankMiddleDO;
import top.rangming.nrv.module.nrv.admin.service.stadDriver.StadDriverRankMiddleService;

@Tag(name = "管理后台 - 从业人员月排名中间处理")
@RestController
@RequestMapping("/nrv/stad-driver-rank-middle")
@Validated
public class StadDriverRankMiddleController {

    @Resource
    private StadDriverRankMiddleService stadDriverRankMiddleService;

    @PostMapping("/create")
    @Operation(summary = "创建从业人员月排名中间处理")
    @PreAuthorize("@ss.hasPermission('nrv:stad-driver-rank-middle:create')")
    public CommonResult<Integer> createStadDriverRankMiddle(@Valid @RequestBody StadDriverRankMiddleSaveReqVO createReqVO) {
        return success(stadDriverRankMiddleService.createStadDriverRankMiddle(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新从业人员月排名中间处理")
    @PreAuthorize("@ss.hasPermission('nrv:stad-driver-rank-middle:update')")
    public CommonResult<Boolean> updateStadDriverRankMiddle(@Valid @RequestBody StadDriverRankMiddleSaveReqVO updateReqVO) {
        stadDriverRankMiddleService.updateStadDriverRankMiddle(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除从业人员月排名中间处理")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('nrv:stad-driver-rank-middle:delete')")
    public CommonResult<Boolean> deleteStadDriverRankMiddle(@RequestParam("id") Integer id) {
        stadDriverRankMiddleService.deleteStadDriverRankMiddle(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得从业人员月排名中间处理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-driver-rank-middle:query')")
    @PermitAll
    public CommonResult<StadDriverRankMiddleRespVO> getStadDriverRankMiddle(@RequestParam("id") Integer id) {
        StadDriverRankMiddleDO stadDriverRankMiddle = stadDriverRankMiddleService.getStadDriverRankMiddle(id);
        return success(BeanUtils.toBean(stadDriverRankMiddle, StadDriverRankMiddleRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得从业人员月排名中间处理分页")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-driver-rank-middle:query')")
    @PermitAll
    public CommonResult<PageResult<StadDriverRankMiddleRespVO>> getStadDriverRankMiddlePage(@Valid StadDriverRankMiddlePageReqVO pageReqVO) {
        PageResult<StadDriverRankMiddleDO> pageResult = stadDriverRankMiddleService.getStadDriverRankMiddlePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, StadDriverRankMiddleRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出从业人员月排名中间处理 Excel")
    @PreAuthorize("@ss.hasPermission('nrv:stad-driver-rank-middle:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportStadDriverRankMiddleExcel(@Valid StadDriverRankMiddlePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<StadDriverRankMiddleDO> list = stadDriverRankMiddleService.getStadDriverRankMiddlePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "从业人员月排名中间处理.xls", "数据", StadDriverRankMiddleRespVO.class,
                        BeanUtils.toBean(list, StadDriverRankMiddleRespVO.class));
    }

}