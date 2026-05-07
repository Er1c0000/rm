package top.rangming.nrv.module.nrv.admin.controller.admin.operate;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import top.rangming.nrv.framework.apilog.core.annotation.ApiAccessLog;
import top.rangming.nrv.framework.common.pojo.CommonResult;
import top.rangming.nrv.framework.common.pojo.PageParam;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.util.object.BeanUtils;
import top.rangming.nrv.framework.excel.core.util.ExcelUtils;
import top.rangming.nrv.module.nrv.admin.controller.admin.operate.vo.OperatePayPageReqVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.operate.vo.OperatePayRespVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.operate.vo.OrderCompareVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.progress.vo.ProgressPageReqVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.progress.vo.ProgressRespVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.progress.ProgressDO;
import top.rangming.nrv.module.nrv.admin.service.operate.OperatePayService;
import top.rangming.nrv.module.nrv.admin.service.progress.ProgressService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import static top.rangming.nrv.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static top.rangming.nrv.framework.common.pojo.CommonResult.success;

@RestController
@RequestMapping("/nrv/operate-pay")
@Validated
public class OperatePayController {

    @Resource
    private OperatePayService operatePayService;
    @Resource
    private ProgressService progressService;


    @GetMapping("/get")
    @Operation(summary = "获得经营支付")
    @Parameter(name = "orderId", description = "订单编号", required = true, example = "17843220033544")
//    @PreAuthorize("@ss.hasPermission('nrv:operate-pay:query')")
    @PermitAll
    public CommonResult<Map<String, Object>> getoperatePay(@RequestParam("orderId") String orderId) {
        Map<String, Object> operatePay = operatePayService.getOperatePay(orderId);
        return success(operatePay);
    }

/*    @GetMapping("/page")
    @Operation(summary = "获得支付分页")
//    @PreAuthorize("@ss.hasPermission('nrv:operate-pay:query')")
    @PermitAll
    public CommonResult<PageResult<UnifiedOrderRespVO>> page(OperatePayPageReqVO reqVO) {
//        return success(operatePayService.getOperatePayPage(reqVO));
        return success(operatePayService.getUnifiedOrderPage(reqVO));//合并已支付订单和预约订单查询
    }*/

    //查询order_progress表分页
    @GetMapping("/page")
    @Operation(summary = "获得订单信息分页")
//    @PreAuthorize("@ss.hasPermission('nrv:operate-pay:query')")
    @PermitAll
    public CommonResult<PageResult<ProgressRespVO>> getProgressPage(@Valid ProgressPageReqVO pageReqVO) {
        PageResult<ProgressDO> pageResult = progressService.getProgressPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ProgressRespVO.class));
    }

    @GetMapping("/day-order-sort")
    @Operation(summary = "获得支付分页")
    @PreAuthorize("@ss.hasPermission('nrv:operate-pay:query')")
    public CommonResult<List<Map<String, Object>>> getDayOrderSort() {
        return success(operatePayService.getDayOrderSort());
    }


    @GetMapping("/dep-page")
    @Operation(summary = "获得支付分页")
//    @PreAuthorize("@ss.hasPermission('nrv:operate-pay:query')")
    @PermitAll
    public CommonResult<PageResult<OperatePayRespVO>> depPage(OperatePayPageReqVO reqVO) {
        return success(operatePayService.getOperateDepPage(reqVO));
    }

    // 根据收到的参数(licenseNo,vehicleNo,companyId,查找对应的订单分页)
    @GetMapping("/compare-page")
    @Operation(summary = "获得支付分页")
    @PermitAll
    public CommonResult<Map<String, Map<String, Map<String, List<OrderCompareVO>>>>> comparePage(OperatePayPageReqVO reqVO) {
        return success(operatePayService.getComparePage(reqVO));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出已支付订单 Excel")
    @PreAuthorize("@ss.hasPermission('nrv:operate-pay:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportAdlCompanyExcel(@Valid OperatePayPageReqVO pageReqVO,
                                      HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<OperatePayRespVO> list = operatePayService.getOperatePayPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "已支付订单.xls", "数据", OperatePayRespVO.class,
                list);
    }

}
