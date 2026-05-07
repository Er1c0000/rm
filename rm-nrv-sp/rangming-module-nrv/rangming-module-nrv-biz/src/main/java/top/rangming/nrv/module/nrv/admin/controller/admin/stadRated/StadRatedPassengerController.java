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
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadRated.StadRatedPassengerDO;
import top.rangming.nrv.module.nrv.admin.service.stadRated.StadRatedPassengerService;

@Tag(name = "管理后台 - 乘客评价信息")
@RestController
@RequestMapping("/nrv/stad-rated-passenger")
@Validated
public class StadRatedPassengerController {

    @Resource
    private StadRatedPassengerService stadRatedPassengerService;

    @PostMapping("/create")
    @Operation(summary = "创建乘客评价信息")
    @PreAuthorize("@ss.hasPermission('nrv:stad-rated-passenger:create')")
    public CommonResult<Long> createStadRatedPassenger(@Valid @RequestBody StadRatedPassengerSaveReqVO createReqVO) {
        return success(stadRatedPassengerService.createStadRatedPassenger(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新乘客评价信息")
    @PreAuthorize("@ss.hasPermission('nrv:stad-rated-passenger:update')")
    public CommonResult<Boolean> updateStadRatedPassenger(@Valid @RequestBody StadRatedPassengerSaveReqVO updateReqVO) {
        stadRatedPassengerService.updateStadRatedPassenger(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除乘客评价信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('nrv:stad-rated-passenger:delete')")
    public CommonResult<Boolean> deleteStadRatedPassenger(@RequestParam("id") Long id) {
        stadRatedPassengerService.deleteStadRatedPassenger(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得乘客评价信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-rated-passenger:query')")
    @PermitAll
    public CommonResult<StadRatedPassengerRespVO> getStadRatedPassenger(@RequestParam("id") Long id) {
        StadRatedPassengerDO stadRatedPassenger = stadRatedPassengerService.getStadRatedPassenger(id);
        return success(BeanUtils.toBean(stadRatedPassenger, StadRatedPassengerRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得乘客评价信息分页")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-rated-passenger:query')")
    @PermitAll
    public CommonResult<PageResult<StadRatedPassengerRespVO>> getStadRatedPassengerPage(@Valid StadRatedPassengerPageReqVO pageReqVO) {
        PageResult<StadRatedPassengerDO> pageResult = stadRatedPassengerService.getStadRatedPassengerPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, StadRatedPassengerRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出乘客评价信息 Excel")
    @PreAuthorize("@ss.hasPermission('nrv:stad-rated-passenger:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportStadRatedPassengerExcel(@Valid StadRatedPassengerPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<StadRatedPassengerDO> list = stadRatedPassengerService.getStadRatedPassengerPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "乘客评价信息.xls", "数据", StadRatedPassengerRespVO.class,
                        BeanUtils.toBean(list, StadRatedPassengerRespVO.class));
    }

}