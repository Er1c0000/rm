package com.dtsp.monitor.server.web.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.dtsp.monitor.base.common.utils.StringUtils;
import com.dtsp.monitor.data.system.pub.domain.DtCoach;
import com.dtsp.monitor.data.system.pub.domain.DtSchool;
import com.dtsp.monitor.data.system.pub.domain.DtSchoolChgbasedata;
import com.dtsp.monitor.data.system.pub.domain.DtTransferCoach;
import com.dtsp.monitor.data.system.pub.enums.*;
import com.dtsp.monitor.data.system.pub.service.IDtCoachService;
import com.dtsp.monitor.data.system.pub.service.IDtSchoolChgbasedataService;
import com.dtsp.monitor.data.system.pub.service.IDtSchoolService;
import com.dtsp.monitor.data.system.pub.service.IDtTransferCoachService;
import com.dtsp.monitor.data.system.pub.utils.ChgData;
import com.dtsp.monitor.data.system.pub.utils.CommonUtils;
import com.dtsp.monitor.data.system.pub.utils.GenerateNoUtil;
import com.dtsp.monitor.server.web.common.enums.ResponseCode;
import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.request.CoachRequest;
import com.dtsp.monitor.server.web.request.CoachSubmitRequest;
import com.dtsp.monitor.server.web.request.CoachUpdateRequest;
import com.dtsp.monitor.server.web.request.TransferCoachRequest;
import com.dtsp.monitor.server.web.response.CoachResponse;
import com.dtsp.monitor.server.web.response.TransferCoachResponse;
import com.dtsp.monitor.server.web.service.CoachService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * @Author tangziya
 * @Date: 2024-06-21
 * @Description:
 */
@Service
public class CoachServiceImpl implements CoachService {
    private static final Logger logger = LoggerFactory.getLogger(CoachServiceImpl.class);
    @Autowired
    private IDtSchoolService schoolService;
    @Autowired
    private IDtCoachService coachService;
    @Autowired
    private IDtSchoolChgbasedataService chgService;
    @Autowired
    private IDtTransferCoachService transferCoachService;
    @Autowired
    private GenerateNoUtil generateNoUtil;

    @Override
    public RestResult<CoachResponse> saveOrUpdateCoach(CoachRequest coachRequest) {
        logger.info("备案及修改教练员接口请求参数：{}", JSONObject.toJSONString(coachRequest));
        DtSchool dtSchool = schoolService.queryByInscode(coachRequest.getInscode());
        if (Objects.isNull(dtSchool)) {
            return RestResult.fail(ResponseCode.SCHOO_NOT_EXIST);
        }
        if (!CheckStatus.CHECKED.getCode().equals(dtSchool.getCheckStatus())) {
            return RestResult.fail(ResponseCode.SCHOO_NOT_CHECKED_STATUS);
        }
        if (!SyncStatus.COMPLETE.getCode().equals(dtSchool.getSyncStatus())) {
            return RestResult.fail(ResponseCode.SCHOO_NOT_COMPLETE_STATUS);
        }
        
        // 检查教练员是否已存在
        DtCoach oldCoach = coachService.queryByIdcard(coachRequest.getIdcard());
        
        if (Objects.nonNull(oldCoach) && StringUtils.equals(coachRequest.getInscode(), oldCoach.getInscode())) {
            // 教练员已存在，执行修改操作
            return updateExistingCoach(dtSchool, oldCoach, coachRequest);
        } else if (Objects.nonNull(oldCoach) && !StringUtils.equals(coachRequest.getInscode(), oldCoach.getInscode())) {
            // 教练员存在于其他机构
            return RestResult.fail(ResponseCode.COACH_EXIST);
        } else {
            // 教练员不存在，执行新增操作
            return addNewCoach(dtSchool, coachRequest);
        }
    }
    
    private RestResult<CoachResponse> addNewCoach(DtSchool dtSchool, CoachRequest coachRequest) {
        DtCoach coach = this.initDtCoach(dtSchool, coachRequest);
        int i = coachService.insertDtCoach(coach);
        if (i > 0) {
            CoachResponse response = new CoachResponse();
            response.setCoachnum(coach.getCoachnum());
            return RestResult.success(response);
        } else {
            return RestResult.fail(ResponseCode.FAILED);
        }
    }
    
