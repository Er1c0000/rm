package top.rangming.dt.dt174.controller.admin.index;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import top.rangming.dt.dt174.controller.admin.record.vo.RecordPeriodVO;
import top.rangming.dt.dt174.service.index.IndexService;
import top.rangming.dt.framework.common.pojo.CommonResult;
import top.rangming.dt.framework.tenant.core.context.TenantContextHolder;

import javax.annotation.Resource;

import static top.rangming.dt.framework.common.pojo.CommonResult.success;

@Tag(name = "首页信息展示")
@RestController
@RequestMapping("/dt/index")
@Validated
public class IndexController {
    @Resource
    private IndexService indexService;


    @PostMapping("/schoolData")
    @Operation(summary = "获取首页统计信息")
    public CommonResult<RecordPeriodVO> getSchoolData() { //用返回的学生id查详细信息
        TenantContextHolder.setIgnore(true); //避免多租户问题
            RecordPeriodVO recordPeriodVO = indexService.getSchoolData();
        return success(recordPeriodVO);
    }

}
