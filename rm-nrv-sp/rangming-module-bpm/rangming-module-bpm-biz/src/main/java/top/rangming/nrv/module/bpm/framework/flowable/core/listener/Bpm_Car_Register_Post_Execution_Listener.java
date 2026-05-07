//package top.rangming.nrv.module.bpm.framework.flowable.core.listener;
//
//import lombok.extern.slf4j.Slf4j;
//import org.flowable.engine.delegate.DelegateExecution;
//import org.springframework.stereotype.Component;
//
//import javax.annotation.Resource;
//import java.util.Map;
//
//@Component("bpm_Car_Register_Post_Execution_Listener")
//@Slf4j
//public class Bpm_Car_Register_Post_Execution_Listener {
//    @Resource
//    private CarApi carApi;
//    public void execute(DelegateExecution execution) {
//        log.info("教练车备案发起监听器！");
//
//
//        Map<String, Object> variables = execution.getVariables();
//        log.info("所有表单数据：{}", variables); // 打印所有变量，方便调试
//        Integer id = (Integer) variables.get("carlicnum");
//        log.info("教练车id：{}", id);
//
//
//        Integer syncStatus=1;
//        // 调用 SchoolApi 的 updateSchool_Register 方法
//        log.info("调用 CarApi 的 updateSchool_Register 方法");
//        carApi.updateCar_Register(id,syncStatus);
//
//    }
//}
