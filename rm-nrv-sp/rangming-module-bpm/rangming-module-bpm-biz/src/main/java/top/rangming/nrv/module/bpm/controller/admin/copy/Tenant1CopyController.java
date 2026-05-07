package top.rangming.nrv.module.bpm.controller.admin.copy;

import top.rangming.nrv.framework.common.exception.ServiceException;
import top.rangming.nrv.framework.common.pojo.CommonResult;
import top.rangming.nrv.framework.security.core.util.SecurityFrameworkUtils;
import top.rangming.nrv.module.bpm.controller.admin.copy.vo.BpmCopyRecordVO;
import top.rangming.nrv.module.bpm.dal.dataobject.copy.BpmCopyRecord;
import top.rangming.nrv.module.bpm.dal.mysql.copy.CopyRecordMapper;
import top.rangming.nrv.module.bpm.dal.mysql.definition.BpmFormMapper;
import top.rangming.nrv.module.bpm.service.copy.Tenant1BatchCopyService;
import top.rangming.nrv.module.bpm.service.copy.dto.BatchFormCopyDTO;
import top.rangming.nrv.module.bpm.service.copy.dto.BatchProcessCopyDTO;
import top.rangming.nrv.module.system.api.tenant.Tenant1Api;

import top.rangming.nrv.module.system.api.tenant.dto.TenantRespDTO;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.flowable.engine.RepositoryService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;
@Slf4j
@RestController
@RequestMapping("/bpm/tenant1/copy")
//@PreAuthorize("hasRole('TENANT1_ADMIN')")
public class Tenant1CopyController {
    @Autowired
    private Tenant1BatchCopyService batchCopyService;

    @Autowired
    private RepositoryService repositoryService;
    @Autowired
    private BpmFormMapper formMapper;
    @Autowired
    private JdbcTemplate jdbcTemplate;
    @Autowired
    private CopyRecordMapper copyRecordMapper;

    @Autowired
    private Tenant1Api tenant1Api;


    /*
     批量复制流程定义和表单定义
     */
    @PostMapping("/batch/process")
    public CommonResult<String> batchCopyProcess(@Valid @RequestBody BatchProcessCopyDTO dto) {
        String operator = SecurityFrameworkUtils.getLoginUserNickname();
        List<String> tenantList = dto.getTargetTenants();
        String targetTenant=tenantList.get(0);
        // 调用 Feign 接口
        CommonResult<TenantRespDTO> result = tenant1Api.getTenant(Long.valueOf(targetTenant));
        log.info("请求system模块传回的参数为"+result);
        // 从响应中提取 contactUserId
        Long contactUserId = null;
        if (result != null && result.isSuccess() && result.getData() != null) {
            contactUserId = result.getData().getContactUserId();
        }
        log.info("目标租户对应的管理员id为"+String.valueOf(contactUserId));
        try {
            batchCopyService.batchCopyProcess(dto.getProcessDefIds(), dto.getTargetTenants(), operator,contactUserId);
            return CommonResult.success("流程定义批量复制成功");
        } catch (ServiceException e) {
            return CommonResult.error(e.getCode(), e.getMessage());
        } catch (Exception e) {
            return CommonResult.error( 500, "复制失败：" + e.getMessage());
        }
    }
    @PostMapping("/batch/form")
    public CommonResult<String> batchCopyForm(@Valid @RequestBody BatchFormCopyDTO dto) {
        String operator = SecurityFrameworkUtils.getLoginUserNickname();
        try {
            batchCopyService.batchCopyForm(dto.getFormIds(), dto.getTargetTenants(), operator);
            return CommonResult.success("表单定义批量复制成功");
        } catch (ServiceException e) {
            return CommonResult.error(e.getCode(), e.getMessage());
        } catch (Exception e) {
            return CommonResult.error( 500, "复制失败：" + e.getMessage());
        }
    }
    //前端获取可复制的流程定义和表单定义
//    @GetMapping("/process-defs")
//    public CommonResult<List<BpmProcessDefinitionRespVO>> getCopyableProcessDefs() {
//        // 获取1租户下所有的流程定义
//        List<ProcessDefinition> defs = repositoryService.createProcessDefinitionQuery()
//                .processDefinitionTenantId("1")
//                .list();
//        // 转换成VO并过滤出可复制的定义
//        List<BpmProcessDefinitionRespVO> result = defs.stream()
//                .map(def -> {
//                    BpmProcessDefinitionRespVO vo = new BpmProcessDefinitionRespVO();
//                    vo.setId(def.getId());
//                    vo.setName(def.getName());
//                    vo.setKey(def.getKey());
//                    // 查询并设置是否可复制
//                    Integer isCopyable = jdbcTemplate.queryForObject(
//                            "SELECT is_copyable FROM ACT_RE_PROCDEF WHERE ID_ = ?",
//                            Integer.class, def.getId()
//                    );
//                    vo.setIsCopyable(isCopyable != null && isCopyable == 1 ? 1 : 0);
//                    return vo;
//                })
//                .filter(vo -> vo.getIsCopyable() == 1) // 只保留可复制的记录
//                .collect(Collectors.toList());
//        return CommonResult.success(result);
//    }
//    @GetMapping("/form-defs")
//    public CommonResult<List<BpmFormRespVO>> getCopyableFormDefs() {
//        List<BpmFormDO> forms = formMapper.selectList(new QueryWrapper<>(BpmFormDO.class).eq("tenant_id", "1"));
//        List<BpmFormRespVO> result = forms.stream().map(form -> {
//            BpmFormRespVO vo = new BpmFormRespVO();
//            vo.setId(form.getId());
//            vo.setName(form.getName());
//            vo.setIsCopyable(form.getIsCopyable() == 1 ? 1:0);
//            return vo;
//        }).collect(Collectors.toList());
//        return CommonResult.success(result);
//    }


    //向前端提供可复制的租户
//    @GetMapping("/tenants")
//    public CommonResult<List<TenantDO>> getTenants() {
//        List<TenantDO> tenants = tenantApi.getTenantIds(new QueryWrapper<Tenant>().ne("id", "tenant1"));
//        List<TenantVO> result = tenants.stream().map(tenant -> {
//            TenantVO vo = new TenantVO();
//            vo.setId(tenant.getId());
//            vo.setName(tenant.getName());
//            return vo;
//        }).collect(Collectors.toList());
//        return CommonResult.success(result);
//    }



//提供租户 1 批量复制流程 / 表单定义的操作记录查询功能，支持分页和条件筛选
    @GetMapping("/records")
    public CommonResult<IPage<BpmCopyRecordVO>> getCopyRecords(
            @RequestParam(required = false) String targetTenant,
            @RequestParam(required = false) String definitionType,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {

        IPage<BpmCopyRecord> page = copyRecordMapper.selectPage(
                new Page<>(pageNum, pageSize),
                new QueryWrapper<BpmCopyRecord>()
                        .eq("tenant_Id", "1")
                        .like(StringUtils.hasText(targetTenant), "target_tenant", targetTenant)
                        .eq(StringUtils.hasText(definitionType), "definition_type", definitionType)
                        .orderByDesc("copy_time")
        );

        return CommonResult.success(page.convert(record -> {
            BpmCopyRecordVO vo = new BpmCopyRecordVO();
            BeanUtils.copyProperties(record, vo);
            return vo;
        }));
    }
}