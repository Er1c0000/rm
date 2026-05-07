package top.rangming.nrv.module.nrv.admin.controller.admin.adl.vehicle;

import com.baomidou.mybatisplus.extension.plugins.handler.TableNameHandler;
import lombok.extern.slf4j.Slf4j;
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
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.io.IOException;
import java.util.stream.Collectors;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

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
import top.rangming.nrv.module.nrv.admin.controller.admin.adl.vehicle.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.adl.DriverVehicleDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.adl.driver.AdlDriverDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.adl.vehicle.AdlVehicleDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.ops.BaseInfoVehicle;
import top.rangming.nrv.module.nrv.admin.dal.mysql.operate.OperateDepartMapper;
import top.rangming.nrv.module.nrv.admin.service.adl.driver.AdlDriverService;
import top.rangming.nrv.module.nrv.admin.service.adl.vehicle.AdlVehicleService;
import top.rangming.nrv.module.nrv.admin.service.order.OrderProgressService;
//import top.rangming.nrv.module.nrv.admin.service.order.OrderProgressService;

@Tag(name = "管理后台 - 营运车辆信息")
@RestController
@RequestMapping("/nrv/adl-vehicle")
@Validated
@Slf4j
public class AdlVehicleController {

    @Resource
    private AdlVehicleService adlVehicleService;
    @Resource
    private AdlDriverService adlDriverService;
    @Resource
    private OrderProgressService orderProgressService;
    @Resource
    private OperateDepartMapper operateDepartMapper;