    private RestResult<CoachResponse> updateExistingCoach(DtSchool dtSchool, DtCoach oldCoach, CoachRequest coachRequest) {
        Set<ChgData> origin = new HashSet<>();
        Set<ChgData> updata = new HashSet<>();
        this.initUpdateDtCoach(origin, updata, oldCoach, coachRequest);
        DtSchoolChgbasedata data = CommonUtils.initChgData(coachRequest.getInscode(), oldCoach.getCoachnum(),
                Chgtypes.COACH, origin, updata);
        int i = coachService.updateDtCoach(oldCoach);
        chgService.insertDtSchoolChgbasedata(data);
        if (i > 0) {
            CoachResponse response = new CoachResponse();
            response.setCoachnum(oldCoach.getCoachnum());
            return RestResult.success(response);
        } else {
            return RestResult.fail(ResponseCode.FAILED);
        }
    }

    @Override
    public RestResult<CoachResponse> addCoach(CoachRequest coachRequest) {
        logger.info("备案教练员接口请求参数：{}", JSONObject.toJSONString(coachRequest));
        DtSchool dtSchool = schoolService.queryByInscode(coachRequest.getInscode());
        if (Objects.isNull(dtSchool)) {
            return RestResult.fail(ResponseCode.SCHOO_NOT_EXIST);
        }
        if (!CheckStatus.CHECKED.getCode().equals(dtSchool.getCheckStatus())) {
            return RestResult.fail(ResponseCode.SCHOO_NOT_CHECKED_STATUS);
        }
        if (!SyncStatus.COMPLETE.getCode().equals(dtSchool.getSyncStatus())) {
            return RestResult.fail(ResponseCode.SCHOO_NOT_COMPLETE_STATUS);
        }
        DtCoach oldCoach = coachService.queryByIdcard(coachRequest.getIdcard());
        if (Objects.nonNull(oldCoach) && StringUtils.equals(coachRequest.getInscode(), oldCoach.getInscode())) {
            return RestResult.fail(ResponseCode.COACH_REPEAT);
        }
        if (Objects.nonNull(oldCoach) && !StringUtils.equals(coachRequest.getInscode(), oldCoach.getInscode())) {
            return RestResult.fail(ResponseCode.COACH_EXIST);
        }
        DtCoach coach = this.initDtCoach(dtSchool, coachRequest);
        int i = coachService.insertDtCoach(coach);
        if (i > 0) {
            CoachResponse response = new CoachResponse();
            response.setCoachnum(coach.getCoachnum());
            return RestResult.success(response);
        } else {
            return RestResult.fail(ResponseCode.FAILED);
        }
    }

    @Override
    public RestResult updateCoach(CoachUpdateRequest update) {
        logger.info("备案及修改教练员接口请求参数：{}", JSONObject.toJSONString(update));
        DtSchool dtSchool = schoolService.queryByInscode(update.getInscode());
        if (Objects.isNull(dtSchool)) {
            return RestResult.fail(ResponseCode.SCHOO_NOT_EXIST);
        }
        DtCoach oldCoach = coachService.queryByCoachnum(update.getCoachnum());
        if (Objects.isNull(oldCoach)) {
            return RestResult.fail(ResponseCode.COACH_NOT_EXIST);
        }
        Set<ChgData> origin = new HashSet<>();
        Set<ChgData> updata = new HashSet<>();
        this.initUpdateDtCoach(origin, updata, oldCoach, update);
        DtSchoolChgbasedata data = CommonUtils.initChgData(update.getInscode(), update.getCoachnum(),
                Chgtypes.COACH, origin, updata);
        int i = coachService.updateDtCoach(oldCoach);
        chgService.insertDtSchoolChgbasedata(data);
        if (i > 0) {
            return RestResult.success();
        } else {
            return RestResult.fail(ResponseCode.FAILED);
        }
    }


