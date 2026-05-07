package com.dtsp.monitor.server.web.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.dtsp.monitor.base.common.utils.StringUtils;
import com.dtsp.monitor.data.system.pub.domain.DtExamine;
import com.dtsp.monitor.data.system.pub.domain.DtSchool;
import com.dtsp.monitor.data.system.pub.domain.DtSchoolChgbasedata;
import com.dtsp.monitor.data.system.pub.enums.*;
import com.dtsp.monitor.data.system.pub.service.IDtExamineService;
import com.dtsp.monitor.data.system.pub.service.IDtSchoolChgbasedataService;
import com.dtsp.monitor.data.system.pub.service.IDtSchoolService;
import com.dtsp.monitor.data.system.pub.utils.ChgData;
import com.dtsp.monitor.data.system.pub.utils.CommonUtils;
import com.dtsp.monitor.data.system.pub.utils.GenerateNoUtil;
import com.dtsp.monitor.server.web.common.enums.ResponseCode;
import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.request.ExaminerRequest;
import com.dtsp.monitor.server.web.request.ExaminerUpdateRequest;
import com.dtsp.monitor.server.web.response.ExaminerResponse;
import com.dtsp.monitor.server.web.service.ExaminerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
public class ExaminerServiceImpl implements ExaminerService {

    private static final Logger logger = LoggerFactory.getLogger(ExaminerServiceImpl.class);
    @Autowired
    private IDtSchoolService schoolService;
    @Autowired
    private IDtExamineService examineService;
    @Autowired
    private IDtSchoolChgbasedataService chgService;
    @Autowired
    private GenerateNoUtil generateNoUtil;

    @Override
    public RestResult<ExaminerResponse> saveOrUpdateExaminer(ExaminerRequest examinerRequest) {
        if (StringUtils.isEmpty(examinerRequest.getExamnum())) { // 备案操作
            logger.info("备案考核员接口请求参数：{}", JSONObject.toJSONString(examinerRequest));
            DtSchool dtSchool = schoolService.queryByInscode(examinerRequest.getInscode());
            if (Objects.isNull(dtSchool)) {
                return RestResult.fail(ResponseCode.SCHOO_NOT_EXIST);
            }
            if (!CheckStatus.CHECKED.getCode().equals(dtSchool.getCheckStatus())) {
                return RestResult.fail(ResponseCode.SCHOO_NOT_CHECKED_STATUS);
            }
            if (!SyncStatus.COMPLETE.getCode().equals(dtSchool.getSyncStatus())) {
                return RestResult.fail(ResponseCode.SCHOO_NOT_COMPLETE_STATUS);
            }
            DtExamine oldExamine = examineService.queryByIdcard(examinerRequest.getIdcard());
            if (Objects.nonNull(oldExamine) && StringUtils.equals(examinerRequest.getInscode(), oldExamine.getInscode())) {
                return RestResult.fail(ResponseCode.EXAMINE_REPEAT);
            }
            if (Objects.nonNull(oldExamine) && !StringUtils.equals(examinerRequest.getInscode(), oldExamine.getInscode())) {
                return RestResult.fail(ResponseCode.EXAMINE_EXIST);
            }
            DtExamine examine = this.initExamine(dtSchool, examinerRequest);
            int i = examineService.insertDtExamine(examine);
            if (i > 0) {
                ExaminerResponse response = new ExaminerResponse();
                response.setExamnum(examine.getExamnum());
                return RestResult.success(response);
            } else {
                return RestResult.fail(ResponseCode.FAILED);
            }
        } else { // 修改操作
            logger.info("修改考核员接口请求参数：{}", JSONObject.toJSONString(examinerRequest));
            DtSchool dtSchool = schoolService.queryByInscode(examinerRequest.getInscode());
            if (Objects.isNull(dtSchool)) {
                return RestResult.fail(ResponseCode.SCHOO_NOT_EXIST);
            }
            DtExamine oldExamine = examineService.queryByExamnum(examinerRequest.getExamnum());
            if (Objects.isNull(oldExamine)) {
                return RestResult.fail(ResponseCode.EXAMINER_NOT_EXIST);
            }
            Set<ChgData> origin = new HashSet<>();
            Set<ChgData> updata = new HashSet<>();
            this.initUpdateExamine(origin, updata, oldExamine, examinerRequest);
            int i = examineService.updateDtExamine(oldExamine);
            DtSchoolChgbasedata data = CommonUtils.initChgData(examinerRequest.getInscode(), examinerRequest.getExamnum(),
                    Chgtypes.EXAMINER, origin, updata);
            chgService.insertDtSchoolChgbasedata(data);
            if (i > 0) {
                ExaminerResponse response = new ExaminerResponse();
                response.setExamnum(oldExamine.getExamnum());
                return RestResult.success(response);
            } else {
                return RestResult.fail(ResponseCode.FAILED);
            }
        }
    }

