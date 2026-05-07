package top.rangming.nrv.module.nrv.admin.controller.admin.stadRated;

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

import top.rangming.nrv.module.nrv.admin.controller.admin.stadRated.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadRated.StadRatedDriverDO;
import top.rangming.nrv.module.nrv.admin.service.stadRated.StadRatedDriverService;

@Tag(name = "管理后台 - 驾驶员信誉信息统计")
@RestController
@RequestMapping("/nrv/stad-rated-driver")
@Validated
public class StadRatedDriverController {

    @Resource
    private StadRatedDriverService stadRatedDriverService;

    @PostMapping("/create")
    @Operation(summary = "创建驾驶员信誉信息统计")
    @PreAuthorize("@ss.hasPermission('nrv:stad-rated-driver:create')")
    public CommonResult<Long> createStadRatedDriver(@Valid @RequestBody StadRatedDriverSaveReqVO createReqVO) {
        return success(stadRatedDriverService.createStadRatedDriver(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新驾驶员信誉信息统计")
    @PreAuthorize("@ss.hasPermission('nrv:stad-rated-driver:update')")
    public CommonResult<Boolean> updateStadRatedDriver(@Valid @RequestBody StadRatedDriverSaveReqVO updateReqVO) {
        stadRatedDriverService.updateStadRatedDriver(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除驾驶员信誉信息统计")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('nrv:stad-rated-driver:delete')")
    public CommonResult<Boolean> deleteStadRatedDriver(@RequestParam("id") Long id) {
        stadRatedDriverService.deleteStadRatedDriver(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得驾驶员信誉信息统计")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-rated-driver:query')")
    @PermitAll
    public CommonResult<StadRatedDriverRespVO> getStadRatedDriver(@RequestParam("id") Long id) {
        StadRatedDriverDO stadRatedDriver = stadRatedDriverService.getStadRatedDriver(id);
        return success(BeanUtils.toBean(stadRatedDriver, StadRatedDriverRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得驾驶员信誉信息统计分页")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-rated-driver:query')")
    @PermitAll
    public CommonResult<PageResult<StadRatedDriverRespVO>> getStadRatedDriverPage(@Valid StadRatedDriverPageReqVO pageReqVO) {
        PageResult<StadRatedDriverDO> pageResult = stadRatedDriverService.getStadRatedDriverPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, StadRatedDriverRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出驾驶员信誉信息统计 Excel")
    @PreAuthorize("@ss.hasPermission('nrv:stad-rated-driver:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportStadRatedDriverExcel(@Valid StadRatedDriverPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<StadRatedDriverDO> list = stadRatedDriverService.getStadRatedDriverPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "驾驶员信誉信息统计.xls", "数据", StadRatedDriverRespVO.class,
                        BeanUtils.toBean(list, StadRatedDriverRespVO.class));
    }

}