    private DtCoach initDtCoach(DtSchool dtSchool, CoachRequest coachRequest) {
        DtCoach coach = new DtCoach();
        coach.setCoachnum(generateNoUtil.generateNum(InscodeEnum.COACH.getCode()));
        coach.setInscode(coachRequest.getInscode());
        coach.setSchoolName(dtSchool.getName());
        coach.setName(coachRequest.getName());
        coach.setSex(coachRequest.getSex());
        coach.setIdcard(coachRequest.getIdcard());
        coach.setMobile(coachRequest.getMobile());
        coach.setAddress(coachRequest.getAddress());
        if (ObjectUtil.isNotEmpty(coachRequest.getPhoto())) {
            coach.setPhoto(coachRequest.getPhoto().toString());
        }
        if (ObjectUtil.isNotEmpty(coachRequest.getPhoto1())) {
            coach.setPhoto1(coachRequest.getPhoto1().toString());
        }

        if (ObjectUtil.isNotEmpty(coachRequest.getPhoto2())) {
            coach.setPhoto2(coachRequest.getPhoto2().toString());
        }

        if (Objects.nonNull(coachRequest.getFingerprint())) {
            coach.setFingerprint(coachRequest.getFingerprint().toString());
        }
        if (Objects.nonNull(coachRequest.getDrilicenseprint())) {
            coach.setDrilicenseprint(coachRequest.getDrilicenseprint().toString());
        }
        coach.setDrilicence(coachRequest.getDrilicence());
        coach.setFstdrilicdate(coachRequest.getFstdrilicdate());
        coach.setOccupationno(coachRequest.getOccupationno());
        if (StringUtils.isNotEmpty(coachRequest.getOccupationlevel())) {
            coach.setOccupationlevel(Integer.parseInt(coachRequest.getOccupationlevel()));
        }
        coach.setDripermitted(coachRequest.getDripermitted());
        coach.setTeachpermitted(coachRequest.getTeachpermitted());
        coach.setEmploystatus(Integer.parseInt(coachRequest.getEmploystatus()));
        coach.setHiredate(coachRequest.getHiredate());
        coach.setLeavedate(coachRequest.getLeavedate());
        coach.setSyncStatus(SyncStatus.SUMIT.getCode());
        coach.setCheckStatus(CheckStatus.WAIT.getCode());
        coach.setCreateTime(LocalDateTime.now());
        coach.setCreateBy("sys");
        coach.setUpdateTime(LocalDateTime.now());
        coach.setUpdateBy("sys");
        if (ObjectUtil.isNotEmpty(coachRequest.getCertificateCode())) {
            coach.setCertificateCode(coachRequest.getCertificateCode());
        }
        return coach;
    }