    @PostMapping("/create")
    @Operation(summary = "创建营运车辆信息")
    @PreAuthorize("@ss.hasPermission('nrv:adl-vehicle:create')")
    public CommonResult<Long> createAdlVehicle(@Valid @RequestBody AdlVehicleSaveReqVO createReqVO) {
        return success(adlVehicleService.createAdlVehicle(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新营运车辆信息")
    @PreAuthorize("@ss.hasPermission('nrv:adl-vehicle:update')")
    public CommonResult<Boolean> updateAdlVehicle(@Valid @RequestBody AdlVehicleSaveReqVO updateReqVO) {
        adlVehicleService.updateAdlVehicle(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除营运车辆信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('nrv:adl-vehicle:delete')")
    public CommonResult<Boolean> deleteAdlVehicle(@RequestParam("id") Long id) {
        adlVehicleService.deleteAdlVehicle(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得营运车辆信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('nrv:adl-vehicle:query')")
    public CommonResult<AdlVehicleDO> getAdlVehicle(@RequestParam("id") Long id) {
        AdlVehicleDO adlVehicle = adlVehicleService.getAdlVehicle(id);
        return success(adlVehicle);
    }

    @GetMapping("/page")
    @Operation(summary = "获得营运车辆信息分页")
    @PreAuthorize("@ss.hasPermission('nrv:adl-vehicle:query')")
    public CommonResult<PageResult<AdlVehicleRespVO>> getAdlVehiclePage(@Valid AdlVehiclePageReqVO pageReqVO) {
        PageResult<AdlVehicleDO> pageResult = adlVehicleService.getAdlVehiclePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, AdlVehicleRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出营运车辆信息 Excel")
    @PreAuthorize("@ss.hasPermission('nrv:adl-vehicle:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportAdlVehicleExcel(@Valid AdlVehiclePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<AdlVehicleDO> list = adlVehicleService.getAdlVehiclePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "营运车辆信息.xls", "数据", AdlVehicleRespVO.class,
                        BeanUtils.toBean(list, AdlVehicleRespVO.class));
    }

    @PostMapping("/get-by-plateNo")
    @Operation(summary = "获得营运车辆信息")
    @Parameter(name = "plateNo", description = "编号", required = true, example = "吉BD00769")
    @PermitAll
    public CommonResult<DriverVehicleDO> getAdlVehicleByPlateNo(@RequestBody Map<String, String> request) {
        String plateNo = request.get("plateNo");
        String month = generateCurrentMonth();
        TableNameContext.setSuffixHolder(month);
        AdlVehicleDO adlVehicle = adlVehicleService.getAdlVehicleByPlateNo(plateNo);
//        String license = orderProgressService.getLicenseIdByPlateNo(plateNo);
        String license = operateDepartMapper.getLicenseIdByPlateNo(plateNo);
//        log.info("license: {}", license);
        AdlDriverDO adlDriverDO = adlDriverService.getAdlDriverByLicenseNo(license);
//        log.info("adlDriverDO: {}", adlDriverDO);
        Long orderNum = orderProgressService.getOrderProgressNum(license);
        DriverVehicleDO driverVehicleDO = new DriverVehicleDO();
        BeanUtils.copyProperties(adlVehicle, driverVehicleDO);
        BeanUtils.copyProperties(adlDriverDO, driverVehicleDO);
        driverVehicleDO.setOrderNumber(orderNum);
        log.info("返回数据 driverVehicleDO: {}", driverVehicleDO);
        return success(driverVehicleDO);
    }

    private String generateCurrentMonth() {
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH) + 1; // 月份从0开始，需要+1
        return String.format("%d%02d", year, month);
    }

    @GetMapping("/qrcode")
    @Operation(summary = "创建车辆静态")
//    @PreAuthorize("@ss.hasPermission('nrv:adl-vehicle:create')")
    @PermitAll
    @TenantIgnore
    public CommonResult<String> getAdlVehicleQR(@RequestParam String id) throws Exception {
        return success(adlVehicleService.getVehicleQR(id));
    }


    @GetMapping("/stats")
    @Operation(summary = "获得营运车辆信息统计信息")
//    @PreAuthorize("@ss.hasPermission('nrv:adl-vehicle:query')")
    @PermitAll
    public CommonResult<Map<String, Long>> getVehicleStats() {
        return success(adlVehicleService.getVehicleStats());
    }


    @GetMapping("/downloadZip")
//    @PreAuthorize("@ss.hasPermission('nrv:adl-vehicle:query')")
    @PermitAll
    public void downloadZip(@RequestParam String vehicleNos, HttpServletResponse response) throws IOException {
        List<String> vehicleNoList = Arrays.asList(vehicleNos.split(","));
        List<String> urls = new ArrayList<>();
        for (String vehicleNo : vehicleNoList) {
            String url = adlVehicleService.getVehicleQR(vehicleNo);
            urls.add(url);
        }

        String zipName = "车辆二维码.zip";
        response.setContentType("application/zip");
        // 方式1: RFC 5987, 兼容性好
        String encodedFileName = URLEncoder.encode(zipName, "UTF-8").replaceAll("\\+", "%20");
        response.setHeader("Content-Disposition",
                "attachment; filename*=UTF-8''" + encodedFileName);
        try (ZipOutputStream zos = new ZipOutputStream(response.getOutputStream())) {
            for(String url: urls) {
                String filename = url.substring(url.lastIndexOf("/") + 1);
                filename = filename.replace("carQR-", "");
                filename = filename.substring(0, filename.indexOf("_"));
                byte[] imageBytes = downloadImage(url);
                ZipEntry entry = new ZipEntry(filename + ".jpg");
                zos.putNextEntry(entry);
                zos.write(imageBytes);
                zos.closeEntry();
            }
            zos.finish();
        }
    }

    private byte[] downloadImage(String imageUrl) {
        try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
            URL url = new URL(imageUrl);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setConnectTimeout(5000);
            conn.setReadTimeout(5000);
            try (InputStream in = conn.getInputStream()) {
                byte[] buffer = new byte[1024];
                int len;
                while ((len = in.read(buffer)) != -1) {
                    baos.write(buffer, 0, len);
                }
            }
            return baos.toByteArray();
        } catch (IOException e) {
            e.printStackTrace(); // 这里不要抛出，让外层逻辑决定是否跳过
            return null;
        }
    }

    @PostMapping("/scanVehicelNo")
    @Operation(summary = "获得营运车辆信息统计信息")
//    @PreAuthorize("@ss.hasPermission('nrv:adl-vehicle:query')")
    @PermitAll
    public CommonResult<String> scanVehicelNo(@RequestBody String imageBase64) {
        return success(adlVehicleService.scanVehicelNo(imageBase64));
    }

}