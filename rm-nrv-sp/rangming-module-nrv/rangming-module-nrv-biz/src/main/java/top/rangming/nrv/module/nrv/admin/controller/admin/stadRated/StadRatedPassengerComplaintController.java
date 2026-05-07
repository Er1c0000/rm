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
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadRated.StadRatedPassengerComplaintDO;
import top.rangming.nrv.module.nrv.admin.service.stadRated.StadRatedPassengerComplaintService;

@Tag(name = "管理后台 - 乘客投诉信息")
@RestController
@RequestMapping("/nrv/stad-rated-passenger-complaint")
@Validated
public class StadRatedPassengerComplaintController {

    @Resource
    private StadRatedPassengerComplaintService stadRatedPassengerComplaintService;

    @PostMapping("/create")
    @Operation(summary = "创建乘客投诉信息")
    @PreAuthorize("@ss.hasPermission('nrv:stad-rated-passenger-complaint:create')")
    public CommonResult<Long> createStadRatedPassengerComplaint(@Valid @RequestBody StadRatedPassengerComplaintSaveReqVO createReqVO) {
        return success(stadRatedPassengerComplaintService.createStadRatedPassengerComplaint(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新乘客投诉信息")
    @PreAuthorize("@ss.hasPermission('nrv:stad-rated-passenger-complaint:update')")
    public CommonResult<Boolean> updateStadRatedPassengerComplaint(@Valid @RequestBody StadRatedPassengerComplaintSaveReqVO updateReqVO) {
        stadRatedPassengerComplaintService.updateStadRatedPassengerComplaint(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除乘客投诉信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('nrv:stad-rated-passenger-complaint:delete')")
    public CommonResult<Boolean> deleteStadRatedPassengerComplaint(@RequestParam("id") Long id) {
        stadRatedPassengerComplaintService.deleteStadRatedPassengerComplaint(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得乘客投诉信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-rated-passenger-complaint:query')")
    @PermitAll
    public CommonResult<StadRatedPassengerComplaintRespVO> getStadRatedPassengerComplaint(@RequestParam("id") Long id) {
        StadRatedPassengerComplaintDO stadRatedPassengerComplaint = stadRatedPassengerComplaintService.getStadRatedPassengerComplaint(id);
        return success(BeanUtils.toBean(stadRatedPassengerComplaint, StadRatedPassengerComplaintRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得乘客投诉信息分页")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-rated-passenger-complaint:query')")
    @PermitAll
    public CommonResult<PageResult<StadRatedPassengerComplaintRespVO>> getStadRatedPassengerComplaintPage(@Valid StadRatedPassengerComplaintPageReqVO pageReqVO) {
        PageResult<StadRatedPassengerComplaintDO> pageResult = stadRatedPassengerComplaintService.getStadRatedPassengerComplaintPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, StadRatedPassengerComplaintRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出乘客投诉信息 Excel")
    @PreAuthorize("@ss.hasPermission('nrv:stad-rated-passenger-complaint:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportStadRatedPassengerComplaintExcel(@Valid StadRatedPassengerComplaintPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<StadRatedPassengerComplaintDO> list = stadRatedPassengerComplaintService.getStadRatedPassengerComplaintPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "乘客投诉信息.xls", "数据", StadRatedPassengerComplaintRespVO.class,
                        BeanUtils.toBean(list, StadRatedPassengerComplaintRespVO.class));
    }

}