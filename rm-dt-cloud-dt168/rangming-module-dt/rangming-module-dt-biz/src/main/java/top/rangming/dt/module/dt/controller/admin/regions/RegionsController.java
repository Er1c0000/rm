package top.rangming.dt.module.dt.controller.admin.regions;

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

import top.rangming.dt.module.dt.controller.admin.coach.vo.CoachPageReqVO;
import top.rangming.dt.module.dt.controller.admin.coach.vo.CoachRespVO;
import top.rangming.dt.module.dt.controller.admin.regions.vo.*;
import top.rangming.dt.module.dt.dal.dataobject.coach.CoachDO;
import top.rangming.dt.module.dt.dal.dataobject.regions.RegionsDO;
import top.rangming.dt.module.dt.dal.dataobject.school.SchoolDO;
import top.rangming.dt.module.dt.service.regions.RegionsService;
import top.rangming.dt.module.dt.service.school.SchoolService;

@Tag(name = "管理后台 - 驾校教学区域")
@RestController
@RequestMapping("/dt168/regions")
@Validated
public class RegionsController {

    @Resource
    private RegionsService regionsService;

    @Resource
    private SchoolService schoolService;

    @PostMapping("/create")
    @Operation(summary = "创建驾校教学区域")
    @PreAuthorize("@ss.hasPermission('dt:regions:create')")
    public CommonResult<Integer> createRegions(@Valid @RequestBody RegionsSaveReqVO createReqVO) {
        String schoolName = createReqVO.getSchoolName();
        SchoolDO school = schoolService.getByName(schoolName);
        String creditcode = school.getCreditcode();
        //将creditcode封装到reqVO中去

        createReqVO.setCreditcode(creditcode);
        return success(regionsService.createRegions(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新驾校教学区域")
    @PreAuthorize("@ss.hasPermission('dt:regions:update')")
    public CommonResult<Boolean> updateRegions(@Valid @RequestBody RegionsSaveReqVO updateReqVO) {
        regionsService.updateRegions(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除驾校教学区域")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('dt:regions:delete')")
    public CommonResult<Boolean> deleteRegions(@RequestParam("id") Integer id) {
        regionsService.deleteRegions(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得驾校教学区域")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('dt:regions:query')")
    @PermitAll
    public CommonResult<RegionsRespVO> getRegions(@RequestParam("id") Integer id) {
        RegionsDO regions = regionsService.getRegions(id);
        return success(BeanUtils.toBean(regions, RegionsRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得驾校教学区域分页")
    //@PreAuthorize("@ss.hasPermission('dt:regions:query')")
    @PermitAll
    public CommonResult<PageResult<RegionsRespVO>> getRegionsPage(@Valid RegionsPageReqVO pageReqVO) {
        PageResult<RegionsDO> pageResult = regionsService.getRegionsPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, RegionsRespVO.class));
    }

    @GetMapping("/pageJX")
    @Operation(summary = "获得驾校教学区域分页")
    //@PreAuthorize("@ss.hasPermission('dt:regions:query')")

    @PermitAll
    public CommonResult<PageResult<RegionsRespVO>> getRegionsPage(@RequestParam("schoolName") String schoolName) {
        //1、根据schoolName查询驾校的creditcode
        String creditcode = schoolService.getByName(schoolName).getCreditcode();
        //2、根据creditcode查询对应的教练员列表
        RegionsPageReqVO pageReqVO = new RegionsPageReqVO();
        pageReqVO.setCreditcode(creditcode);
        PageResult<RegionsDO> pageResult = regionsService.getRegionsPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, RegionsRespVO.class));
    }




    @GetMapping("/export-excel")
    @Operation(summary = "导出驾校教学区域 Excel")
    @PreAuthorize("@ss.hasPermission('dt:regions:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportRegionsExcel(@Valid RegionsPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<RegionsDO> list = regionsService.getRegionsPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "驾校教学区域.xls", "数据", RegionsRespVO.class,
                        BeanUtils.toBean(list, RegionsRespVO.class));
    }

}