    private DtExamine initExamine(DtSchool dtSchool, ExaminerRequest examinerRequest) {
        DtExamine examine = new DtExamine();
        examine.setExamnum(generateNoUtil.generateNum(InscodeEnum.EXAMINE.getCode()));
        examine.setInscode(examinerRequest.getInscode());
        examine.setSchoolName(dtSchool.getName());
        examine.setName(examinerRequest.getName());
        examine.setSex(examinerRequest.getSex());
        examine.setIdcard(examinerRequest.getIdcard());
        examine.setMobile(examinerRequest.getMobile());
        examine.setAddress(examinerRequest.getAddress());
        examine.setPhoto(examinerRequest.getPhoto().toString());
        if (Objects.nonNull(examinerRequest.getFingerprint())) {
            examine.setFingerprint(examinerRequest.getFingerprint().toString());
        }
        examine.setDrilicence(examinerRequest.getDrilicence());
        examine.setFstdrilicdate(examinerRequest.getFstdrilicdate());
        if (StringUtils.isNotEmpty(examinerRequest.getOccupationlevel())) {
            examine.setOccupationlevel(Integer.parseInt(examinerRequest.getOccupationlevel()));
        }
        examine.setDripermitted(examinerRequest.getDripermitted());
        examine.setTeachpermitted(examinerRequest.getTeachpermitted());
        examine.setEmploystatus(Integer.parseInt(examinerRequest.getEmploystatus()));
        examine.setHiredate(examinerRequest.getHiredate());
        examine.setLeavedate(examinerRequest.getLeavedate());
        examine.setSyncStatus(SyncStatus.SUMIT.getCode());
        examine.setCheckStatus(CheckStatus.WAIT.getCode());
        examine.setCreateTime(LocalDateTime.now());
        examine.setCreateBy("sys");
        examine.setUpdateTime(LocalDateTime.now());
        examine.setUpdateBy("sys");
        return examine;
    }

