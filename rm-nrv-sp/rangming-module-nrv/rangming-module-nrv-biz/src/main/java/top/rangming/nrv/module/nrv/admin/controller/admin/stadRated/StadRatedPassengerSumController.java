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
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadRated.StadRatedPassengerSumDO;
import top.rangming.nrv.module.nrv.admin.service.stadRated.StadRatedPassengerSumService;

@Tag(name = "管理后台 - 乘客服务满意度统计")
@RestController
@RequestMapping("/nrv/stad-rated-passenger-sum")
@Validated
public class StadRatedPassengerSumController {

    @Resource
    private StadRatedPassengerSumService stadRatedPassengerSumService;

    @PostMapping("/create")
    @Operation(summary = "创建乘客服务满意度统计")
    @PreAuthorize("@ss.hasPermission('nrv:stad-rated-passenger-sum:create')")
    public CommonResult<Long> createStadRatedPassengerSum(@Valid @RequestBody StadRatedPassengerSumSaveReqVO createReqVO) {
        return success(stadRatedPassengerSumService.createStadRatedPassengerSum(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新乘客服务满意度统计")
    @PreAuthorize("@ss.hasPermission('nrv:stad-rated-passenger-sum:update')")
    public CommonResult<Boolean> updateStadRatedPassengerSum(@Valid @RequestBody StadRatedPassengerSumSaveReqVO updateReqVO) {
        stadRatedPassengerSumService.updateStadRatedPassengerSum(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除乘客服务满意度统计")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('nrv:stad-rated-passenger-sum:delete')")
    public CommonResult<Boolean> deleteStadRatedPassengerSum(@RequestParam("id") Long id) {
        stadRatedPassengerSumService.deleteStadRatedPassengerSum(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得乘客服务满意度统计")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-rated-passenger-sum:query')")
    @PermitAll
    public CommonResult<StadRatedPassengerSumRespVO> getStadRatedPassengerSum(@RequestParam("id") Long id) {
        StadRatedPassengerSumDO stadRatedPassengerSum = stadRatedPassengerSumService.getStadRatedPassengerSum(id);
        return success(BeanUtils.toBean(stadRatedPassengerSum, StadRatedPassengerSumRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得乘客服务满意度统计分页")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-rated-passenger-sum:query')")
    @PermitAll
    public CommonResult<PageResult<StadRatedPassengerSumRespVO>> getStadRatedPassengerSumPage(@Valid StadRatedPassengerSumPageReqVO pageReqVO) {
        PageResult<StadRatedPassengerSumDO> pageResult = stadRatedPassengerSumService.getStadRatedPassengerSumPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, StadRatedPassengerSumRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出乘客服务满意度统计 Excel")
    @PreAuthorize("@ss.hasPermission('nrv:stad-rated-passenger-sum:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportStadRatedPassengerSumExcel(@Valid StadRatedPassengerSumPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<StadRatedPassengerSumDO> list = stadRatedPassengerSumService.getStadRatedPassengerSumPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "乘客服务满意度统计.xls", "数据", StadRatedPassengerSumRespVO.class,
                        BeanUtils.toBean(list, StadRatedPassengerSumRespVO.class));
    }

}