package com.dtsp.monitor.server.web.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.dtsp.monitor.base.common.utils.StringUtils;
import com.dtsp.monitor.base.rabbitmq.sender.RabbitSender;
import com.dtsp.monitor.data.system.pub.domain.*;
import com.dtsp.monitor.data.system.pub.enums.CheckStatus;
import com.dtsp.monitor.data.system.pub.enums.SyncStatus;
import com.dtsp.monitor.data.system.pub.service.*;
import com.dtsp.monitor.server.web.common.enums.ResponseCode;
import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.request.GraduationRequest;
import com.dtsp.monitor.server.web.request.StageTrainningRequest;
import com.dtsp.monitor.server.web.response.RecordarryResponse;
import com.dtsp.monitor.server.web.response.StagetrainningtimereviewResponse;
import com.dtsp.monitor.server.web.service.StagetrainningtimeService;
import org.apache.commons.collections.CollectionUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.*;

/**
 * @Author tangziya
 * @Date: 2024-07-09
 * @Description:
 */
@Service
public class StagetrainningtimeServiceImpl implements StagetrainningtimeService {
    private static final Logger logger = LoggerFactory.getLogger(CharStandardServiceImpl.class);
    @Autowired
    private IDtTeachSubjectService teachSubjectService;
    @Autowired
    private IDtSchoolService schoolService;
    @Autowired
    private IDtStudentService studentService;
    @Autowired
    private IDtTeachRecorddtlService teachRecorddtlService;
    @Autowired
    private IDtStudentGraduateService studentGraduateService;
    @Resource
    private RabbitSender rabbitSender;

    @Override
    public RestResult stagetrainningtime(StageTrainningRequest stageTrainningRequest) {
        logger.info("阶段培训记录上报信息接口：{}", JSONObject.toJSONString(stageTrainningRequest));
        DtSchool oldDtSchool = schoolService.queryByInscode(stageTrainningRequest.getInscode());
        if (Objects.isNull(oldDtSchool)) {
            return RestResult.fail(ResponseCode.SCHOO_NOT_EXIST);
        }
        if (!CheckStatus.CHECKED.getCode().equals(oldDtSchool.getCheckStatus())) {
            return RestResult.fail(ResponseCode.SCHOO_NOT_CHECKED_STATUS);
        }
        if (!SyncStatus.COMPLETE.getCode().equals(oldDtSchool.getSyncStatus())) {
            return RestResult.fail(ResponseCode.SCHOO_NOT_COMPLETE_STATUS);
        }
        DtStudent oldStudent = studentService.queryByStunum(stageTrainningRequest.getStunum());
        if (Objects.isNull(oldStudent)) {
            return RestResult.fail(ResponseCode.STUDENT_NOT_EXIST);
        }
        DtTeachSubject teachSubject = teachSubjectService.queryTeachSubject(stageTrainningRequest.getStunum(), stageTrainningRequest.getSubject());
        if (Objects.nonNull(teachSubject)) {
            return RestResult.fail(ResponseCode.STAGE_REPEAT);
        }
        DtTeachSubject subject = this.initDtTeachSubject(oldDtSchool, oldStudent, stageTrainningRequest);
        int i = teachSubjectService.insertDtTeachSubject(subject);
        rabbitSender.sendToStagetrainningQueue(JSONObject.toJSONString(subject));
        if (i > 0) {
            return RestResult.success();
        } else {
            return RestResult.fail(ResponseCode.FAILED);
        }
    }

    private DtTeachSubject initDtTeachSubject(DtSchool oldDtSchool, DtStudent oldStudent, StageTrainningRequest stageTrainningRequest) {
        DtTeachSubject subject = new DtTeachSubject();
        subject.setInscode(stageTrainningRequest.getInscode());
        subject.setSchoolName(oldDtSchool.getSchoolname());
        subject.setStunum(stageTrainningRequest.getStunum());
        subject.setStudentName(oldStudent.getStudentName());
        subject.setIdcard(oldStudent.getIdcard());
        subject.setSubject(stageTrainningRequest.getSubject());
        subject.setTotaltime(stageTrainningRequest.getTotaltime());
        subject.setVehicletime(stageTrainningRequest.getVehicletime());
        subject.setClasstime(stageTrainningRequest.getClasstime());
        subject.setSimulatortime(stageTrainningRequest.getSimulatortime());
        subject.setNetworktime(stageTrainningRequest.getNetworktime());
        subject.setDuration(Integer.toString(stageTrainningRequest.getDuration()));
        subject.setExamresult(stageTrainningRequest.getExamresult());
        if (Objects.nonNull(stageTrainningRequest.getMileage())) {
            subject.setMileage(stageTrainningRequest.getMileage().toString());
        }
        if (Objects.nonNull(stageTrainningRequest.getPdfid())) {
            subject.setPdfid(Long.toString(stageTrainningRequest.getPdfid()));
        }
        subject.setEsignature(stageTrainningRequest.getEsignature());
        subject.setRectype(stageTrainningRequest.getRectype().toString());
        subject.setRecArray(JSONObject.toJSONString(stageTrainningRequest.getRecarray()));
        subject.setTeachtype(oldStudent.getTraintype());
        subject.setCreateTime(LocalDateTime.now());
        subject.setCreateBy("sys");
        return subject;
    }


