package com.dtsp.monitor.server.web.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONObject;
import com.dtsp.monitor.base.common.utils.StringUtils;
import com.dtsp.monitor.base.rabbitmq.sender.RabbitSender;
import com.dtsp.monitor.data.system.pub.domain.*;
import com.dtsp.monitor.data.system.pub.enums.Busistatus;
import com.dtsp.monitor.data.system.pub.enums.CheckStatus;
import com.dtsp.monitor.data.system.pub.enums.SyncStatus;
import com.dtsp.monitor.data.system.pub.service.*;
import com.dtsp.monitor.data.system.pub.utils.DateUtils;
import com.dtsp.monitor.server.web.common.enums.ResponseCode;
import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.request.ClassRecordRequest;
import com.dtsp.monitor.server.web.request.TrainimginfoRequest;
import com.dtsp.monitor.server.web.request.VideoRecordRequest;
import com.dtsp.monitor.server.web.service.ClassService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

/**
 * @Author tangziya
 * @Date: 2024-07-02
 * @Description:
 */
@Service
public class ClassServiceImpl implements ClassService {

    private static final Logger logger = LoggerFactory.getLogger(ClassServiceImpl.class);
    @Autowired
    private IDtTeachRecorddtlService recorddtlService;
    @Autowired
    private IDtSchoolService schoolService;
    @Autowired
    private IDtCoachService coachService;
    @Autowired
    private IDtTrainimgInfoService trainimgInfoService;
    @Autowired
    private IDtVideoRecordService videoRecordService;
    @Resource
    private RabbitSender rabbitSender;

    @Override
    public RestResult classrecord(ClassRecordRequest request) {
        logger.info("电子教学日志接口：{}", JSONObject.toJSONString(request));
        //判断培训时长是否与培训开始时间和结束时间相等

        Long gatTime = DateUtils.getExamValidtime(request.getStarttime(), request.getEndtime(), DateUtils.FORMAT_YMDHMS);
        /*if (!StringUtils.equals(gatTime.toString(), request.getDuration())) {
            return RestResult.fail(ResponseCode.CLASS_DURATION_NOT_EQU);
        }*/
        if (gatTime.longValue() < Long.parseLong(request.getDuration())) {
            return RestResult.fail(ResponseCode.CLASS_DURATION_NOT_EQU);
        }
        DtSchool dtSchool = schoolService.queryByInscode(request.getInscode());
        if (Objects.isNull(dtSchool)) {
            return RestResult.fail(ResponseCode.SCHOO_NOT_EXIST);
        }
        if (!CheckStatus.CHECKED.getCode().equals(dtSchool.getCheckStatus())) {
            return RestResult.fail(ResponseCode.SCHOO_NOT_CHECKED_STATUS);
        }
        if (!SyncStatus.COMPLETE.getCode().equals(dtSchool.getSyncStatus())) {
            return RestResult.fail(ResponseCode.SCHOO_NOT_COMPLETE_STATUS);
        }
        if (Busistatus.OPEN.getCode().intValue() != dtSchool.getBusistatus().intValue()) {
            return RestResult.fail(ResponseCode.SCHOO_NOT_OPEN_STATUS);
        }
        DtTeachRecorddtl dtl = initTeachRecorddtl(request);
        //教练员的违规处理包括“停训”、“加入黑名单”操作后，
        //该教练员带教的学员学时信息不能上传至监管平台。
        //科目二和科目三需要教练
        if (StringUtils.isNotEmpty(request.getCoachnum())) {
            DtCoach coach = coachService.queryByCoachnum(request.getCoachnum());
            if (Objects.isNull(coach)) {
                return RestResult.fail(ResponseCode.COACH_NOT_EXIST);
            }
            logger.info("电子教学日志接口,coach：{}", JSONObject.toJSONString(coach));
            if (Busistatus.OPEN.getCode().intValue() != coach.getBusistatus().intValue()) {
                return RestResult.fail(ResponseCode.COACH_NOT_OPEN_STATUS);
            }
            dtl.setCoachName(coach.getCoachName());
        }

        DtTeachRecorddtl query = new DtTeachRecorddtl();
        query.setStunum(request.getStunum());
        query.setRecnum(request.getRecnum());
        List<DtTeachRecorddtl> recorddtlList = this.recorddtlService.selectDtTeachRecorddtlList(query);
        int i = 0;
        if(ObjectUtil.isNotEmpty(recorddtlList)){
            dtl.setId(recorddtlList.get(0).getId());
            i = recorddtlService.updateDtTeachRecorddtl(dtl);
        }else{
            i = recorddtlService.insertDtTeachRecorddtl(dtl);
        }

        rabbitSender.sendToClassRecordQueue(JSONObject.toJSONString(dtl));
        if (i > 0) {
            return RestResult.success();
        } else {
            return RestResult.fail(ResponseCode.FAILED);
        }
    }

