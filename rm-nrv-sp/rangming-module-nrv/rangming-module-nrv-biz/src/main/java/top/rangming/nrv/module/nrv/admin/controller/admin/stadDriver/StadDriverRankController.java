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
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadDriver.StadDriverRankDO;
import top.rangming.nrv.module.nrv.admin.service.stadDriver.StadDriverRankService;

@Tag(name = "管理后台 - 从业人员月排名")
@RestController
@RequestMapping("/nrv/stad-driver-rank")
@Validated
public class StadDriverRankController {

    @Resource
    private StadDriverRankService stadDriverRankService;

    @PostMapping("/create")
    @Operation(summary = "创建从业人员月排名")
    @PreAuthorize("@ss.hasPermission('nrv:stad-driver-rank:create')")
    public CommonResult<Integer> createStadDriverRank(@Valid @RequestBody StadDriverRankSaveReqVO createReqVO) {
        return success(stadDriverRankService.createStadDriverRank(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新从业人员月排名")
    @PreAuthorize("@ss.hasPermission('nrv:stad-driver-rank:update')")
    public CommonResult<Boolean> updateStadDriverRank(@Valid @RequestBody StadDriverRankSaveReqVO updateReqVO) {
        stadDriverRankService.updateStadDriverRank(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除从业人员月排名")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('nrv:stad-driver-rank:delete')")
    public CommonResult<Boolean> deleteStadDriverRank(@RequestParam("id") Integer id) {
        stadDriverRankService.deleteStadDriverRank(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得从业人员月排名")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-driver-rank:query')")
    @PermitAll
    public CommonResult<StadDriverRankRespVO> getStadDriverRank(@RequestParam("id") Integer id) {
        StadDriverRankDO stadDriverRank = stadDriverRankService.getStadDriverRank(id);
        return success(BeanUtils.toBean(stadDriverRank, StadDriverRankRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得从业人员月排名分页")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-driver-rank:query')")
    @PermitAll
    public CommonResult<PageResult<StadDriverRankRespVO>> getStadDriverRankPage(@Valid StadDriverRankPageReqVO pageReqVO) {
        PageResult<StadDriverRankDO> pageResult = stadDriverRankService.getStadDriverRankPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, StadDriverRankRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出从业人员月排名 Excel")
    @PreAuthorize("@ss.hasPermission('nrv:stad-driver-rank:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportStadDriverRankExcel(@Valid StadDriverRankPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<StadDriverRankDO> list = stadDriverRankService.getStadDriverRankPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "从业人员月排名.xls", "数据", StadDriverRankRespVO.class,
                        BeanUtils.toBean(list, StadDriverRankRespVO.class));
    }

}