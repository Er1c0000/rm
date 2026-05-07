package top.rangming.nrv.module.bpm.service.copy;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSON;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.ObjectMapper;
import top.rangming.nrv.framework.common.exception.ServiceException;
import top.rangming.nrv.module.bpm.dal.dataobject.copy.BpmCopyRecord;
import top.rangming.nrv.module.bpm.dal.dataobject.definition.BpmFormDO;
import top.rangming.nrv.module.bpm.dal.dataobject.definition.BpmProcessDefinitionInfoDO;
import top.rangming.nrv.module.bpm.dal.mysql.copy.CopyRecordMapper;
import top.rangming.nrv.module.bpm.dal.mysql.definition.BpmFormMapper;
import top.rangming.nrv.module.bpm.dal.mysql.definition.BpmProcessDefinitionInfoMapper;
import lombok.extern.slf4j.Slf4j;
import org.flowable.engine.IdentityService;
import org.flowable.engine.ProcessEngine;
import org.flowable.engine.RepositoryService;
import org.flowable.engine.repository.Deployment;
import org.flowable.engine.repository.Model;
import org.flowable.engine.repository.ProcessDefinition;
import org.flowable.identitylink.api.IdentityLinkType;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@Transactional
public class Tenant1BatchCopyServiceImpl implements Tenant1BatchCopyService {
    @Autowired
    private RepositoryService repositoryService;
    @Autowired
    private BpmFormMapper formMapper;
    @Autowired
    private JdbcTemplate jdbcTemplate;
    @Autowired
    private CopyRecordMapper copyRecordMapper;
    @Autowired
    private BpmProcessDefinitionInfoMapper bpmProcessDefinitionInfoMapper;
    @Qualifier("processEngine")
    @Autowired
    private ProcessEngine processEngine;


