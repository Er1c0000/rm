package top.rangming.nrv.module.nrv.executor.core;

import lombok.extern.slf4j.Slf4j;
import org.quartz.*;
import org.quartz.impl.triggers.CronTriggerImpl;


@Slf4j
public class QuartzManager {
   public static String JOB_GROUP_NAME = "JOB_GROUP_SYSTEM";
   public static String TRIGGER_GROUP_NAME = "TRIGGER_GROUP_SYSTEM";

   public static void addJob(Scheduler sched, String jobName, Class cls, String time) {
      try {
         JobKey jobKey = new JobKey(jobName, JOB_GROUP_NAME);
         JobDetail jobDetail = JobBuilder.newJob(cls).withIdentity(jobKey).build();
         TriggerKey triggerKey = new TriggerKey(jobName, TRIGGER_GROUP_NAME);
         Trigger trigger = TriggerBuilder.newTrigger().withIdentity(triggerKey).withSchedule(CronScheduleBuilder.cronSchedule(time)).build();
         sched.scheduleJob(jobDetail, trigger);
         if (!sched.isShutdown()) {
            sched.start();
         }

      } catch (Exception var8) {
         Exception e = var8;
         throw new RuntimeException(e);
      }
   }

   public static void addJob(Scheduler sched, String jobName, String jobGroupName, String triggerName, String triggerGroupName, Class jobClass, String time) {
      try {
         JobKey jobKey = new JobKey(jobName, jobGroupName);
         JobDetail jobDetail = JobBuilder.newJob(jobClass).withIdentity(jobKey).build();
         TriggerKey triggerKey = new TriggerKey(triggerName, triggerGroupName);
         Trigger trigger = TriggerBuilder.newTrigger().withIdentity(triggerKey).withSchedule(CronScheduleBuilder.cronSchedule(time)).build();
         System.out.println("添加任务：" + jobName + "  corn:" + time);
         sched.scheduleJob(jobDetail, trigger);
      } catch (Exception var11) {
         Exception e = var11;
         throw new RuntimeException(e);
      }
   }

   public static void addJob(Scheduler sched, String jobName, String jobGroupName, String triggerName, String triggerGroupName, Class jobClass, String time, Long paramId) {
      try {
         JobKey jobKey = new JobKey(jobName, jobGroupName);
         JobDetail jobDetail = JobBuilder.newJob(jobClass).withIdentity(jobKey).build();
         JobDataMap jobDataMap = jobDetail.getJobDataMap();
         jobDataMap.put("paramId", paramId);
         TriggerKey triggerKey = new TriggerKey(triggerName, triggerGroupName);
         Trigger trigger = TriggerBuilder.newTrigger().withIdentity(triggerKey).withSchedule(CronScheduleBuilder.cronSchedule(time)).build();
         sched.scheduleJob(jobDetail, trigger);
      } catch (Exception var13) {
         Exception e = var13;
         throw new RuntimeException(e);
      }
   }

   public static void modifyJobTime(Scheduler sched, String jobName, String time) {
      try {
         TriggerKey triggerKey = new TriggerKey(jobName, TRIGGER_GROUP_NAME);
         CronTrigger trigger = (CronTrigger)sched.getTrigger(triggerKey);
         if (trigger != null) {
            String oldTime = trigger.getCronExpression();
            if (!oldTime.equalsIgnoreCase(time)) {
               JobKey jobKey = new JobKey(jobName, JOB_GROUP_NAME);
               JobDetail jobDetail = sched.getJobDetail(jobKey);
               Class objJobClass = jobDetail.getJobClass();
               removeJob(sched, jobName);
               System.out.println("修改任务：" + jobName);
               addJob(sched, jobName, objJobClass, time);
            }

         }
      } catch (Exception var9) {
         Exception e = var9;
         throw new RuntimeException(e);
      }
   }

   public static void modifyJobTime(Scheduler sched, String triggerName, String triggerGroupName, String time) {
      try {
         TriggerKey triggerKey = new TriggerKey(triggerName, triggerGroupName);
         CronTriggerImpl trigger = (CronTriggerImpl)sched.getTrigger(triggerKey);
         if (trigger != null) {
            String oldTime = trigger.getCronExpression();
            if (!oldTime.equalsIgnoreCase(time)) {
               trigger.setCronExpression(time);
               log.info("Warning scan job（报警管理扫描） 修改触发器 " + triggerName + "  触发时间 corn:  " + time);
               sched.rescheduleJob(triggerKey, trigger);
            }

         }
      } catch (Exception var7) {
         Exception e = var7;
         throw new RuntimeException(e);
      }
   }

   public static void removeJob(Scheduler sched, String jobName) {
      try {
         TriggerKey triggerKey = new TriggerKey(jobName, TRIGGER_GROUP_NAME);
         sched.pauseTrigger(triggerKey);
         sched.unscheduleJob(triggerKey);
         JobKey jobKey = new JobKey(jobName, JOB_GROUP_NAME);
         sched.deleteJob(jobKey);
      } catch (Exception var4) {
         Exception e = var4;
         throw new RuntimeException(e);
      }
   }

   public static void removeJob(Scheduler sched, String jobName, String jobGroupName, String triggerName, String triggerGroupName) {
      try {
         TriggerKey triggerKey = new TriggerKey(triggerName, triggerGroupName);
         sched.pauseTrigger(triggerKey);
         sched.unscheduleJob(triggerKey);
         JobKey jobKey = new JobKey(jobName, jobGroupName);
         sched.deleteJob(jobKey);
         log.info("Warning scan job（报警管理扫描）移除任务 " + jobName);
      } catch (Exception var7) {
         Exception e = var7;
         throw new RuntimeException(e);
      }
   }

   public static void startJobs(Scheduler sched) {
      try {
         sched.start();
      } catch (Exception var2) {
         Exception e = var2;
         throw new RuntimeException(e);
      }
   }

   public static void shutdownJobs(Scheduler sched) {
      try {
         if (!sched.isShutdown()) {
            sched.shutdown();
         }

      } catch (Exception var2) {
         Exception e = var2;
         throw new RuntimeException(e);
      }
   }
}
