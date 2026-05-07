package top.rangming.nrv.module.nrv.admin.controller.admin.evaluate;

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
import top.rangming.nrv.module.nrv.admin.controller.admin.evaluate.vo.PassengerPageReqVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.evaluate.vo.PassengerRespVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.evaluate.vo.PassengerSaveReqVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.evaluate.PassengerDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.info.company.CompanyInfoDO;
import top.rangming.nrv.module.nrv.admin.service.evaluate.PassengerService;
import top.rangming.nrv.module.nrv.admin.service.info.CompanyInfoService;

import static top.rangming.nrv.framework.apilog.core.enums.OperateTypeEnum.*;


/**
 * 乘客评价信息controller
 *
 * @author rena
 */
@Tag(name = "管理后台 - 乘客评价信息")
@RestController
@RequestMapping("/nrv/passenger-comment")
@Validated
public class PassengerController {

    @Resource
    private PassengerService passengerService;
    @Resource
    private CompanyInfoService companyInfoService;

    @PostMapping("/create")
    @Operation(summary = "创建乘客评价信息")
    @PreAuthorize("@ss.hasPermission('rated:passenger:create')")
    public CommonResult<Long> createPassenger(@Valid @RequestBody PassengerSaveReqVO createReqVO) {
        return success(passengerService.createPassenger(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新乘客评价信息")
    @PreAuthorize("@ss.hasPermission('rated:passenger:update')")
    public CommonResult<Boolean> updatePassenger(@Valid @RequestBody PassengerSaveReqVO updateReqVO) {
        passengerService.updatePassenger(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除乘客评价信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('rated:passenger:delete')")
    public CommonResult<Boolean> deletePassenger(@RequestParam("id") Long id) {
        passengerService.deletePassenger(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得乘客评价信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('rated:passenger:query')")
    public CommonResult<PassengerRespVO> getPassenger(@RequestParam("id") Long id) {
        PassengerDO passenger = passengerService.getPassenger(id);
        CompanyInfoDO companyInfo = companyInfoService.getCompanyInfo(passenger.getCompanyId());
        passenger.setCompanyName(companyInfo.getCompanyNameAlias());
        return success(BeanUtils.toBean(passenger, PassengerRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得乘客评价信息分页")
    @PreAuthorize("@ss.hasPermission('rated:passenger:query')")
    public CommonResult<PageResult<PassengerRespVO>> getPassengerPage(@Valid PassengerPageReqVO pageReqVO) {
        PageResult<PassengerDO> pageResult = passengerService.getPassengerPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, PassengerRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出乘客评价信息 Excel")
    @PreAuthorize("@ss.hasPermission('rated:passenger:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportPassengerExcel(@Valid PassengerPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<PassengerDO> list = passengerService.getPassengerPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "乘客评价信息.xls", "数据", PassengerRespVO.class,
                        BeanUtils.toBean(list, PassengerRespVO.class));
    }

}