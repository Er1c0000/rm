package top.rangming.nrv.module.nrv.executor.utils;

import org.quartz.JobDetail;
import org.quartz.JobKey;
import org.quartz.Scheduler;
import org.quartz.SchedulerException;

public class JobUtil {
   public static boolean jobExist(Scheduler sche, String jobName, String jobGroupName) {
      boolean flag = false;

      try {
         JobKey key = new JobKey(jobName, jobGroupName);
         JobDetail jobDetail = sche.getJobDetail(key);
         if (jobDetail != null) {
            flag = true;
         }
      } catch (SchedulerException var6) {
         SchedulerException e = var6;
         e.printStackTrace();
      }

      return flag;
   }

   public static String getCorn(Integer intervalTime) {
      String corn;
      if (intervalTime == null) {
         corn = "0 */5 * * * ?";
      } else if (intervalTime == 60) {
         corn = "0 0 */1 * * ?";
      } else {
         corn = "0 */" + intervalTime + " * * * ?";
      }

      return corn;
   }

   public static Integer getMonth(String date) {
      return Integer.parseInt(date.substring(4, 6));
   }

   public static Integer getDay(String date) {
      return Integer.parseInt(date.substring(6, 8));
   }
}
