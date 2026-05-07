package top.rangming.nrv.module.system.api.customcategory;

import top.rangming.nrv.framework.common.pojo.CommonResult;
import top.rangming.nrv.module.system.api.customcategory.dto.Customcategoryvalue;
import top.rangming.nrv.module.system.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;


import javax.validation.Valid;
import java.util.*;

import static top.rangming.nrv.framework.common.pojo.CommonResult.success;


@FeignClient(name = ApiConstants.NAME) // ① @FeignClient 注解
@Tag(name = "RPC 服务 - 自定义分类")
public interface CustomcategoryvaluesApi {


    String PREFIX = ApiConstants.PREFIX + "/customcategory";


    @GetMapping(PREFIX + "/list")
    @Operation(summary = "通过dataIds集合 查询对应业务表中对应数据记录的自定义分类值列表")
    @Parameter(name = "dataIds", description = "业务表数据记录集合", example = "2,3", required = true)
    List<Customcategoryvalue> getCustomcategoryvaluesByDataIds(@RequestParam("dataIds") Collection<Long> dataIds,
                                                               @RequestParam("serviceTableName") String serviceTableName);

    @PostMapping(PREFIX + "/creat")
    @Operation(summary = "通过dataIds集合 查询对应业务表中对应数据记录的自定义分类值列表")
    @Parameter(name = "customcategoryvalueList", description = "自定义分类值列表", example = "2,3", required = true)
    void createCustomcategoryvalues(List<Customcategoryvalue> customcategoryvalueList);

}