    private DtCoach initUpdateDtCoach(Set<ChgData> origin, Set<ChgData> updata, DtCoach coach, CoachUpdateRequest update) {
        coach.setInscode(update.getInscode());
        if (!StringUtils.equals(coach.getName(), update.getName())) {
            CommonUtils.collectChgData(origin, updata, "name", coach.getName(), update.getName(), Datatypes.DATA.getCode());
            coach.setName(update.getName());
        }
        if (!StringUtils.equals(coach.getSex().toString(), update.getSex().toString())) {
            CommonUtils.collectChgData(origin, updata, "sex", coach.getSex().toString(), update.getSex().toString(), Datatypes.DATA.getCode());
            coach.setSex(update.getSex());
        }
        if (!StringUtils.equals(coach.getIdcard(), update.getIdcard())) {
            CommonUtils.collectChgData(origin, updata, "idcard", coach.getIdcard(), update.getIdcard(), Datatypes.DATA.getCode());
            coach.setIdcard(update.getIdcard());
        }
        if (!StringUtils.equals(coach.getMobile(), update.getMobile())) {
            CommonUtils.collectChgData(origin, updata, "mobile", coach.getMobile(), update.getMobile(), Datatypes.DATA.getCode());
            coach.setMobile(update.getMobile());
        }
        if (!StringUtils.equals(coach.getAddress(), update.getAddress())) {
            CommonUtils.collectChgData(origin, updata, "address", coach.getAddress(), update.getAddress(), Datatypes.DATA.getCode());
            coach.setAddress(update.getAddress());
        }
        if (Objects.nonNull(update.getPhoto())) {
            if (!StringUtils.equals(coach.getPhoto(), update.getPhoto().toString())) {
                CommonUtils.collectChgData(origin, updata, "photo", coach.getPhoto(), update.getPhoto().toString(), Datatypes.FILE.getCode());
                coach.setPhoto(update.getPhoto().toString());
            }
        }
        if (Objects.nonNull(update.getPhoto1())) {
            if (!StringUtils.equals(coach.getPhoto1(), update.getPhoto1().toString())) {
                CommonUtils.collectChgData(origin, updata, "photo1", coach.getPhoto1(), update.getPhoto1().toString(), Datatypes.FILE.getCode());
                coach.setPhoto1(update.getPhoto1().toString());
            }
        }
        if (Objects.nonNull(update.getPhoto2())) {
            if (!StringUtils.equals(coach.getPhoto2(), update.getPhoto2().toString())) {
                CommonUtils.collectChgData(origin, updata, "photo2", coach.getPhoto2(), update.getPhoto2().toString(), Datatypes.FILE.getCode());
                coach.setPhoto2(update.getPhoto2().toString());
            }
        }
        if (Objects.nonNull(update.getDrilicenseprint())) {
            if (!StringUtils.equals(coach.getDrilicenseprint(), update.getDrilicenseprint().toString())) {
                CommonUtils.collectChgData(origin, updata, "drilicenseprint", coach.getDrilicenseprint(), update.getDrilicenseprint().toString(), Datatypes.FILE.getCode());
                coach.setDrilicenseprint(update.getDrilicenseprint().toString());
            }
        }

        if (Objects.nonNull(update.getFingerprint())) {
            if (!StringUtils.equals(coach.getFingerprint(), update.getFingerprint().toString())) {
                CommonUtils.collectChgData(origin, updata, "fingerprint", coach.getFingerprint(), update.getFingerprint().toString(), Datatypes.FILE.getCode());
                coach.setFingerprint(update.getFingerprint().toString());
            }
        }
        if (!StringUtils.equals(coach.getDrilicence(), update.getDrilicence())) {
            CommonUtils.collectChgData(origin, updata, "drilicence", coach.getDrilicence(), update.getDrilicence(), Datatypes.DATA.getCode());
            coach.setDrilicence(update.getDrilicence());
        }
        if (!StringUtils.equals(coach.getFstdrilicdate(), update.getFstdrilicdate())) {
            CommonUtils.collectChgData(origin, updata, "fstdrilicdate", coach.getFstdrilicdate(), update.getFstdrilicdate(), Datatypes.DATA.getCode());
            coach.setFstdrilicdate(update.getFstdrilicdate());
        }
        if (!StringUtils.equals(coach.getOccupationno(), update.getOccupationno())) {
            CommonUtils.collectChgData(origin, updata, "occupationno", coach.getOccupationno(), update.getOccupationno(), Datatypes.DATA.getCode());
            coach.setOccupationno(update.getOccupationno());
        }

        if (StringUtils.isNotEmpty(update.getOccupationlevel())) {
            if (!StringUtils.equals(coach.getOccupationlevel().toString(), update.getOccupationlevel())) {
                CommonUtils.collectChgData(origin, updata, "occupationlevel", coach.getOccupationlevel().toString(), update.getOccupationlevel(), Datatypes.DATA.getCode());
                coach.setOccupationlevel(Integer.parseInt(update.getOccupationlevel()));
            }
        }
        if (!StringUtils.equals(coach.getDripermitted(), update.getDripermitted())) {
            CommonUtils.collectChgData(origin, updata, "dripermitted", coach.getDripermitted(), update.getDripermitted(), Datatypes.DATA.getCode());
            coach.setDripermitted(update.getDripermitted());
        }
        if (!StringUtils.equals(coach.getTeachpermitted(), update.getTeachpermitted())) {
            CommonUtils.collectChgData(origin, updata, "teachpermitted", coach.getTeachpermitted(), update.getTeachpermitted(), Datatypes.DATA.getCode());
            coach.setTeachpermitted(update.getTeachpermitted());
        }
        if (!StringUtils.equals(coach.getEmploystatus().toString(), update.getEmploystatus())) {
            CommonUtils.collectChgData(origin, updata, "employstatus", coach.getEmploystatus().toString(), update.getEmploystatus(), Datatypes.DATA.getCode());
            coach.setEmploystatus(Integer.parseInt(update.getEmploystatus()));
        }
        if (!StringUtils.equals(coach.getHiredate(), update.getHiredate())) {
            CommonUtils.collectChgData(origin, updata, "hiredate", coach.getHiredate(), update.getHiredate(), Datatypes.DATA.getCode());
            coach.setHiredate(update.getHiredate());
        }
        if (!StringUtils.equals(coach.getLeavedate(), update.getLeavedate())) {
            CommonUtils.collectChgData(origin, updata, "leavedate", coach.getLeavedate(), update.getLeavedate(), Datatypes.DATA.getCode());
            coach.setLeavedate(update.getLeavedate());
        }
        if (!StringUtils.equals(coach.getCertificateCode(), update.getCertificateCode())) {
            CommonUtils.collectChgData(origin, updata, "certificateCode", coach.getCertificateCode(), update.getCertificateCode(), Datatypes.DATA.getCode());
            coach.setCertificateCode(update.getCertificateCode());
        }
        coach.setUpdateTime(LocalDateTime.now());
        coach.setUpdateBy("sys");
        return coach;
    }
    
