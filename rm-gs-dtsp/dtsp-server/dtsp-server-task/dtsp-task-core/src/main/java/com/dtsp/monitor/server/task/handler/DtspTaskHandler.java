package com.dtsp.monitor.server.task.handler;

import cn.hutool.core.util.ObjectUtil;
import com.dtsp.monitor.data.system.pub.domain.SysConfig;
import com.dtsp.monitor.data.system.pub.mapper.SysConfigMapper;
import com.dtsp.monitor.server.task.common.request.SubjectGradesRequest;
import com.dtsp.monitor.server.task.common.response.SubjectGradesResponse;
import com.dtsp.monitor.server.task.service.ISubjectGradesService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/9/26 上午9:38
 * @Version 1.0
 */
@Slf4j
@Component
public class DtspTaskHandler {

    @Autowired
    private ISubjectGradesService subjectGradesService;

    @Autowired
    private SysConfigMapper sysConfigMapper;


    /**
     * 每天1点开始执行任务
     */
    //@Scheduled(initialDelay = 1000 * 30, fixedRate = 1000 * 60 * 60 * 10)
    @Scheduled(cron = "${dtsp.task.subjectGrade}")
    public void subjectGradesTask() {

        try{
            SysConfig queryConfig = sysConfigMapper.checkConfigKeyUnique("student.subjectGrade.startTime");
            long startTime = 0;
            if(ObjectUtil.isNotEmpty(queryConfig)){
                startTime = Long.valueOf(queryConfig.getConfigValue());
            }
            long endTime = System.currentTimeMillis();
            int pageIndex = 1;
            int pageSize = 50;
            SysConfig config = sysConfigMapper.checkConfigKeyUnique("student.subjectGrade.apiUrl");
            while (true){
                SubjectGradesRequest request = new SubjectGradesRequest();
                request.setStatrtime(startTime);
                request.setEndtime(endTime);
                request.setPageindex(pageIndex);
                request.setPagesize(pageSize);

                SubjectGradesResponse response = subjectGradesService.getSubjectGrades(config, request);
                if(ObjectUtil.isEmpty(response)){
                    log.info("同步学员考试成绩失败");
                    break;
                }
                if(response.getPageindex().intValue() > response.getTotalpages().intValue()){
                    log.info("同步学员考试成绩完成");
                    //更新查询条件
                    SysConfig updateConfig = new SysConfig();
                    updateConfig.setConfigId(queryConfig.getConfigId());
                    updateConfig.setConfigValue(endTime+"");
                    sysConfigMapper.updateConfig(updateConfig);
                    break;
                }
                List<SubjectGradesResponse.SubjectGradesData> responseList = response.getDataList();
                responseList.stream().forEach(d->{
                    subjectGradesService.doSubjectGradesService(d);
                });
                pageIndex++;
            }
            log.info("批量处理完成");
        }catch (Exception e){
            log.error("处理异常：{}", e);
        }

    }

}
