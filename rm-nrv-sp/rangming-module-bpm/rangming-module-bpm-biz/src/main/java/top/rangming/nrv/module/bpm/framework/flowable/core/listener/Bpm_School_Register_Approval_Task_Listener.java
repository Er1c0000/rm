package top.rangming.nrv.module.bpm.framework.flowable.core.listener;
import top.rangming.nrv.module.nrv.api.SchoolApi;
import lombok.extern.slf4j.Slf4j;
import org.flowable.task.service.delegate.DelegateTask;
import org.flowable.engine.delegate.TaskListener;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Map;

@Component("bpm_School_Register_Approval_Task_Listener")
@Slf4j
public class Bpm_School_Register_Approval_Task_Listener implements TaskListener {

    @Resource
    private SchoolApi schoolApi;
    @Override
    public void notify(DelegateTask delegateTask) {
        log.info("驾校备案审批完成监听器！");
        log.info(delegateTask.getEventName());
        log.info(delegateTask.getTaskDefinitionKey());
        log.info(delegateTask.getProcessInstanceId());
        log.info(delegateTask.getProcessDefinitionId());
        log.info(delegateTask.getAssignee());
        Map<String, Object> variables = delegateTask.getVariables();
        log.info("所有表单数据：{}", variables); // 打印所有变量，方便调试
//        String schoolname = (String) variables.get("schoolname");
        Integer id= (Integer) variables.get("schoolname");
        log.info("学校id：{}", id);


        //获得当前流程的填写表单的数据

         Integer syncStatus=2;
        if (true) {
            // 调用 SchoolApi 的 updateSchool_Register 方法
            log.info("调用 SchoolApi 的 updateSchool_Register 方法");
            schoolApi.updateSchool_Register(id,syncStatus);
        }
//         实现任务监听逻辑
    }
}