    private DtCoach initUpdateDtCoach(Set<ChgData> origin, Set<ChgData> updata, DtCoach coach, CoachRequest update) {
        coach.setInscode(update.getInscode());
        if (!StringUtils.equals(coach.getName(), update.getName())) {
            CommonUtils.collectChgData(origin, updata, "name", coach.getName(), update.getName(), Datatypes.DATA.getCode());
            coach.setName(update.getName());
        }
        if (!StringUtils.equals(coach.getSex().toString(), update.getSex().toString())) {
            CommonUtils.collectChgData(origin, updata, "sex", coach.getSex().toString(), update.getSex().toString(), Datatypes.DATA.getCode());
            coach.setSex(update.getSex());
        }
        if (!StringUtils.equals(coach.getIdcard(), update.getIdcard())) {
            CommonUtils.collectChgData(origin, updata, "idcard", coach.getIdcard(), update.getIdcard(), Datatypes.DATA.getCode());
            coach.setIdcard(update.getIdcard());
        }
        if (!StringUtils.equals(coach.getMobile(), update.getMobile())) {
            CommonUtils.collectChgData(origin, updata, "mobile", coach.getMobile(), update.getMobile(), Datatypes.DATA.getCode());
            coach.setMobile(update.getMobile());
        }
        if (!StringUtils.equals(coach.getAddress(), update.getAddress())) {
            CommonUtils.collectChgData(origin, updata, "address", coach.getAddress(), update.getAddress(), Datatypes.DATA.getCode());
            coach.setAddress(update.getAddress());
        }
        if (Objects.nonNull(update.getPhoto())) {
            if (!StringUtils.equals(coach.getPhoto(), update.getPhoto().toString())) {
                CommonUtils.collectChgData(origin, updata, "photo", coach.getPhoto(), update.getPhoto().toString(), Datatypes.FILE.getCode());
                coach.setPhoto(update.getPhoto().toString());
            }
        }
        if (Objects.nonNull(update.getPhoto1())) {
            if (!StringUtils.equals(coach.getPhoto1(), update.getPhoto1().toString())) {
                CommonUtils.collectChgData(origin, updata, "photo1", coach.getPhoto1(), update.getPhoto1().toString(), Datatypes.FILE.getCode());
                coach.setPhoto1(update.getPhoto1().toString());
            }
        }
        if (Objects.nonNull(update.getPhoto2())) {
            if (!StringUtils.equals(coach.getPhoto2(), update.getPhoto2().toString())) {
                CommonUtils.collectChgData(origin, updata, "photo2", coach.getPhoto2(), update.getPhoto2().toString(), Datatypes.FILE.getCode());
                coach.setPhoto2(update.getPhoto2().toString());
            }
        }
        if (Objects.nonNull(update.getDrilicenseprint())) {
            if (!StringUtils.equals(coach.getDrilicenseprint(), update.getDrilicenseprint().toString())) {
                CommonUtils.collectChgData(origin, updata, "drilicenseprint", coach.getDrilicenseprint(), update.getDrilicenseprint().toString(), Datatypes.FILE.getCode());
                coach.setDrilicenseprint(update.getDrilicenseprint().toString());
            }
        }

        if (Objects.nonNull(update.getFingerprint())) {
            if (!StringUtils.equals(coach.getFingerprint(), update.getFingerprint().toString())) {
                CommonUtils.collectChgData(origin, updata, "fingerprint", coach.getFingerprint(), update.getFingerprint().toString(), Datatypes.FILE.getCode());
                coach.setFingerprint(update.getFingerprint().toString());
            }
        }
        if (!StringUtils.equals(coach.getDrilicence(), update.getDrilicence())) {
            CommonUtils.collectChgData(origin, updata, "drilicence", coach.getDrilicence(), update.getDrilicence(), Datatypes.DATA.getCode());
            coach.setDrilicence(update.getDrilicence());
        }
        if (!StringUtils.equals(coach.getFstdrilicdate(), update.getFstdrilicdate())) {
            CommonUtils.collectChgData(origin, updata, "fstdrilicdate", coach.getFstdrilicdate(), update.getFstdrilicdate(), Datatypes.DATA.getCode());
            coach.setFstdrilicdate(update.getFstdrilicdate());
        }
        if (!StringUtils.equals(coach.getOccupationno(), update.getOccupationno())) {
            CommonUtils.collectChgData(origin, updata, "occupationno", coach.getOccupationno(), update.getOccupationno(), Datatypes.DATA.getCode());
            coach.setOccupationno(update.getOccupationno());
        }

        if (StringUtils.isNotEmpty(update.getOccupationlevel())) {
            if (!StringUtils.equals(coach.getOccupationlevel().toString(), update.getOccupationlevel())) {
                CommonUtils.collectChgData(origin, updata, "occupationlevel", coach.getOccupationlevel().toString(), update.getOccupationlevel(), Datatypes.DATA.getCode());
                coach.setOccupationlevel(Integer.parseInt(update.getOccupationlevel()));
            }
        }
        if (!StringUtils.equals(coach.getDripermitted(), update.getDripermitted())) {
            CommonUtils.collectChgData(origin, updata, "dripermitted", coach.getDripermitted(), update.getDripermitted(), Datatypes.DATA.getCode());
            coach.setDripermitted(update.getDripermitted());
        }
        if (!StringUtils.equals(coach.getTeachpermitted(), update.getTeachpermitted())) {
            CommonUtils.collectChgData(origin, updata, "teachpermitted", coach.getTeachpermitted(), update.getTeachpermitted(), Datatypes.DATA.getCode());
            coach.setTeachpermitted(update.getTeachpermitted());
        }
        if (!StringUtils.equals(coach.getEmploystatus().toString(), update.getEmploystatus())) {
            CommonUtils.collectChgData(origin, updata, "employstatus", coach.getEmploystatus().toString(), update.getEmploystatus(), Datatypes.DATA.getCode());
            coach.setEmploystatus(Integer.parseInt(update.getEmploystatus()));
        }
        if (!StringUtils.equals(coach.getHiredate(), update.getHiredate())) {
            CommonUtils.collectChgData(origin, updata, "hiredate", coach.getHiredate(), update.getHiredate(), Datatypes.DATA.getCode());
            coach.setHiredate(update.getHiredate());
        }
        if (!StringUtils.equals(coach.getLeavedate(), update.getLeavedate())) {
            CommonUtils.collectChgData(origin, updata, "leavedate", coach.getLeavedate(), update.getLeavedate(), Datatypes.DATA.getCode());
            coach.setLeavedate(update.getLeavedate());
        }
        if (!StringUtils.equals(coach.getCertificateCode(), update.getCertificateCode())) {
            CommonUtils.collectChgData(origin, updata, "certificateCode", coach.getCertificateCode(), update.getCertificateCode(), Datatypes.DATA.getCode());
            coach.setCertificateCode(update.getCertificateCode());
        }
        coach.setUpdateTime(LocalDateTime.now());
        coach.setUpdateBy("sys");
        return coach;
    }