    @Override
    public RestResult trainimginfo(TrainimginfoRequest trainimginfoRequest) {
        logger.info("培训过程图片资料信息接口：{}", JSONObject.toJSONString(trainimginfoRequest));
        DtSchool dtSchool = schoolService.queryByInscode(trainimginfoRequest.getInscode());
        if (Objects.isNull(dtSchool)) {
            return RestResult.fail(ResponseCode.SCHOO_NOT_EXIST);
        }
        DtTrainimgInfo info = new DtTrainimgInfo();
        info.setInscode(trainimginfoRequest.getInscode());
        info.setStunum(trainimginfoRequest.getStunum());
        info.setCoachnum(trainimginfoRequest.getCoachnum());
        info.setSubjcode(trainimginfoRequest.getSubjcode());
        info.setPlatnum(trainimginfoRequest.getPlatnum());
        info.setRecnum(trainimginfoRequest.getRecnum());
        info.setPtime(trainimginfoRequest.getPtime());
        info.setFileid(trainimginfoRequest.getFileid());
        int i = trainimgInfoService.insertDtTrainimgInfo(info);
        if (i > 0) {
            return RestResult.success();
        } else {
            return RestResult.fail(ResponseCode.FAILED);
        }
    }

    @Override
    public RestResult videoRecord(VideoRecordRequest videoRecordRequest) {
        logger.info("培训过程视频资料信息接口：{}", JSONObject.toJSONString(videoRecordRequest));
        DtSchool dtSchool = schoolService.queryByInscode(videoRecordRequest.getInscode());
        if (Objects.isNull(dtSchool)) {
            return RestResult.fail(ResponseCode.SCHOO_NOT_EXIST);
        }
        DtVideoRecord record = new DtVideoRecord();
        record.setPlatnum(videoRecordRequest.getDevnum());
        record.setInscode(videoRecordRequest.getInscode());
        record.setStunum(videoRecordRequest.getStunum());
        record.setCoachnum(videoRecordRequest.getCoachnum());
        record.setSubjcode(videoRecordRequest.getSubjcode());
        record.setRecnum(videoRecordRequest.getRecnum());
        record.setStarttime(videoRecordRequest.getStarttime());
        record.setEndtime(videoRecordRequest.getEndtime());
        record.setEvent(videoRecordRequest.getEvent());
        record.setFileid(videoRecordRequest.getFileid());
        int i = videoRecordService.insertDtVideoRecord(record);
        if (i > 0) {
            return RestResult.success();
        } else {
            return RestResult.fail(ResponseCode.FAILED);
        }
    }



    private DtTeachRecorddtl initTeachRecorddtl(ClassRecordRequest request) {
        DtTeachRecorddtl dtl = new DtTeachRecorddtl();
        dtl.setSubjectid(Integer.parseInt(request.getSubjcode().substring(3, 4)));
        dtl.setInscode(request.getInscode());
        dtl.setStunum(request.getStunum());
        dtl.setCoachnum(request.getCoachnum());
        dtl.setCarnum(request.getCarnum());
        dtl.setDevnum(request.getSimunum());
        dtl.setPlatnum(request.getPlatnum());
        if(ObjectUtil.isNotEmpty(request.getClassid())){
            dtl.setClassId(request.getClassid().toString());
        }
        dtl.setRecnum(request.getRecnum());
        String classCode = request.getSubjcode().substring(0, 1);
        if (StringUtils.isNotEmpty(classCode)) {
            dtl.setClassCode(Integer.parseInt(classCode));
        }
        dtl.setSubjcode(request.getSubjcode());
        dtl.setPhoto1(request.getPhoto1());
        dtl.setPhoto2(request.getPhoto2());
        dtl.setPhoto3(request.getPhoto3());
        dtl.setStarttime(request.getStarttime());
        dtl.setEndtime(request.getEndtime());
        dtl.setDuration(request.getDuration());
        dtl.setMileage(request.getMileage() + "");
        dtl.setAvevelocity(request.getAvevelocity() + "");
        dtl.setCoacmt(request.getCoacmt() + "");
        dtl.setTotal(request.getTotal());
        dtl.setPart1(request.getPart1());
        dtl.setPart2(request.getPart2());
        dtl.setPart3(request.getPart3());
        dtl.setPart4(request.getPart4());
        dtl.setCreateTime(LocalDateTime.now());
        dtl.setCreateBy("sys");
        dtl.setUpdateTime(LocalDateTime.now());
        dtl.setUpdateBy("sys");
        return dtl;
    }

    public static void main(String[] args) {
        /*
        LocalDateTime start = LocalDateTime.parse("20240725234402", DateTimeFormatter.ofPattern(DateUtils.FORMAT_YMDHMS));

        LocalDateTime end = LocalDateTime.parse("20240726002431", DateTimeFormatter.ofPattern(DateUtils.FORMAT_YMDHMS));
        long minutes = ChronoUnit.MINUTES.between(start, end);

        System.out.println( minutes);

        Long gatTime = DateUtils.getExamValidtime("20240725234402", "20240726002431", DateUtils.FORMAT_YMDHMS);
         */

        System.out.println(Integer.parseInt("1213360000".substring(3, 4)));

    }
}
