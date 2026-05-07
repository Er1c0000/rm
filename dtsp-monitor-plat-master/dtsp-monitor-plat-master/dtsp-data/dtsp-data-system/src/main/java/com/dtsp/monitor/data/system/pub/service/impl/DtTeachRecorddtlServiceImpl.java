package com.dtsp.monitor.data.system.pub.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.api.face.remote.FaceControllerClient;
import com.dtsp.monitor.base.common.core.text.Convert;
import com.dtsp.monitor.base.common.utils.ShiroUtils;
import com.dtsp.monitor.data.system.pub.Vo.student.DtTeachRecordDtlQuery;
import com.dtsp.monitor.data.system.pub.Vo.student.DtTeachRecordDtlResponse;
import com.dtsp.monitor.data.system.pub.domain.DtPlatConfigTimeChecks;
import com.dtsp.monitor.data.system.pub.domain.DtTeachRecord;
import com.dtsp.monitor.data.system.pub.domain.DtTeachRecorddtl;
import com.dtsp.monitor.data.system.pub.mapper.DtTeachRecorddtlMapper;
import com.dtsp.monitor.data.system.pub.service.*;
import com.dtsp.monitor.data.system.pub.utils.DateUtils;
import com.dtsp.monitor.data.system.rule.PlatTimeCheckRule;
import com.dtsp.monitor.data.system.rule.result.PlatTimeCheckRuleResult;
import org.apache.commons.collections.CollectionUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 学员Service业务层处理
 *
 * @author sh
 * @date 2024-06-24
 */
@Service
public class DtTeachRecorddtlServiceImpl extends ServiceImpl<DtTeachRecorddtlMapper, DtTeachRecorddtl> implements IDtTeachRecorddtlService {
    private static final Logger logger = LoggerFactory.getLogger(DtTeachRecorddtlServiceImpl.class);
    @Autowired
    private DtTeachRecorddtlMapper dtTeachRecorddtlMapper;
    @Autowired
    private IDtFileService fileService;
    @Autowired
    private IDtTeachRecordService teachRecordService;
    @Resource
    private FaceControllerClient faceControllerClient;
    @Autowired
    private IDtPlatConfigTimeChecksService platConfigTimeChecksService;

    @Autowired
    private ClassRecorddtlNotifyService recorddtlNotifyService;

    @Autowired
    private List<PlatTimeCheckRule> platTimeCheckRuleServices;

    /**
     * 查询学员电子教学日志详情
     *
     * @param id 学员电子教学日志详情主键
     * @return 学员电子教学日志详情
     */
    @Override
    public DtTeachRecorddtl selectDtTeachRecorddtlById(Long id) {
        return dtTeachRecorddtlMapper.selectDtTeachRecorddtlById(id);
    }

    /**
     * 查询学员电子教学日志详情列表
     *
     * @param dtTeachRecorddtl 学员电子教学日志详情
     * @return 学员电子教学日志详情
     */
    @Override
    public List<DtTeachRecorddtl> selectDtTeachRecorddtlList(DtTeachRecorddtl dtTeachRecorddtl) {
        return dtTeachRecorddtlMapper.selectDtTeachRecorddtlList(dtTeachRecorddtl);
    }

    /**
     * 新增学员电子教学日志详情
     *
     * @param dtTeachRecorddtl 学员电子教学日志详情
     * @return 结果
     */
    @Override
    public int insertDtTeachRecorddtl(DtTeachRecorddtl dtTeachRecorddtl) {
        return dtTeachRecorddtlMapper.insertDtTeachRecorddtl(dtTeachRecorddtl);
    }

    /**
     * 修改学员电子教学日志详情
     *
     * @param dtTeachRecorddtl 学员电子教学日志详情
     * @return 结果
     */
    @Override
    public int updateDtTeachRecorddtl(DtTeachRecorddtl dtTeachRecorddtl) {
        return dtTeachRecorddtlMapper.updateDtTeachRecorddtl(dtTeachRecorddtl);
    }

