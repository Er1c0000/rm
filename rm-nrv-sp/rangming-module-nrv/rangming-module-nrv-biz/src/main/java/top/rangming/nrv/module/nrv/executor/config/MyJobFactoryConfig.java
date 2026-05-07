package top.rangming.nrv.module.nrv.executor.config;

import top.rangming.nrv.module.nrv.executor.core.MyJobFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.quartz.SchedulerFactoryBean;

@Configuration
@EnableScheduling
public class MyJobFactoryConfig {
   @Bean
   public MyJobFactory getMyJobFactory() {
      return new MyJobFactory();
   }

   @Bean
   public SchedulerFactoryBean getSchedulerFactoryBean(MyJobFactory jobFactory) {
      SchedulerFactoryBean schedulerFactoryBean = new SchedulerFactoryBean();
      schedulerFactoryBean.setJobFactory(jobFactory);
      return schedulerFactoryBean;
   }
}
