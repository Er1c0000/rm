package top.rangming.dt.module.dt.controller.admin.car;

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

import top.rangming.dt.framework.common.pojo.PageParam;
import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.framework.common.pojo.CommonResult;
import top.rangming.dt.framework.common.util.object.BeanUtils;
import static top.rangming.dt.framework.common.pojo.CommonResult.success;

import top.rangming.dt.framework.excel.core.util.ExcelUtils;

import top.rangming.dt.framework.apilog.core.annotation.ApiAccessLog;
import static top.rangming.dt.framework.apilog.core.enums.OperateTypeEnum.*;

import top.rangming.dt.module.dt.controller.admin.car.vo.*;
import top.rangming.dt.module.dt.controller.admin.coach.vo.CoachPageReqVO;
import top.rangming.dt.module.dt.controller.admin.coach.vo.CoachRespVO;
import top.rangming.dt.module.dt.dal.dataobject.car.CarDO;
import top.rangming.dt.module.dt.dal.dataobject.coach.CoachDO;
import top.rangming.dt.module.dt.dal.dataobject.school.SchoolDO;
import top.rangming.dt.module.dt.service.car.CarService;
import top.rangming.dt.module.dt.service.school.SchoolService;

@Tag(name = "管理后台 - 车辆信息")
@RestController
@RequestMapping("/dt168/car")
@Validated
public class CarController {

    @Resource
    private CarService carService;

    @Resource
    private SchoolService schoolService;

    @PostMapping("/create")
    @Operation(summary = "创建车辆信息")
//    @PreAuthorize("@ss.hasPermission('dt:car:create')")
    @PermitAll
    public CommonResult<Integer> createCar(@Valid @RequestBody CarSaveReqVO createReqVO) {
        String schoolName = createReqVO.getSchoolName();
        SchoolDO school = schoolService.getByName(schoolName);
        String creditcode = school.getCreditcode();
        //将creditcode封装到reqVO中去

        createReqVO.setCreditcode(creditcode);
        return success(carService.createCar(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新车辆信息")
    @PreAuthorize("@ss.hasPermission('dt:car:update')")
    public CommonResult<Boolean> updateCar(@Valid @RequestBody CarSaveReqVO updateReqVO) {
        carService.updateCar(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除车辆信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('dt:car:delete')")
    public CommonResult<Boolean> deleteCar(@RequestParam("id") Integer id) {
        carService.deleteCar(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得车辆信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('dt:car:query')")
    @PermitAll
    public CommonResult<CarRespVO> getCar(@RequestParam("id") Integer id) {
        CarDO car = carService.getCar(id);
        return success(BeanUtils.toBean(car, CarRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得车辆信息分页")
//    @PreAuthorize("@ss.hasPermission('dt:car:query')")
    @PermitAll
    public CommonResult<PageResult<CarRespVO>> getCarPage(@Valid CarPageReqVO pageReqVO) {
        PageResult<CarDO> pageResult = carService.getCarPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CarRespVO.class));
    }

    @GetMapping("/pageJX")

    @Operation(summary = "获得车辆信息分页")
//    @PreAuthorize("@ss.hasPermission('dt:car:query')")

    @PermitAll
    public CommonResult<PageResult<CarRespVO>> getCarPage(@RequestParam("schoolName") String schoolName) {
        //1、根据schoolName查询驾校的creditcode
        String creditcode = schoolService.getByName(schoolName).getCreditcode();
        //2、根据creditcode查询对应的教练员列表
        CarPageReqVO pageReqVO = new CarPageReqVO();
        pageReqVO.setCreditcode(creditcode);
        PageResult<CarDO> pageResult = carService.getCarPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CarRespVO.class));
    }


    @GetMapping("/select")
    @Operation(summary = "远程数据查询车辆信息")
    @PreAuthorize("@ss.hasPermission('dt:car:query')")
    public CommonResult<PageResult<CarSelectRespVO>> getCarSelect(@Valid CarPageReqVO pageReqVO) {
        PageResult<CarDO> pageResult = carService.getCarPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CarSelectRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出车辆信息 Excel")
    @PreAuthorize("@ss.hasPermission('dt:car:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportCarExcel(@Valid CarPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CarDO> list = carService.getCarPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "车辆信息.xls", "数据", CarRespVO.class,
                        BeanUtils.toBean(list, CarRespVO.class));
    }

    //请求发送creditcode，和车牌还licnum,找到是否有该驾校
    @GetMapping("/getCarByCreditCodeAndLicensePlate")
    @Operation(summary = "获得车辆信息")
    @PermitAll
    public Integer getCarByCreditCodeAndLicnum(
            @RequestParam("creditcode") String creditcode,
            @RequestParam("licnum") String licnum){
        Integer count = carService.getCarByCreditCodeAndLicnum(creditcode, licnum);
        return count;
    }

}