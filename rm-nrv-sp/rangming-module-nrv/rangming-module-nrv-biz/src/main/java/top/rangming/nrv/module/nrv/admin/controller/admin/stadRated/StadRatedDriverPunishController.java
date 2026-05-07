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
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadRated.StadRatedDriverPunishDO;
import top.rangming.nrv.module.nrv.admin.service.stadRated.StadRatedDriverPunishService;

@Tag(name = "管理后台 - 驾驶员处罚信息统计")
@RestController
@RequestMapping("/nrv/stad-rated-driver-punish")
@Validated
public class StadRatedDriverPunishController {

    @Resource
    private StadRatedDriverPunishService stadRatedDriverPunishService;

    @PostMapping("/create")
    @Operation(summary = "创建驾驶员处罚信息统计")
    @PreAuthorize("@ss.hasPermission('nrv:stad-rated-driver-punish:create')")
    public CommonResult<Long> createStadRatedDriverPunish(@Valid @RequestBody StadRatedDriverPunishSaveReqVO createReqVO) {
        return success(stadRatedDriverPunishService.createStadRatedDriverPunish(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新驾驶员处罚信息统计")
    @PreAuthorize("@ss.hasPermission('nrv:stad-rated-driver-punish:update')")
    public CommonResult<Boolean> updateStadRatedDriverPunish(@Valid @RequestBody StadRatedDriverPunishSaveReqVO updateReqVO) {
        stadRatedDriverPunishService.updateStadRatedDriverPunish(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除驾驶员处罚信息统计")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('nrv:stad-rated-driver-punish:delete')")
    public CommonResult<Boolean> deleteStadRatedDriverPunish(@RequestParam("id") Long id) {
        stadRatedDriverPunishService.deleteStadRatedDriverPunish(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得驾驶员处罚信息统计")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-rated-driver-punish:query')")
    @PermitAll
    public CommonResult<StadRatedDriverPunishRespVO> getStadRatedDriverPunish(@RequestParam("id") Long id) {
        StadRatedDriverPunishDO stadRatedDriverPunish = stadRatedDriverPunishService.getStadRatedDriverPunish(id);
        return success(BeanUtils.toBean(stadRatedDriverPunish, StadRatedDriverPunishRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得驾驶员处罚信息统计分页")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-rated-driver-punish:query')")
    @PermitAll
    public CommonResult<PageResult<StadRatedDriverPunishRespVO>> getStadRatedDriverPunishPage(@Valid StadRatedDriverPunishPageReqVO pageReqVO) {
        PageResult<StadRatedDriverPunishDO> pageResult = stadRatedDriverPunishService.getStadRatedDriverPunishPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, StadRatedDriverPunishRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出驾驶员处罚信息统计 Excel")
    @PreAuthorize("@ss.hasPermission('nrv:stad-rated-driver-punish:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportStadRatedDriverPunishExcel(@Valid StadRatedDriverPunishPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<StadRatedDriverPunishDO> list = stadRatedDriverPunishService.getStadRatedDriverPunishPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "驾驶员处罚信息统计.xls", "数据", StadRatedDriverPunishRespVO.class,
                        BeanUtils.toBean(list, StadRatedDriverPunishRespVO.class));
    }

}