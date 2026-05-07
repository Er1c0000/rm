package top.rangming.nrv.module.nrv.admin.controller.admin.passengercomplaint;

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
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;
import top.rangming.nrv.module.nrv.admin.controller.admin.passengercomplaint.vo.PassengerComplaintPageReqVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.passengercomplaint.vo.PassengerComplaintRespVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.passengercomplaint.vo.PassengerComplaintSaveReqVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.passengercomplaint.PassengerComplaintDO;
import top.rangming.nrv.module.nrv.admin.service.passengercomplaint.PassengerComplaintService;

import static top.rangming.nrv.framework.apilog.core.enums.OperateTypeEnum.*;

/**
 * 乘客投诉信息controller
 *
 * @author rena
 */
@Tag(name = "管理后台 - 乘客投诉信息")
@RestController
@RequestMapping("/nrv/passenger-complaint")
@Validated
public class PassengerComplaintController {

    @Resource
    private PassengerComplaintService passengerComplaintService;

    @PostMapping("/create")
    @Operation(summary = "创建乘客投诉信息")
    @PreAuthorize("@ss.hasPermission('rated:passenger-complaint:create')")
    public CommonResult<Long> createPassengerComplaint(@Valid @RequestBody PassengerComplaintSaveReqVO createReqVO) {
        return success(passengerComplaintService.createPassengerComplaint(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新乘客投诉信息")
    @PreAuthorize("@ss.hasPermission('rated:passenger-complaint:update')")
    public CommonResult<Boolean> updatePassengerComplaint(@Valid @RequestBody PassengerComplaintSaveReqVO updateReqVO) {
        passengerComplaintService.updatePassengerComplaint(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除乘客投诉信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('rated:passenger-complaint:delete')")
    public CommonResult<Boolean> deletePassengerComplaint(@RequestParam("id") Long id) {
        passengerComplaintService.deletePassengerComplaint(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得乘客投诉信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('rated:passenger-complaint:query')")
    public CommonResult<PassengerComplaintRespVO> getPassengerComplaint(@RequestParam("id") Long id) {
        PassengerComplaintDO passengerComplaint = passengerComplaintService.getPassengerComplaint(id);
        return success(BeanUtils.toBean(passengerComplaint, PassengerComplaintRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得乘客投诉信息分页")
    @PreAuthorize("@ss.hasPermission('rated:passenger-complaint:query')")
    public CommonResult<PageResult<PassengerComplaintRespVO>> getPassengerComplaintPage(@Valid PassengerComplaintPageReqVO pageReqVO) {
        PageResult<PassengerComplaintDO> pageResult = passengerComplaintService.getPassengerComplaintPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, PassengerComplaintRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出乘客投诉信息 Excel")
    @PreAuthorize("@ss.hasPermission('rated:passenger-complaint:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportPassengerComplaintExcel(@Valid PassengerComplaintPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<PassengerComplaintDO> list = passengerComplaintService.getPassengerComplaintPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "乘客投诉信息.xls", "数据", PassengerComplaintRespVO.class,
                        BeanUtils.toBean(list, PassengerComplaintRespVO.class));
    }

}