    @Override
    public RestResult delete(String coachnum) {
        DtCoach dtCoach = coachService.queryByCoachnum(coachnum);
        if (Objects.isNull(dtCoach)) {
            return RestResult.fail(ResponseCode.COACH_NOT_EXIST);
        }
        dtCoach.setDeleted(Delstatus.DELETE.getCode());
        int result = coachService.updateDtCoach(dtCoach);
        if (result > 0) {
            return RestResult.success();
        } else {
            return RestResult.fail(ResponseCode.FAILED);
        }
    }

    @Override
    public RestResult transferPre(TransferCoachRequest transferCoachRequest) {
        logger.info("教练员转入备案接口请求参数：{}", JSONObject.toJSONString(transferCoachRequest));
        DtSchool dtSchool = schoolService.queryByInscode(transferCoachRequest.getInscode());
        if (Objects.isNull(dtSchool)) {
            return RestResult.fail(ResponseCode.SCHOO_NOT_EXIST);
        }
        if (!CheckStatus.CHECKED.getCode().equals(dtSchool.getCheckStatus())) {
            return RestResult.fail(ResponseCode.SCHOO_NOT_CHECKED_STATUS);
        }
        if (!SyncStatus.COMPLETE.getCode().equals(dtSchool.getSyncStatus())) {
            return RestResult.fail(ResponseCode.SCHOO_NOT_COMPLETE_STATUS);
        }

        DtCoach oldCoach = coachService.queryByIdcard(transferCoachRequest.getIdcard());
        if(ObjectUtil.isEmpty(oldCoach)){
            logger.info("教练员[{}]基础信息不存在或已删除，请先备案", transferCoachRequest.getIdcard());
            return RestResult.fail(ResponseCode.COACH_NOT_COMPLETE_STATUS);
        }

        DtTransferCoach query = new DtTransferCoach();
        query.setInscode(transferCoachRequest.getInscode());
        query.setIdcard(transferCoachRequest.getIdcard());
        DtTransferCoach transferCoach = this.transferCoachService.getOne(new LambdaQueryWrapper<DtTransferCoach>().eq(DtTransferCoach::getIdcard, transferCoachRequest.getIdcard()));
        if (Objects.nonNull(transferCoach) && "0".equals(transferCoach.getSyncStatus().toString())) {
            return RestResult.fail(ResponseCode.TRANSFER_COACH_REPEAT);
        }
        DtTransferCoach insert = new DtTransferCoach();
        insert.setTransfernum(generateNoUtil.generateNum(InscodeEnum.COACH.getCode()));
        BeanUtils.copyProperties(transferCoachRequest, insert);
        insert.setSchoolName(dtSchool.getName());
        insert.setCoachName(transferCoachRequest.getName());
        insert.setSyncStatus(SyncStatus.SUMIT.getCode());
        insert.setCheckStatus(CheckStatus.WAIT.getCode());
        insert.setCreateTime(LocalDateTime.now());
        insert.setCreateBy("sys");
        insert.setUpdateTime(LocalDateTime.now());
        insert.setUpdateBy("sys");
        int i = transferCoachService.insertDtTransferCoach(insert);
        if (i > 0) {
            TransferCoachResponse response = new TransferCoachResponse();
            response.setTransfernum(insert.getTransfernum());
            return RestResult.success(response);
        } else {
            return RestResult.fail(ResponseCode.FAILED);
        }
    }

