package top.rangming.nrv.module.nrv.admin.controller.admin.adl.driver;

import org.springframework.beans.factory.annotation.Value;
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
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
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

import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;
import top.rangming.nrv.module.nrv.admin.config.TableNameContext;
import top.rangming.nrv.module.nrv.admin.controller.admin.adl.driver.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.adl.DriverVehicleDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.adl.driver.AdlDriverDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.adl.vehicle.AdlVehicleDO;
import top.rangming.nrv.module.nrv.admin.service.adl.driver.AdlDriverService;
import top.rangming.nrv.module.nrv.admin.service.adl.vehicle.AdlVehicleService;
import top.rangming.nrv.module.nrv.admin.service.order.OrderProgressService;
import top.rangming.nrv.module.nrv.admin.util.qr.QRUtil;

@Tag(name = "管理后台 - 驾驶员信息")
@RestController
@RequestMapping("/nrv/adl-driver")
@Validated
public class AdlDriverController {

    @Resource
    private AdlDriverService adlDriverService;
    @Resource
    private AdlVehicleService adlVehicleService;
    @Resource
    private OrderProgressService orderProgressService;


    @PostMapping("/create")
    @Operation(summary = "创建驾驶员信息")
    @PreAuthorize("@ss.hasPermission('nrv:adl-driver:create')")
    public CommonResult<Long> createAdlDriver(@Valid @RequestBody AdlDriverSaveReqVO createReqVO) {
        return success(adlDriverService.createAdlDriver(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新驾驶员信息")
    @PreAuthorize("@ss.hasPermission('nrv:adl-driver:update')")
    public CommonResult<Boolean> updateAdlDriver(@Valid @RequestBody AdlDriverSaveReqVO updateReqVO) {
        adlDriverService.updateAdlDriver(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除驾驶员信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('nrv:adl-driver:delete')")
    public CommonResult<Boolean> deleteAdlDriver(@RequestParam("id") Long id) {
        adlDriverService.deleteAdlDriver(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得驾驶员信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('nrv:adl-driver:query')")
    public CommonResult<AdlDriverDO> getAdlDriver(@RequestParam("id") Long id) {
        AdlDriverDO adlDriver = adlDriverService.getAdlDriver(id);
        return success(adlDriver);
    }

    @GetMapping("/page")
    @Operation(summary = "获得驾驶员信息分页")
    @PreAuthorize("@ss.hasPermission('nrv:adl-driver:query')")
    public CommonResult<PageResult<AdlDriverRespVO>> getAdlDriverPage(@Valid AdlDriverPageReqVO pageReqVO) {
        PageResult<AdlDriverDO> pageResult = adlDriverService.getAdlDriverPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, AdlDriverRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出驾驶员信息 Excel")
    @PreAuthorize("@ss.hasPermission('nrv:adl-driver:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportAdlDriverExcel(@Valid AdlDriverPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<AdlDriverDO> list = adlDriverService.getAdlDriverPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "驾驶员信息.xls", "数据", AdlDriverRespVO.class,
                        BeanUtils.toBean(list, AdlDriverRespVO.class));
    }

    @PostMapping("/get-by-idcardNo")
    @Operation(summary = "获得一车一码")
    @Parameter(name = "idcardNo", description = "编号", required = true, example = "吉A123457")
    @PermitAll
    public CommonResult<DriverVehicleDO> getAdlVehicleByPlateNo(@RequestBody Map<String, String> request) {
        String idcardNo = request.get("idcardNo");
        TableNameContext.setSuffixHolder("202508");
        AdlDriverDO adlDriverDO = adlDriverService.getAdlDriverByLicenseNo(idcardNo);
        String plateNo = orderProgressService.getPlateNoByLicenseId(idcardNo);
        AdlVehicleDO adlVehicle = adlVehicleService.getAdlVehicleByPlateNo(plateNo);
        Long orderNum = orderProgressService.getOrderProgressNum(idcardNo);
        DriverVehicleDO driverVehicleDO = new DriverVehicleDO();
        BeanUtils.copyProperties(adlVehicle, driverVehicleDO);
        BeanUtils.copyProperties(adlDriverDO, driverVehicleDO);
        driverVehicleDO.setOrderNumber(orderNum);
        return success(driverVehicleDO);
    }

    @GetMapping("/stats")
    @Operation(summary = "获得驾驶员信息")
    @PreAuthorize("@ss.hasPermission('nrv:adl-driver:query')")
    public CommonResult<Map<String, Long>> getDriverStats() {
        return success(adlDriverService.getDriverStats());
    }

}