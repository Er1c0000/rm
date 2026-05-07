package com.dtsp.monitor.server.task.service;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.dtsp.monitor.base.common.core.domain.R;
import com.dtsp.monitor.data.system.pub.domain.DtSchool;
import com.dtsp.monitor.data.system.pub.domain.DtStudent;
import com.dtsp.monitor.data.system.pub.domain.DtStudentExam;
import com.dtsp.monitor.data.system.pub.domain.SysConfig;
import com.dtsp.monitor.data.system.pub.service.IDtSchoolService;
import com.dtsp.monitor.data.system.pub.service.IDtStudentExamService;
import com.dtsp.monitor.data.system.pub.service.IDtStudentService;
import com.dtsp.monitor.server.task.common.request.SubjectGradesRequest;
import com.dtsp.monitor.server.task.common.response.SubjectGradesResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/9/26 上午9:17
 * @Version 1.0
 */
@Slf4j
@Component
public class SubjectGradesServiceImpl implements ISubjectGradesService{

    @Autowired
    private IDtStudentService studentService;
    @Autowired
    private IDtStudentExamService studentExamService;
    @Autowired
    private IDtSchoolService schoolService;

    /**
     *  处理数据
     * @param data
     */
    @Async("dtspThreadPoolTaskExecutor")
    @Override
    public void doSubjectGradesService(SubjectGradesResponse.SubjectGradesData data){
        try{
            String idNo = data.getSfzmhm();
            List<DtStudent> dtStudentList = this.studentService.list(new LambdaQueryWrapper<DtStudent>()
                    .eq(DtStudent::getIdcard, idNo).orderByDesc(DtStudent::getApplydate));
            if(ObjectUtil.isNotEmpty(dtStudentList)){
                DtStudent student = dtStudentList.get(0);
                long stuId = student.getId().longValue();
                DtStudentExam dtStudentExam = new DtStudentExam();
                String inscode = student.getInscode();
                DtSchool school = this.schoolService.getOne(new LambdaQueryWrapper<DtSchool>().eq(DtSchool::getInscode, inscode));

                dtStudentExam.setStuid(stuId);
                dtStudentExam.setExamsubjectid(Long.valueOf(data.getKskm()));
                dtStudentExam.setExamscore(new BigDecimal(data.getKscj()));
                LocalDateTime dateTime = Instant.ofEpochMilli(data.getKsrq()).atZone(ZoneId.systemDefault()).toLocalDateTime();
                dtStudentExam.setExamdate(dateTime.format(DateTimeFormatter.ofPattern("yyyyMMdd")));
                if(ObjectUtil.isNotEmpty(school)) {
                    dtStudentExam.setSchoolid(school.getId());
                }
                //查询是否已经存在数据
                DtStudentExam studentExam = this.studentExamService.getOne(new LambdaQueryWrapper<DtStudentExam>()
                        .eq(DtStudentExam::getStuid, stuId));
                if(ObjectUtil.isNotEmpty(studentExam)){
                    dtStudentExam.setId(studentExam.getId());
                    //更新数据
                    this.studentExamService.updateById(dtStudentExam);
                }else{
                    dtStudentExam.setCreateTime(LocalDateTime.now());
                    //新增数据
                    this.studentExamService.save(dtStudentExam);
                }
            }else{
                log.info("系统未找到学员[{}],[{}]的对应信息，暂不处理", idNo, data.getKsxmi());
            }
        }catch (Exception e){
            log.error("处理异常：{}", e);
        }

    }


    /**
     * 获取考试信息
     * @return
     */
    @Override
    public SubjectGradesResponse getSubjectGrades(SysConfig config, SubjectGradesRequest request){

        if(ObjectUtil.isNotEmpty(config)){
            String apiUrl = config.getConfigValue() + "/api/subjectGrades/pagelist";
            String params = JSONUtil.toJsonStr(request);
            log.info("api：{}，获取学员考试成绩数据：{}", apiUrl, params);
            String result = HttpUtil.post(apiUrl, params, 30 * 1000);
            if(ObjectUtil.isNotEmpty(result)) {
                R r = JSONUtil.toBean(result, R.class);
                if(r.getCode() == 0){
                    SubjectGradesResponse response = JSONUtil.toBean(JSONUtil.toJsonStr(r.getData()), SubjectGradesResponse.class);
                    log.info("当前获取页：{}，总页数：{}，总记录数：{}", response.getPageindex(), response.getTotalpages(), response.getTotalrows());
                    return response;
                }else{
                    log.info("获取考试成功失败：{}", r.getMsg());
                }
            }else{
                log.info("获取考试成功失败：返回信息为空");
            }
        }else{
            log.info("获取考试成功失败：未配置接口地址参数");
        }
        return null;
    }

}