    @Override
    public RestResult transferSubmit(CoachSubmitRequest coachSubmitRequest) {
        logger.info("教练员转入提交接口请求参数：{}", JSONObject.toJSONString(coachSubmitRequest));
        DtTransferCoach transferCoach = this.transferCoachService.getOne(new LambdaQueryWrapper<DtTransferCoach>().eq(DtTransferCoach::getTransfernum, coachSubmitRequest.getTransfernum()));
        if (ObjectUtil.isEmpty(transferCoach)) {
            return RestResult.fail(ResponseCode.FAILED);
        }
        if(transferCoach.getSyncStatus() != 2){
            logger.info("教练员[{}]转入备案未通过，请先备案", transferCoach.getIdcard());
            return RestResult.fail(ResponseCode.COACH_NOT_COMPLETE_STATUS);
        }
        /*
        List<DtCoach> oldCoachs = coachService.list(new LambdaQueryWrapper<DtCoach>().eq(DtCoach::getIdcard, transferCoach.getIdcard()));
        if(ObjectUtil.isEmpty(oldCoachs)){
            logger.info("教练员[{}]基础信息不存在", transferCoach.getIdcard());
            return RestResult.fail(ResponseCode.FAILED);
        }
         */
        DtCoach oldCoach = coachService.queryByIdcard(transferCoach.getIdcard());
        if(ObjectUtil.isEmpty(oldCoach)){
            logger.info("教练员[{}]基础信息不存在或已删除，请先备案", transferCoach.getIdcard());
            return RestResult.fail(ResponseCode.COACH_NOT_COMPLETE_STATUS);
        }
        DtCoach update = new DtCoach();
        update.setId(oldCoach.getId());
        update.setDeleted(1);
        update.setDeletedAt(LocalDateTime.now());
        this.coachService.updateDtCoach(update);
        DtCoach coach = this.initDtTransferCoach(oldCoach, transferCoach);
        int i = coachService.insertDtCoach(coach);
        if (i > 0) {
            CoachResponse response = new CoachResponse();
            response.setCoachnum(coach.getCoachnum());
            return RestResult.success(response);
        } else {
            return RestResult.fail(ResponseCode.FAILED);
        }
    }