    @Override
    public void batchCopyProcess(List<String> processDefIds, List<String> targetTenants, String operator,Long contactUserId) {
        log.info(String.valueOf(contactUserId));
        // 验证流程定义
        List<ProcessDefinition> validDefs = new ArrayList<>();
        for (String defId : processDefIds) {
            ProcessDefinition def = repositoryService.createProcessDefinitionQuery()
                    .processDefinitionId(defId)
                    .processDefinitionTenantId("1")
                    .singleResult();
            if (def == null) {
                throw new ServiceException(500,"流程定义ID为" + defId + "不存在或不属于租户1");
            }

//            Integer isCopyable = jdbcTemplate.queryForObject(
//                    "SELECT is_copyable FROM ACT_RE_PROCDEF WHERE ID_ = ?",
//                    Integer.class,
//                    defId
//            );
//            if (isCopyable != 1) {
//                throw new ServiceException(500,"流程定义ID为" + defId + "不允许复制");
//            }
            validDefs.add(def);
        }

        // 批量复制
        Date now = new Date();
        for (String targetTenant : targetTenants) {
            for (ProcessDefinition def : validDefs) {
                // 部署副本
                Deployment deployment = repositoryService.createDeployment()
                        .tenantId(targetTenant)
                        .name(def.getName() + "_copy")
                        .category(def.getCategory()) // 关键：同步原流程的category
                        .addInputStream(def.getResourceName(),
                                repositoryService.getResourceAsStream(def.getDeploymentId(), def.getResourceName()))
                        .deploy();

                // 更新来源标识
                List<ProcessDefinition> newDefs = repositoryService.createProcessDefinitionQuery()
                        .deploymentId(deployment.getId())
                        .list();
                newDefs.forEach(d -> jdbcTemplate.update(
                        "UPDATE ACT_RE_PROCDEF SET source_tenant_Id = '1', CATEGORY_ = ? WHERE ID_ = ?",
                        def.getCategory(), // 原流程的category
                        d.getId()
                ));


                // 1. 查询原流程定义的扩展信息（租户1）
                BpmProcessDefinitionInfoDO sourceInfo = bpmProcessDefinitionInfoMapper.selectByProcessDefinitionId(def.getId());


                // --------------------------
                // 新增：复制模型到目标租户（关键步骤）
                // --------------------------
                if (sourceInfo != null && StrUtil.isNotBlank(sourceInfo.getModelId())) {
                    // 3.1 获取源租户（1）的模型
                    Model sourceModel = repositoryService.getModel(sourceInfo.getModelId());
                    if (sourceModel != null) {
                        // 3.2 创建目标租户的新模型
                        Model newModel = repositoryService.newModel();
                        // 复制源模型的核心属性（排除ID、租户ID等）
                        newModel.setName(sourceModel.getName() ); // 模型名称加后缀
                        newModel.setKey(sourceModel.getKey()); // 保持模型Key一致
                        newModel.setCategory(sourceModel.getCategory()); // 同步分类
                        newModel.setTenantId(targetTenant); // 目标租户ID
                        newModel.setDeploymentId(deployment.getId()); // 关联当前部署ID
                        newModel.setVersion(sourceModel.getVersion());
                        // 处理 META_INFO 中的 managerUserIds
                        // 处理 META_INFO 中的 managerUserIds
                        String metaInfo = sourceModel.getMetaInfo();
                        if (StrUtil.isNotBlank(metaInfo)) {
                            try {

                                if (contactUserId != null) {
                                    // 动态构建替换字符串
                                    String replacement = "\"managerUserIds\":[" + contactUserId + "]";
                                    // 使用正则表达式替换
                                    String regex = "\"managerUserIds\"\\s*:\\s*\\[[^\\]]*\\]";
                                    String newMetaInfo = metaInfo.replaceAll(regex, replacement);
                                    newModel.setMetaInfo(newMetaInfo);
                                } else {
                                    log.warn("租户 {} 的联系人ID为空，使用原始元数据", targetTenant);
                                    newModel.setMetaInfo(metaInfo);
                                }
                            } catch (Exception e) {
                                log.error("替换 META_INFO 失败: {}", e.getMessage(), e);
                                // 替换失败时使用原始元数据
                                newModel.setMetaInfo(metaInfo);
                            }
                        } else {
                            newModel.setMetaInfo(metaInfo);
                        }


                        // 3.3 保存新模型到目标租户
                        repositoryService.saveModel(newModel);

                        // 3.4 复制模型的XML内容（如果存在）
                        byte[] modelEditorSource = repositoryService.getModelEditorSource(sourceModel.getId());
                        if (modelEditorSource != null) {
                            repositoryService.addModelEditorSource(newModel.getId(), modelEditorSource);
                        }
                        // 2. 复制扩展信息到目标租户
                        BpmProcessDefinitionInfoDO targetInfo = new BpmProcessDefinitionInfoDO();
                        BeanUtils.copyProperties(sourceInfo, targetInfo, "id", "processDefinitionId", "tenantId","modelId");
                        targetInfo.setProcessDefinitionId(newDefs.get(0).getId()); // 关联新流程定义ID
                        targetInfo.setTenantId(targetTenant); // 设置目标租户
                        targetInfo.setModelId(newModel.getId());
                        // 关键：替换管理用户和创建者为165租户的167用户
                        List<Long> managerUserList1 = new ArrayList<>();
                                    // 2. 将 167 转换为 Long 类型并添加到集合中（注意 167L 表示 Long 类型）
                        managerUserList1.add(contactUserId);
                                    // 3. 传入 set 方法

                        targetInfo.setManagerUserIds(managerUserList1); // 直接设置目标用户ID（若多用户用逗号分隔）

                        bpmProcessDefinitionInfoMapper.insert(targetInfo); // 插入目标租户的扩展表
                    }
                    log.info("复制模型成功，目标租户：{}", targetTenant);
                }






                // 记录操作
                BpmCopyRecord record = new BpmCopyRecord();
                record.setTenantId(1);
                record.setTargetTenant(Integer.valueOf(targetTenant));
                record.setDefinitionType("PROCESS");
                record.setDefinitionId(def.getId());
                record.setDefinitionName(def.getName());
                record.setCopyTime(now);
                record.setOperator(operator);
                copyRecordMapper.insert(record);


            }
            log.info("复制流程定义成功，目标租户：{}", targetTenant);


        }
    }
    @Override
    public void batchCopyForm(List<Long> formIds, List<String> targetTenants, String operator) {
        // 验证表单定义
        List<BpmFormDO> validForms = new ArrayList<>();
        for (Long formId : formIds) {
            BpmFormDO form = formMapper.selectById(formId);
            if (form == null || !"1".equals(form.getTenantId())) {
                throw new ServiceException(500,"表单ID为" + formId + "不存在或不属于租户1");
            }
//            if (form.getIsCopyable() != 1) {
//                throw new ServiceException(500,"表单ID为" + formId + "不允许复制");
//            }
            validForms.add(form);
        }

        // 批量复制
        Date now = new Date();
        LocalDateTime now1 = LocalDateTime.now();
        for (String targetTenant : targetTenants) {
            for (BpmFormDO form : validForms) {
                BpmFormDO copyForm = new BpmFormDO();
                BeanUtils.copyProperties(form, copyForm, "id", "tenantId", "sourceTenantId", "createTime");
                copyForm.setTenantId(targetTenant);
                copyForm.setName(form.getName() );
                copyForm.setSourceTenantId("1");
//                copyForm.setIsCopyable(0);
                copyForm.setCreateTime(now1);
                formMapper.insert(copyForm);

                // 记录操作
                BpmCopyRecord record = new BpmCopyRecord();
                record.setTenantId(1);
                record.setTargetTenant(Integer.valueOf(targetTenant));
                record.setDefinitionType("FORM");
                record.setDefinitionId(form.getId().toString());
                record.setDefinitionName(form.getName());
                record.setCopyTime(now);
                record.setOperator(operator);
                copyRecordMapper.insert(record);
            }
        }
    }
}
