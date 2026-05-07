package com.dtsp.monitor.server.task.handler;

import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.lang.TypeReference;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.extra.pinyin.PinyinUtil;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.dtsp.monitor.data.system.pub.domain.*;
import com.dtsp.monitor.data.system.pub.mapper.SysConfigMapper;
import com.dtsp.monitor.data.system.pub.service.IDtCoachCertificateService;
import com.dtsp.monitor.data.system.pub.service.IDtCoachEducationService;
import com.dtsp.monitor.data.system.pub.service.IDtCoachEdudtlService;
import com.dtsp.monitor.data.system.pub.service.IDtCoachService;
import com.dtsp.monitor.server.task.response.TrainCoachBaseResponse;
import com.dtsp.monitor.server.task.response.TrainCoachCardResponse;
import com.dtsp.monitor.server.task.response.TrainCoachEducateResponse;
import com.dtsp.monitor.server.task.response.TrainCoachIdNoResponse;
import com.dtsp.monitor.server.task.resquest.TrainCoachBaseRequest;
import com.dtsp.monitor.server.task.resquest.TrainCoachEducateRequest;
import com.dtsp.monitor.server.task.resquest.TrainCoachIdNoRequest;
import com.google.common.collect.Lists;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @Description TODO 教练执教卡信息同步
 * @Author mlx99
 * @Date 2024/9/26 上午9:38
 * @Version 1.0
 */
@Slf4j
@Component
public class CoachTaskHandler {


    @Autowired
    private IDtCoachService coachService;

    @Autowired
    private IDtCoachCertificateService coachCertificateService;
    @Autowired
    private IDtCoachEducationService coachEducationService;
    @Autowired
    private IDtCoachEdudtlService coachEdudtlService;

    @Autowired
    private SysConfigMapper sysConfigMapper;