    @Override
    public RestResult<StagetrainningtimereviewResponse> stagetrainningtimereview(String stunum, Integer subject) {
        logger.info("阶段学时审核结果查询信息接口：stunum={},subject={}", stunum, subject);
        DtTeachSubject teachSubject = teachSubjectService.queryTeachSubject(stunum, subject);
        if (Objects.isNull(teachSubject)) {
            return RestResult.fail(ResponseCode.STAGE_NOT_EXIST);
        }
        StagetrainningtimereviewResponse response = new StagetrainningtimereviewResponse();
        response.setSubject(teachSubject.getSubject());
        response.setValid(teachSubject.getValid());
        if (StringUtils.isNotEmpty(teachSubject.getValidTime())) {
            response.setValidtime(Integer.parseInt(teachSubject.getValidTime()));
        }
        if (StringUtils.isNotEmpty(teachSubject.getNeedFulTime())) {
            response.setNeedfultime(Integer.parseInt(teachSubject.getNeedFulTime()));
        }
        if (StringUtils.isNotEmpty(teachSubject.getDuration())) {
            response.setDuration(Integer.parseInt(teachSubject.getDuration()));
        }
        if (StringUtils.isNotEmpty(teachSubject.getPdfid())) {
            response.setPdfid(Long.parseLong(teachSubject.getPdfid()));
        }
        if (StringUtils.isNotEmpty(teachSubject.getTotalInvalidTime())) {
            response.setTotalinvalidtime(Integer.parseInt(teachSubject.getTotalInvalidTime()));
        }
        if (StringUtils.isNotEmpty(teachSubject.getRecArray())) {
            String recArray = teachSubject.getRecArray().replace("[", "").replace("]", "");
            String[] recnumss = recArray.split(",");
            if (recnumss.length > 0) {
                List<DtTeachRecorddtl> list = teachRecorddtlService.queryTeachRecorddtlList(teachSubject.getStunum(), Arrays.asList(recnumss));
                if (CollectionUtils.isNotEmpty(list)) {
                    List<RecordarryResponse> recordarry = new ArrayList<>();
                    list.forEach(dtl -> {
                                RecordarryResponse dtlResponse = new RecordarryResponse();
                                dtlResponse.setRnum(dtl.getRecnum());
                                dtlResponse.setReason(dtl.getReasondesc());
                                recordarry.add(dtlResponse);
                            }
                    );
                    response.setRecordarry(recordarry);
                }
            }
        }
        response.setEsignature(teachSubject.getEsignature());
        return RestResult.success(response);
    }

    @Override
    public RestResult graduation(GraduationRequest graduationRequest) {
        logger.info("结业信息接口：{}", JSONObject.toJSONString(graduationRequest));
        DtStudent oldStudent = studentService.queryByStunum(graduationRequest.getStunum());
        if (Objects.isNull(oldStudent)) {
            return RestResult.fail(ResponseCode.STUDENT_NOT_EXIST);
        }
        DtStudentGraduate graduate = new DtStudentGraduate();
        graduate.setInscode(oldStudent.getInscode());
        graduate.setSchoolName(oldStudent.getSchoolName());
        graduate.setStunum(graduationRequest.getStunum());
        graduate.setStudentName(oldStudent.getStudentName());
        graduate.setAutinscode(graduationRequest.getAutinscode());
        graduate.setGracertnum(graduationRequest.getGracertnum());
        graduate.setGrantdate(graduationRequest.getGrantdate());
        if (Objects.nonNull(graduationRequest.getPdfid())) {
            graduate.setPdfid(graduationRequest.getPdfid().toString());
        }
        graduate.setEsignature(graduationRequest.getEsignature());
        graduate.setCreateTime(LocalDateTime.now());
        graduate.setCreateBy("sys");
        int i = studentGraduateService.insertDtStudentGraduate(graduate);
        DtStudent update = new DtStudent();
        update.setId(oldStudent.getId());
        update.setStatus(5);
        studentService.updateDtStudent(update);
        if (i > 0) {
            return RestResult.success();
        } else {
            return RestResult.fail(ResponseCode.FAILED);
        }
    }
}
