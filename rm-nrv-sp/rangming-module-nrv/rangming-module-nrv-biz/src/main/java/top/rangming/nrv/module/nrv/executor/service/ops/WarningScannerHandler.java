package top.rangming.nrv.module.nrv.executor.service.ops;

import lombok.extern.slf4j.Slf4j;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.ops.JobSchema;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.ops.WarningParameter;
import top.rangming.nrv.module.nrv.admin.enums.ops.WarningParameter_TypeEnum;
import top.rangming.nrv.module.nrv.admin.service.ops.IJobSchemaService;
import top.rangming.nrv.module.nrv.admin.service.ops.IWarningParameterService;
import top.rangming.nrv.module.nrv.executor.core.QuartzManager;
import top.rangming.nrv.module.nrv.executor.utils.JobUtil;
import top.rangming.nrv.module.nrv.executor.utils.ops.DateUtils;
import top.rangming.nrv.module.nrv.executor.utils.ops.EnumUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.xxl.job.core.biz.model.ReturnT;
import com.xxl.job.core.handler.annotation.XxlJob;
import org.quartz.Scheduler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.quartz.SchedulerFactoryBean;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.Objects;

@Component
@Slf4j
public class WarningScannerHandler {
   @Autowired
   private SchedulerFactoryBean schedulerFactoryBean;
   @Resource
   private IWarningParameterService warningParameterService;
   @Resource
   private IJobSchemaService jobSchemaService;
   private Scheduler sche;

   @XxlJob("warningScannerHandler")
   @TenantIgnore
   public ReturnT<String> warningScannerHandler(String params) throws Exception {
      try {
         // 查询所有任务配置
         List<JobSchema> jobSchemas = jobSchemaService.selectAll();

         // 获取当前日期、时间
         String[] dateTimeParts = DateUtils.getDateString(new Date()).split(" ");
         String nowDate = dateTimeParts[0].replace("-", "");
         String nowTime = dateTimeParts[1];

         // 查询在当前日期和时间范围内的预警参数
         List<WarningParameter> warningParameters = warningParameterService.getList(
                 new QueryWrapper<WarningParameter>()
                         .le("start_date", nowDate)
                         .ge("end_date", nowDate)
                         .le("start_time", nowTime)
                         .ge("end_time", nowTime)
         );

         // 如果有预警参数，遍历并匹配对应的 JobSchema
         for (WarningParameter warningParameter : warningParameters) {
            for (JobSchema jobSchema : jobSchemas) {
               // 根据枚举类型匹配，匹配则填充 schema
               if (Objects.equals(jobSchema.getParameterType(), warningParameter.getType())) {
                  fillSchema(jobSchema, warningParameter);
               }
            }
         }

         // 初始化 scheduler
         if (sche == null) {
            sche = schedulerFactoryBean.getScheduler();
         }

         // 扫描并更新每个任务
         for (JobSchema jobSchema : jobSchemas) {
            scanWarning(jobSchema);
            jobSchemaService.updateParamId(jobSchema);
         }

         return ReturnT.SUCCESS;

      } catch (Exception e) {
         e.printStackTrace();
         return ReturnT.FAIL;
      }
   }

   private void fillSchema(JobSchema jobSchema, WarningParameter warningParameter) {
      jobSchema.setParameterId(warningParameter.getId());
      jobSchema.setCron(JobUtil.getCorn(warningParameter.getIntervalTime()));
      jobSchema.setUpdateTime(new Date());
   }

   private void scanWarning(JobSchema jobSchema) throws ClassNotFoundException {
      if (jobSchema.getParameterId() != null) {
         if (!JobUtil.jobExist(this.sche, jobSchema.getJobName(), jobSchema.getJobGroup())) {
            QuartzManager.addJob(this.sche, jobSchema.getJobName(), jobSchema.getJobGroup(), jobSchema.getTriggerName(), jobSchema.getTriggerGroup(), Class.forName(jobSchema.getJobClass()), jobSchema.getCron(), jobSchema.getParameterId());
            log.info("schema_id：{}的定时任务添加成功。报警类型：{}，corn:{}", new Object[]{jobSchema.getId(), EnumUtil.getMsgByValue(WarningParameter_TypeEnum.class, jobSchema.getParameterType(), new String[0]), jobSchema.getCron()});
         } else {
            log.info("schema_id：{}的定时任务调用修改任务方法。报警类型：{}，corn:{}", new Object[]{jobSchema.getId(), EnumUtil.getMsgByValue(WarningParameter_TypeEnum.class, jobSchema.getParameterType(), new String[0]), jobSchema.getCron()});
            QuartzManager.modifyJobTime(this.sche, jobSchema.getTriggerName(), jobSchema.getTriggerGroup(), jobSchema.getCron());
         }
      } else if (JobUtil.jobExist(this.sche, jobSchema.getJobName(), jobSchema.getJobGroup())) {
         QuartzManager.removeJob(this.sche, jobSchema.getJobName(), jobSchema.getJobGroup(), jobSchema.getTriggerName(), jobSchema.getTriggerGroup());
         log.info("schema_id：{}的定时任务移除成功。报警类型：{}，corn:{}", new Object[]{jobSchema.getId(), EnumUtil.getMsgByValue(WarningParameter_TypeEnum.class, jobSchema.getParameterType(), new String[0]), jobSchema.getCron()});
      }

   }
}