    private DtExamine initUpdateExamine(Set<ChgData> origin, Set<ChgData> updata, DtExamine examine, ExaminerRequest update) {
        if (!StringUtils.equals(examine.getName(), update.getName())) {
            CommonUtils.collectChgData(origin, updata, "name", examine.getName(), update.getName(), Datatypes.DATA.getCode());
            examine.setName(update.getName());
        }
        if (!StringUtils.equals(examine.getSex().toString(), update.getSex().toString())) {
            CommonUtils.collectChgData(origin, updata, "sex", examine.getSex().toString(), update.getSex().toString(), Datatypes.DATA.getCode());
            examine.setSex(update.getSex());
        }
        if (!StringUtils.equals(examine.getIdcard(), update.getIdcard())) {
            CommonUtils.collectChgData(origin, updata, "idcard", examine.getIdcard(), update.getIdcard(), Datatypes.DATA.getCode());
            examine.setIdcard(update.getIdcard());
        }
        if (!StringUtils.equals(examine.getMobile(), update.getMobile())) {
            CommonUtils.collectChgData(origin, updata, "mobile", examine.getMobile(), update.getMobile(), Datatypes.DATA.getCode());
            examine.setMobile(update.getMobile());
        }
        if (!StringUtils.equals(examine.getAddress(), update.getAddress())) {
            CommonUtils.collectChgData(origin, updata, "address", examine.getAddress(), update.getAddress(), Datatypes.DATA.getCode());
            examine.setAddress(update.getAddress());
        }
        if (Objects.nonNull(update.getPhoto())) {
            if (!StringUtils.equals(examine.getPhoto(), update.getPhoto().toString())) {
                CommonUtils.collectChgData(origin, updata, "photo", examine.getPhoto(), update.getPhoto().toString(), Datatypes.FILE.getCode());
                examine.setPhoto(update.getPhoto().toString());
            }
        }
        if (Objects.nonNull(update.getFingerprint())) {
            if (!StringUtils.equals(examine.getFingerprint(), update.getFingerprint().toString())) {
                CommonUtils.collectChgData(origin, updata, "fingerprint", examine.getFingerprint(), update.getFingerprint().toString(), Datatypes.FILE.getCode());
                examine.setFingerprint(update.getFingerprint().toString());
            }
        }
        if (!StringUtils.equals(examine.getDrilicence(), update.getDrilicence())) {
            CommonUtils.collectChgData(origin, updata, "drilicence", examine.getDrilicence(), update.getDrilicence(), Datatypes.DATA.getCode());
            examine.setDrilicence(update.getDrilicence());
        }
        if (!StringUtils.equals(examine.getFstdrilicdate(), update.getFstdrilicdate())) {
            CommonUtils.collectChgData(origin, updata, "fstdrilicdate", examine.getFstdrilicdate(), update.getFstdrilicdate(), Datatypes.DATA.getCode());
            examine.setFstdrilicdate(update.getFstdrilicdate());
        }
        if (StringUtils.isNotEmpty(update.getOccupationlevel())) {
            if (!StringUtils.equals(examine.getOccupationlevel().toString(), update.getOccupationlevel())) {
                CommonUtils.collectChgData(origin, updata, "occupationlevel", examine.getOccupationlevel().toString(), update.getOccupationlevel(), Datatypes.DATA.getCode());
                examine.setOccupationlevel(Integer.parseInt(update.getOccupationlevel()));
            }
        }
        if (!StringUtils.equals(examine.getDripermitted(), update.getDripermitted())) {
            CommonUtils.collectChgData(origin, updata, "dripermitted", examine.getDripermitted(), update.getDripermitted(), Datatypes.DATA.getCode());
            examine.setDripermitted(update.getDripermitted());
        }
        if (!StringUtils.equals(examine.getTeachpermitted(), update.getTeachpermitted())) {
            CommonUtils.collectChgData(origin, updata, "teachpermitted", examine.getTeachpermitted(), update.getTeachpermitted(), Datatypes.DATA.getCode());
            examine.setTeachpermitted(update.getTeachpermitted());
        }
        if (!StringUtils.equals(examine.getEmploystatus().toString(), update.getEmploystatus())) {
            CommonUtils.collectChgData(origin, updata, "employstatus", examine.getEmploystatus().toString(), update.getEmploystatus(), Datatypes.DATA.getCode());
            examine.setEmploystatus(Integer.parseInt(update.getEmploystatus()));
        }
        if (!StringUtils.equals(examine.getHiredate(), update.getHiredate())) {
            CommonUtils.collectChgData(origin, updata, "hiredate", examine.getHiredate(), update.getHiredate(), Datatypes.DATA.getCode());
            examine.setHiredate(update.getHiredate());
        }
        if (!StringUtils.equals(examine.getLeavedate(), update.getLeavedate())) {
            CommonUtils.collectChgData(origin, updata, "leavedate", examine.getLeavedate(), update.getLeavedate(), Datatypes.DATA.getCode());
            examine.setLeavedate(update.getLeavedate());
        }
        examine.setUpdateTime(LocalDateTime.now());
        examine.setUpdateBy("sys");
        return examine;
    }




    @Override
    public RestResult delete(String examnum) {
        DtExamine dtExamine = examineService.queryByExamnum(examnum);
        if (Objects.isNull(dtExamine)) {
            return RestResult.fail(ResponseCode.EXAMINE_NOT_EXIST);
        }
        dtExamine.setDeleted(Delstatus.DELETE.getCode());
        int result = examineService.updateDtExamine(dtExamine);
        if (result > 0) {
            return RestResult.success();
        } else {
            return RestResult.fail(ResponseCode.FAILED);
        }
    }
}