    private DtCoach initDtTransferCoach(DtCoach oldCoach, DtTransferCoach transferCoach) {
        DtCoach coach = new DtCoach();
        coach.setCoachnum(generateNoUtil.generateNum(InscodeEnum.COACH.getCode()));
        coach.setInscode(transferCoach.getInscode());
        coach.setName(transferCoach.getCoachName());
        coach.setIdcard(transferCoach.getIdcard());
        coach.setPhoto3(transferCoach.getPhoto3());
        coach.setPhoto4(transferCoach.getPhoto4());
        if (Objects.nonNull(transferCoach.getSex())) {
            coach.setSex(transferCoach.getSex());
        } else {
            coach.setSex(oldCoach.getSex());
        }
        if (StringUtils.isNotEmpty(transferCoach.getMobile())) {
            coach.setMobile(transferCoach.getMobile());
        } else {
            coach.setMobile(oldCoach.getMobile());
        }
        if (StringUtils.isNotEmpty(transferCoach.getAddress())) {
            coach.setAddress(transferCoach.getAddress());
        } else {
            coach.setAddress(oldCoach.getAddress());
        }
        if (StringUtils.isNotEmpty(transferCoach.getPhoto())) {
            coach.setPhoto(transferCoach.getPhoto());
        } else {
            coach.setPhoto(oldCoach.getPhoto());
        }
        if (StringUtils.isNotEmpty(transferCoach.getPhoto1())) {
            coach.setPhoto1(transferCoach.getPhoto1());
        } else {
            coach.setPhoto1(oldCoach.getPhoto1());
        }
        if (StringUtils.isNotEmpty(transferCoach.getPhoto2())) {
            coach.setPhoto2(transferCoach.getPhoto2());
        } else {
            coach.setPhoto2(oldCoach.getPhoto2());
        }
        if (StringUtils.isNotEmpty(transferCoach.getFingerprint())) {
            coach.setFingerprint(transferCoach.getFingerprint());
        } else {
            coach.setFingerprint(oldCoach.getFingerprint());
        }
        if (StringUtils.isNotEmpty(transferCoach.getDrilicenseprint())) {
            coach.setDrilicenseprint(transferCoach.getDrilicenseprint());
        } else {
            coach.setDrilicenseprint(oldCoach.getDrilicenseprint());
        }
        coach.setDrilicence(oldCoach.getDrilicence());
        coach.setFstdrilicdate(oldCoach.getFstdrilicdate());
        coach.setOccupationno(oldCoach.getOccupationno());
        coach.setOccupationlevel(oldCoach.getOccupationlevel());
        coach.setEmploystatus(oldCoach.getEmploystatus());
        coach.setDripermitted(oldCoach.getDripermitted());
        coach.setTeachpermitted(oldCoach.getTeachpermitted());
        coach.setHiredate(oldCoach.getHiredate());
        coach.setLeavedate(oldCoach.getLeavedate());
        coach.setSyncStatus(SyncStatus.SUMIT.getCode());
        coach.setCheckStatus(CheckStatus.WAIT.getCode());
        coach.setCreateTime(LocalDateTime.now());
        coach.setCreateBy("sys");
        coach.setUpdateTime(LocalDateTime.now());
        coach.setUpdateBy("sys");
        if (StringUtils.isNotEmpty(transferCoach.getCertificateCode())) {
            coach.setCertificateCode(transferCoach.getCertificateCode());
        } else {
            coach.setCertificateCode(oldCoach.getCertificateCode());
        }
        return coach;
    }
}