    //@Scheduled(initialDelay = 1000 * 30, fixedRate = 1000 * 60 * 60 * 5)
    public void coachNameTask() {
        List<DtCoach> dtCoachList = this.coachService.list(new LambdaQueryWrapper<DtCoach>().isNotNull(DtCoach::getCoachName));
        dtCoachList.stream().forEach(d->{
            DtCoach upd = new DtCoach();
            upd.setId(d.getId());
            String namePy = PinyinUtil.getFirstLetter(d.getCoachName(), "");
            upd.setNamePy(namePy);
            this.coachService.updateById(upd);
            //log.info("处理数据{}->{}", d.getCoachName(), namePy);
        });
        log.info("处理教练员姓名拼音更新完毕：{} 条", dtCoachList.size());
    }
    /**
     * 每间隔10分钟执行一次
     */
    @Scheduled(initialDelay = 1000 * 30, fixedRate = 1000 * 60 * 10)
    public void subjectGradesTask() {
        long start = System.currentTimeMillis();
        try{
            log.info("开始获取教练员执教卡数据处理。。。。。。");
            SysConfig apuUrlConfig = sysConfigMapper.checkConfigKeyUnique("coach_wxam_api_url");

            if(ObjectUtil.isEmpty(apuUrlConfig)){
                log.info("未配置接口同步地址");
                return;
            }
            String apiUrl = apuUrlConfig.getConfigValue();

            //默认同步前一天数据
            String queryConfigKey = "coach_wxam_api_date";
            String queryDate = null;
            SysConfig dateConfig = sysConfigMapper.checkConfigKeyUnique(queryConfigKey);

            LocalDate configDate = LocalDate.parse(dateConfig.getConfigValue(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            LocalDate today = LocalDate.now();
            LocalDate yesterday = today.minusDays(1L);

            if (configDate.equals(today)) {
                // 如果配置日期是今天，使用昨天
                queryDate = yesterday.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            } else if (configDate.isAfter(today)) {
                // 如果配置日期是未来日期，不做处理，保持默认值（前一天）
                // 可选：添加日志提示
                log.info("配置日期为未来日期：{}，跳过处理", configDate);
                return;
            } else {
                // 如果配置日期是昨天或更早，使用配置日期
                queryDate = dateConfig.getConfigValue();
            }

            //同步再教育数据
            coachEducate(queryDate, apiUrl);
            //同步执教卡数据
            coachCard(queryDate, apiUrl);
            //更新查询条件
            SysConfig updateConfig = new SysConfig();
            updateConfig.setConfigId(dateConfig.getConfigId());
            updateConfig.setConfigValue(LocalDate.parse(queryDate, DateTimeFormatter.ofPattern("yyyy-MM-dd")).plusDays(1L).format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
            //updateConfig.setConfigValue(queryDate);
            sysConfigMapper.updateConfig(updateConfig);
            long end = System.currentTimeMillis();
            log.info("批量处理完成，耗时：{} ms", (end-start));
        }catch (Exception e){
            e.printStackTrace();
            log.error("处理异常：{}", e);
        }

    }

    private void coachEducate(String queryDate, String apiUrl){
        TrainCoachIdNoRequest request = new TrainCoachIdNoRequest();
        request.setVer(new TrainCoachBaseRequest());
        request.setType("coach_educate");
        request.setDate(queryDate);
        String result = HttpUtil.post(apiUrl + "/api/train/coach/pageinfo", JSONUtil.toJsonStr(request), 60 * 1000);

        TrainCoachBaseResponse response = JSONUtil.toBean(result, TrainCoachBaseResponse.class);
        if(response.getCode() == 0){
            if(ObjectUtil.isNotEmpty(response.getData())) {
                List<TrainCoachIdNoResponse> coachIdNoResponses = JSONUtil.toBean(JSONUtil.toJsonStr(response.getData()),
                        new TypeReference<List<TrainCoachIdNoResponse>>() {}, true);
                log.info("获取更新的身份信息-获取到的记录数：{}", coachIdNoResponses.size());
                List<String> coachList =this.coachService.list().stream().map(DtCoach::getIdcard).collect(Collectors.toList());
                coachIdNoResponses.stream().filter(f->coachList.contains(f.getIdcard())).map(TrainCoachIdNoResponse::getId)
                        .forEach(coach->{
                    TrainCoachEducateRequest coachEducateRequest = new TrainCoachEducateRequest();
                    coachEducateRequest.setVer(new TrainCoachBaseRequest());
                    coachEducateRequest.setPageIndex(1);
                    coachEducateRequest.setPageSize(10);
                    coachEducateRequest.setCard_info(Lists.newArrayList(coach));

                    String educateResult = HttpUtil.post(apiUrl + "/api/train/coach/educate", JSONUtil.toJsonStr(coachEducateRequest), 60 * 1000);

                    TrainCoachBaseResponse<List<TrainCoachEducateResponse>> educateResponse = JSONUtil.toBean(educateResult, TrainCoachBaseResponse.class);
                    if(response.getCode() == 0){
                        if(ObjectUtil.isNotEmpty(response.getData())) {
                            List<TrainCoachEducateResponse> coachEducateResponses = JSONUtil.toBean(JSONUtil.toJsonStr(educateResponse.getData()),
                                    new TypeReference<List<TrainCoachEducateResponse>>() {}, true);
                            log.info("教练员年度再教育-获取到的记录数：{}", coachIdNoResponses.size());
                            coachEducateResponses.stream().forEach(d->{
                                //汇总信息
                                DtCoachEducation coachEducation = new DtCoachEducation();
                                coachEducation.setIdcard(d.getTrainStudySummary().getIdcard());
                                coachEducation.setName(d.getTrainStudySummary().getStu_name());
                                coachEducation.setIdtype(1L);
                                //coachEducation.setEduyear(LocalDateTime.parse(d.getTrainStudySummary().getUpdate_ctime(), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")).format(DateTimeFormatter.ofPattern("yyyy")));
                                coachEducation.setTbCode(d.getTrainStudySummary().getTb_code());
                                coachEducation.setTbName(d.getTrainStudySummary().getTb_name());
                                coachEducation.setBusinessType(d.getTrainStudySummary().getBusiness_type());
                                coachEducation.setTbDuration(d.getTrainStudySummary().getTb_duration());
                                coachEducation.setStudyDuration(d.getTrainStudySummary().getStudy_duration());
                                coachEducation.setOfflineDuration(d.getTrainStudySummary().getOffline_duration());
                                coachEducation.setIsFinish(d.getTrainStudySummary().getIs_finish());
                                coachEducation.setStartTime(LocalDateTime.ofInstant(Instant.ofEpochMilli(d.getTrainStudySummary().getStart_time()), ZoneId.systemDefault()));
                                coachEducation.setEndTime(LocalDateTime.ofInstant(Instant.ofEpochMilli(d.getTrainStudySummary().getEnd_time()), ZoneId.systemDefault()));
                                coachEducation.setCreateTime(LocalDateTime.now());

                                DtCoachEducation dtCoachEducation = this.coachEducationService.getOne(new LambdaQueryWrapper<DtCoachEducation>().eq(DtCoachEducation::getIdcard, d.getTrainStudySummary().getIdcard()));
                                if(ObjectUtil.isNotEmpty(dtCoachEducation)) {
                                    this.coachEdudtlService.remove(new LambdaQueryWrapper<DtCoachEdudtl>().eq(DtCoachEdudtl::getEduid, dtCoachEducation.getEduid()));
                                    this.coachEducationService.remove(new LambdaQueryWrapper<DtCoachEducation>().eq(DtCoachEducation::getIdcard, d.getTrainStudySummary().getIdcard()));
                                }
                                this.coachEducationService.save(coachEducation);

                                List<DtCoachEdudtl> edudtlList = d.getTrainStudyTbLogs().stream().map(dtl->{
                                    DtCoachEdudtl edudtl = new DtCoachEdudtl();
                                    edudtl.setEduid(coachEducation.getEduid());
                                    edudtl.setCode(dtl.getCode());
                                    edudtl.setVideoName(dtl.getVideo_name());
                                    edudtl.setVideoLong(dtl.getVideo_long());
                                    edudtl.setStudyDuration(dtl.getStudy_duration());
                                    edudtl.setStartTime(LocalDateTime.ofInstant(Instant.ofEpochMilli(dtl.getStart_time()), ZoneId.systemDefault()));
                                    edudtl.setEndTime(LocalDateTime.ofInstant(Instant.ofEpochMilli(dtl.getEnd_time()), ZoneId.systemDefault()));
                                    edudtl.setCreateTime(LocalDateTime.now());
                                    return edudtl;
                                }).collect(Collectors.toList());
                                this.coachEdudtlService.saveBatch(edudtlList);

                            });
                        }
                    }
                });
            }
        }
    }


    private void coachCard(String queryDate, String apiUrl){
        TrainCoachIdNoRequest request = new TrainCoachIdNoRequest();
        request.setVer(new TrainCoachBaseRequest());
        request.setType("coach_card");
        request.setDate(queryDate);
        String result = HttpUtil.post(apiUrl + "/api/train/coach/pageinfo", JSONUtil.toJsonStr(request), 60 * 1000);

        TrainCoachBaseResponse response = JSONUtil.toBean(result, TrainCoachBaseResponse.class);
        if(response.getCode() == 0){
            if(ObjectUtil.isNotEmpty(response.getData())) {
                List<TrainCoachIdNoResponse> coachIdNoResponses = JSONUtil.toBean(JSONUtil.toJsonStr(response.getData()),
                        new TypeReference<List<TrainCoachIdNoResponse>>() {}, true);
                log.info("获取更新的身份信息-获取到的记录数：{}", coachIdNoResponses.size());
                List<String> coachList =this.coachService.list().stream().map(DtCoach::getIdcard).collect(Collectors.toList());
                coachIdNoResponses.stream().filter(f->coachList.contains(f.getIdcard())).map(TrainCoachIdNoResponse::getId)
                        .forEach(coach->{
                    TrainCoachEducateRequest coachEducateRequest = new TrainCoachEducateRequest();
                    coachEducateRequest.setVer(new TrainCoachBaseRequest());
                    coachEducateRequest.setPageIndex(1);
                    coachEducateRequest.setPageSize(10);
                    coachEducateRequest.setCard_info(Lists.newArrayList(coach));

                    String educateResult = HttpUtil.post(apiUrl + "/api/train/coach/card", JSONUtil.toJsonStr(coachEducateRequest), 60 * 1000);

                    TrainCoachBaseResponse<List<TrainCoachCardResponse>> educateResponse = JSONUtil.toBean(educateResult, TrainCoachBaseResponse.class);
                    if(response.getCode() == 0){
                        if(ObjectUtil.isNotEmpty(response.getData())) {
                            List<TrainCoachCardResponse> coachCardResponses = JSONUtil.toBean(JSONUtil.toJsonStr(educateResponse.getData()),
                                    new TypeReference<List<TrainCoachCardResponse>>() {}, true);
                            log.info("教练员年度再教育-获取到的记录数：{}", coachIdNoResponses.size());
                            coachCardResponses.stream().forEach(d->{

                                DtCoachCertificate coachCertificate = new DtCoachCertificate();
                                coachCertificate.setIdtype(d.getGradeCertificate().getCard_type());
                                coachCertificate.setIdcard(d.getGradeCertificate().getIdcard());
                                coachCertificate.setCertificateCode(d.getGradeCertificate().getCertificate_code());
                                coachCertificate.setCertificateQrCode(d.getGradeCertificate().getCertificate_qr_code());
                                coachCertificate.setOrgName(d.getGradeCertificate().getOrg_name());
                                coachCertificate.setApplyType(d.getGradeCertificate().getApply_type());
                                coachCertificate.setStatusCt(d.getGradeCertificate().getStatus_ct()+"");
                                coachCertificate.setStatusAr(d.getGradeCertificate().getStatus_ar()+"");
                                if(StrUtil.isNotEmpty(d.getImageUrl())){
                                    coachCertificate.setStatusAll(d.getGradeCertificate().getStatus_all()+"");
                                    if(StrUtil.isNotEmpty(d.getGradeCertificate().getCertificate_qr_code())) {
                                        coachCertificate.setCertificateQrCode(d.getGradeCertificate().getCertificate_qr_code());
                                    }else {
                                        coachCertificate.setCertificateQrCode(d.getImageUrl());
                                    }
                                }

                                coachCertificate.setTotalScore(d.getGradeCertificate().getTotal_score()+"");
                                coachCertificate.setStartTime(LocalDateTime.ofInstant(Instant.ofEpochMilli(d.getGradeCertificate().getStart_time()), ZoneId.systemDefault()));
                                coachCertificate.setEndTime(LocalDateTime.ofInstant(Instant.ofEpochMilli(d.getGradeCertificate().getEnd_time()), ZoneId.systemDefault()));

                                if(ObjectUtil.isNotEmpty(d.getGradeCertificate().getBm_date())) {
                                    coachCertificate.setStuDate(LocalDateTimeUtil.of(d.getGradeCertificate().getBm_date()));
                                }
                                if(ObjectUtil.isNotEmpty(d.getSite())) {
                                    coachCertificate.setSite(LocalDateTime.parse(d.getSite(), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
                                }
                                if(ObjectUtil.isNotEmpty(d.getGradeCertificate().getExam_time())) {
                                    coachCertificate.setExamTime(LocalDateTimeUtil.of(d.getGradeCertificate().getExam_time()));
                                }
                                if(ObjectUtil.isNotEmpty(d.getGradeCertificate().getExam_type())) {
                                    coachCertificate.setExamType(d.getGradeCertificate().getExam_type());
                                }
                                Long makeTime = d.getGradeCertificate().getMake_time();
                                if (makeTime != null) {
                                    coachCertificate.setMakeTime(LocalDateTime.ofInstant(Instant.ofEpochMilli(makeTime), ZoneId.systemDefault()));
                                }
                                coachCertificate.setCreateTime(LocalDateTime.now());

                                DtCoachCertificate dtCoachCertificate = this.coachCertificateService.getOne(new LambdaQueryWrapper<DtCoachCertificate>().eq(DtCoachCertificate::getIdcard, d.getGradeCertificate().getIdcard()));
                                if(ObjectUtil.isNotEmpty(dtCoachCertificate)) {
                                    coachCertificate.setId(dtCoachCertificate.getId());
                                }
                                this.coachCertificateService.saveOrUpdate(coachCertificate);

                                if(d.getGradeCertificate().getIs_make() == 2 || ObjectUtil.isNotEmpty(makeTime)){
                                    this.coachService.update(new LambdaUpdateWrapper<DtCoach>()
                                            .set(DtCoach::getHascert, 1)
                                            .set(DtCoach::getCertdate, LocalDateTime.ofInstant(Instant.ofEpochMilli(makeTime), ZoneId.systemDefault()))
                                            .set(DtCoach::getCertificateCode, d.getGradeCertificate().getCertificate_code())
                                            .set(DtCoach::getCertificateQrCode, d.getGradeCertificate().getCertificate_qr_code())
                                            .eq(DtCoach::getIdcard, d.getGradeCertificate().getIdcard()));
                                }


                            });
                        }
                    }
                });
            }
        }
    }

}