    /**
     * 批量删除学员电子教学日志详情
     *
     * @param ids 需要删除的学员电子教学日志详情主键
     * @return 结果
     */
    @Override
    public int deleteDtTeachRecorddtlByIds(String ids) {
        return dtTeachRecorddtlMapper.deleteDtTeachRecorddtlByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除学员电子教学日志详情信息
     *
     * @param id 学员电子教学日志详情主键
     * @return 结果
     */
    @Override
    public int deleteDtTeachRecorddtlById(Long id) {
        return dtTeachRecorddtlMapper.deleteDtTeachRecorddtlById(id);
    }

    @Override
    public List<DtTeachRecorddtl> queryTeachRecorddtlList(String stunum, List<String> recnums) {
        return null;
    }

    @Override
    @Transactional
    public void executeTeachRecorddtl(DtTeachRecorddtl dtl) {
        //学员电子教学日志，每个学员每个阶段保存1条汇总记录信息 插入一条记录 '培训机构编码'+'学员编码'+'培训阶段，即1、2、3、4'
        DtTeachRecord teachRecord = teachRecordService.selectDtTeachRecord(dtl.getInscode(), dtl.getStunum(), dtl.getSubjectid());
        if (Objects.isNull(teachRecord)) {
            teachRecord = new DtTeachRecord();
            teachRecord.setTotalTime(0L);
            teachRecord.setExamValidtime(0L);
            teachRecord.setReexamValidtime(0L);
            teachRecord.setLastexamValidtime(0L);
            teachRecord.setValidMileage(new BigDecimal("0"));
            teachRecord.setInscode(dtl.getInscode());
            teachRecord.setStunum(dtl.getStunum());
            teachRecord.setSubjectid(dtl.getSubjectid());
            teachRecord.setLastTraintime(LocalDateTime.now());
            teachRecord.setCreateTime(LocalDateTime.now());
            teachRecord.setCreateBy("sys");
            teachRecord.setUpdateTime(LocalDateTime.now());
            teachRecord.setUpdateBy("sys");
            teachRecordService.insertDtTeachRecord(teachRecord);
        }
        teachRecord.setLastTraintime(LocalDateTime.now());
        String status = "SUCCESS";
        String errmsg = "";
        try {
            dtl.setExamValidtime(DateUtils.getExamValidtime(dtl.getStarttime(), dtl.getEndtime(), DateUtils.FORMAT_YMDHMS));
            PlatTimeCheckRuleResult result = PlatTimeCheckRuleResult.ok();
            List<DtPlatConfigTimeChecks> platConfigTimeChecks = platConfigTimeChecksService.list();
            Map<String, List<PlatTimeCheckRule>> checkRuleMap = platTimeCheckRuleServices.stream().collect(Collectors.groupingBy(PlatTimeCheckRule::getRuleName));
            for (DtPlatConfigTimeChecks timeCheck : platConfigTimeChecks) {
                List<PlatTimeCheckRule> checkRuleList = checkRuleMap.get(timeCheck.getConfigCode());
                if (ObjectUtil.isNotEmpty(checkRuleList)) {
                    PlatTimeCheckRule platTimeCheckRule = checkRuleList.get(0);
                    result = platTimeCheckRule.checkTimeRule(dtl, timeCheck);
                    if (!result.isResult()) {
                        logger.info("[{}]校验不通过：{}", timeCheck.getConfigCode(), result.getErrorMsg());
                        break;
                    }
                } else {
                    logger.debug("暂不支持规则：[{}]", timeCheck.getConfigCode());
                }
            }

            //dtl.setExamValidtime(DateUtils.getExamValidtime(dtl.getStarttime(), dtl.getEndtime(), DateUtils.FORMAT_YMDHMS));
            dtl.setExamValidtime(Long.parseLong(dtl.getDuration()));
            if (result.isResult()) {
                //审核通过
                teachRecord.setExamValidtime(teachRecord.getExamValidtime() + dtl.getExamValidtime());
                teachRecord.setTotalTime(teachRecord.getTotalTime() + DateUtils.getExamValidtime(dtl.getStarttime(), dtl.getEndtime(), DateUtils.FORMAT_YMDHMS));
            } else {
                dtl.setReasonid(result.getErrorMsg());
                status = "FAIL";
                errmsg = result.getErrorMsg();
            }

            /*
            DtPlatConfigTimeChecks platConfigTimeChecks = platConfigTimeChecksService.getOne(new LambdaQueryWrapper<DtPlatConfigTimeChecks>()
                    .eq(DtPlatConfigTimeChecks::getConfigCode, "is_photo_check"));
            if (Objects.nonNull(platConfigTimeChecks) && "1".equals(platConfigTimeChecks.getConfigValue())) {
                DtFile loginInFile = fileService.selectDtFileByFilId(Long.parseLong(dtl.getPhoto1()));
                DtFile loginOutFile = fileService.selectDtFileByFilId(Long.parseLong(dtl.getPhoto3()));
                if (Objects.nonNull(loginInFile) && Objects.nonNull(loginOutFile)) {
                    byte[] loginInMultipartFile = HttpUtil.downloadBytes(loginInFile.getUrl());
                    byte[] loginOutFileMultipartFile = HttpUtil.downloadBytes(loginOutFile.getUrl());
                    String sourceImageFileName = "sourceImageFile_" + UUID.randomUUID().toString() + ".jpg";
                    String targetImageFileName = "targetImageFile_" + UUID.randomUUID().toString() + ".jpg";
                    MultipartFile sourceImageFile = new MockMultipartFile(sourceImageFileName, sourceImageFileName, "image/jpg", loginInMultipartFile);
                    MultipartFile targetImageFile = new MockMultipartFile(targetImageFileName, targetImageFileName, "image/jpg", loginOutFileMultipartFile);
                    Result<FaceSimilarity> result = faceControllerClient.faceVerify(sourceImageFile, targetImageFile);
                    logger.info("人脸识别结果：result={}", JSONObject.toJSONString(result));
                    if ("0".equals(result.getErrorcode())) {
                        FaceSimilarity faceSimilarity = result.getResult();
                        if (faceSimilarity.getIsSimilar()) {
                            dtl.setExamValidtime(DateUtils.getExamValidtime(dtl.getStarttime(), dtl.getEndtime(), DateUtils.FORMAT_YMDHMS));
                            teachRecord.setExamValidtime(teachRecord.getExamValidtime() + dtl.getExamValidtime());
                            teachRecord.setTotalTime(teachRecord.getTotalTime() + DateUtils.getExamValidtime(dtl.getStarttime(), dtl.getEndtime(), DateUtils.FORMAT_YMDHMS));
                        } else {
                            dtl.setReasonid("14");
                        }
                    } else {
                        logger.error("人脸比对出错：{}", result.getMessage());
                    }
                } else {
                    dtl.setReasonid("14");
                }
            } else {
                dtl.setExamValidtime(DateUtils.getExamValidtime(dtl.getStarttime(), dtl.getEndtime(), DateUtils.FORMAT_YMDHMS));
                teachRecord.setExamValidtime(teachRecord.getExamValidtime() + dtl.getExamValidtime());
                teachRecord.setTotalTime(teachRecord.getTotalTime() + DateUtils.getExamValidtime(dtl.getStarttime(), dtl.getEndtime(), DateUtils.FORMAT_YMDHMS));
            }
            */
        } catch (Exception e) {
            logger.error("规则校验出错：", e);
        }
        teachRecord.setLastTraintime(LocalDateTime.now());
        //teachRecord.setTotalTime(teachRecord.getTotalTime() + DateUtils.getExamValidtime(dtl.getStarttime(), dtl.getEndtime(), DateUtils.FORMAT_YMDHMS));
        teachRecord.setUpdateTime(LocalDateTime.now());
        teachRecord.setUpdateBy("sys");
        teachRecordService.updateDtTeachRecord(teachRecord);
        dtTeachRecorddtlMapper.updateDtTeachRecorddtl(dtl);

        this.recorddtlNotifyService.callClassNotify(dtl.getId(), status, "");
    }

    @Override
    public List<DtTeachRecordDtlResponse> selectTeachRecorddtlList(DtTeachRecordDtlQuery dtTeachRecorddtl) {
        List<DtTeachRecordDtlResponse> list = dtTeachRecorddtlMapper.selectTeachRecorddtlList(dtTeachRecorddtl);
        String configValue = platConfigTimeChecksService.getValueByCode("time_class_long");
        Integer gap = Integer.valueOf(configValue);
        if (CollectionUtils.isNotEmpty(list)) {
            list.forEach(dtl -> {
                dtl.setStarttime(DateUtils.format(DateUtils.yyyyMMddHHmmss2Date(dtl.getStarttime()), DateUtils.DEFAULT_FORMAT));
                dtl.setEndtime(DateUtils.format(DateUtils.yyyyMMddHHmmss2Date(dtl.getEndtime()), DateUtils.DEFAULT_FORMAT));
                Long duration = dtl.getDuration();
                dtl.setsDuration(DateUtils.convertDateTime(duration, gap));
            });
        }
        return list;
    }

    @Override
    public DtTeachRecordDtlResponse queryDtTeachRecorddtlById(Long id) {
        DtTeachRecordDtlResponse dtl = dtTeachRecorddtlMapper.queryDtTeachRecorddtlById(id);
        String configValue = platConfigTimeChecksService.getValueByCode("time_class_long");
        Integer gap = Integer.valueOf(configValue);
        String startTime = DateUtils.format(DateUtils.yyyyMMddHHmmss2Date(dtl.getStarttime()), DateUtils.DEFAULT_FORMAT);
        String endTime = DateUtils.format(DateUtils.yyyyMMddHHmmss2Date(dtl.getEndtime()), DateUtils.DEFAULT_FORMAT);
        dtl.setTrainDate(startTime.substring(0, 10));
        dtl.setTrainStage(startTime.substring(11) + "-" + endTime.substring(11));
        dtl.setsTotal(DateUtils.convertDateTime(dtl.getTotal(), gap));
        dtl.setsPart1(DateUtils.convertDateTime(dtl.getPart1(), gap));
        dtl.setsPart2(DateUtils.convertDateTime(dtl.getPart2(), gap));
        dtl.setsPart3(DateUtils.convertDateTime(dtl.getPart3(), gap));
        dtl.setsPart4(DateUtils.convertDateTime(dtl.getPart4(), gap));
        dtl.setsExamValidtime(DateUtils.convertDateTime(dtl.getExamValidtime(), gap));
        dtl.setsReexamValidtime(DateUtils.convertDateTime(dtl.getReexamValidtime(), gap));
        dtl.setsLastexamValidtime(DateUtils.convertDateTime(dtl.getLastexamValidtime(), gap));
        return dtl;
    }

    @Transactional
    @Override
    public void checkDtTeachRecorddtl(Integer type, DtTeachRecorddtl dtl) {
        DtTeachRecord teachRecord = teachRecordService.selectDtTeachRecord(dtl.getInscode(), dtl.getStunum(), dtl.getSubjectid());
        if (Objects.isNull(teachRecord)) {
            teachRecord = new DtTeachRecord();
            teachRecord.setTotalTime(0L);
            teachRecord.setExamValidtime(0L);
            teachRecord.setReexamValidtime(0L);
            teachRecord.setLastexamValidtime(0L);
            teachRecord.setValidMileage(new BigDecimal("0"));
            teachRecord.setInscode(dtl.getInscode());
            teachRecord.setStunum(dtl.getStunum());
            teachRecord.setSubjectid(dtl.getSubjectid());
            teachRecord.setLastTraintime(LocalDateTime.now());
            teachRecord.setCreateTime(LocalDateTime.now());
            teachRecord.setCreateBy("sys");
            teachRecord.setUpdateTime(LocalDateTime.now());
            teachRecord.setUpdateBy("sys");
            teachRecordService.insertDtTeachRecord(teachRecord);
        }
        switch (type) {
            case 2:
                dtl.setReexamValidtime(Long.parseLong(dtl.getDuration()));
                teachRecord.setReexamValidtime(Long.parseLong(dtl.getDuration()));
                break;
            case 3:
                dtl.setLastexamValidtime(Long.parseLong(dtl.getDuration()));
                teachRecord.setLastexamValidtime(Long.parseLong(dtl.getDuration()));
                break;
        }

        teachRecord.setTotalTime(teachRecord.getTotalTime() + Long.parseLong(dtl.getDuration()));

        teachRecord.setUpdateTime(LocalDateTime.now());
        teachRecord.setUpdateBy(ShiroUtils.getSysUser().getLoginName());
        teachRecordService.updateDtTeachRecord(teachRecord);
        dtTeachRecorddtlMapper.updateDtTeachRecorddtl(dtl);
    }

    public static void main(String[] args) {
        System.out.println(DateUtils.format(DateUtils.yyyyMMddHHmmss2Date("20240711160912"), DateUtils.DEFAULT_FORMAT));
        System.out.println(DateUtils.format("20240711160912", DateUtils.DEFAULT_FORMAT));
    }

}
