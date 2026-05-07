package top.rangming.nrv.module.bpm.framework.flowable.core.listener;

import top.rangming.nrv.module.nrv.api.SchoolApi;
import lombok.extern.slf4j.Slf4j;
import org.flowable.engine.delegate.DelegateExecution;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Map;

@Component("bpm_School_Register_Post_Execution_Listener")
@Slf4j
public class Bpm_School_Register_Post_Execution_Listener  {
    @Resource
    private SchoolApi schoolApi;
    public void execute(DelegateExecution execution) {
        log.info("驾校备案审批完成监听器！");


        log.info("备案申请执行监听器！");
        Map<String, Object> variables = execution.getVariables();
        log.info("所有表单数据：{}", variables); // 打印所有变量，方便调试
        Integer id = (Integer) variables.get("schoolname");
        log.info("学校id：{}", id);


        Integer syncStatus=1;
        // 调用 SchoolApi 的 updateSchool_Register 方法
        log.info("调用 SchoolApi 的 updateSchool_Register 方法");
        schoolApi.updateSchool_Register(id,syncStatus);

    }
}
