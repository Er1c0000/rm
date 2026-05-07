package com.dtsp.monitor.server.web.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.dtsp.monitor.base.common.utils.StringUtils;
import com.dtsp.monitor.data.system.pub.domain.DtSchool;
import com.dtsp.monitor.data.system.pub.domain.DtSchoolChgbasedata;
import com.dtsp.monitor.data.system.pub.domain.DtSecurity;
import com.dtsp.monitor.data.system.pub.enums.*;
import com.dtsp.monitor.data.system.pub.service.IDtSchoolChgbasedataService;
import com.dtsp.monitor.data.system.pub.service.IDtSchoolService;
import com.dtsp.monitor.data.system.pub.service.IDtSecurityService;
import com.dtsp.monitor.data.system.pub.utils.ChgData;
import com.dtsp.monitor.data.system.pub.utils.CommonUtils;
import com.dtsp.monitor.data.system.pub.utils.GenerateNoUtil;
import com.dtsp.monitor.server.web.common.enums.ResponseCode;
import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.request.SecurityguardRequest;
import com.dtsp.monitor.server.web.request.SecurityguardUpdateRequest;
import com.dtsp.monitor.server.web.response.SecurityguardResponse;
import com.dtsp.monitor.server.web.service.SecurityguardService;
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
public class SecurityguardServiceImpl implements SecurityguardService {
    private static final Logger logger = LoggerFactory.getLogger(SecurityguardServiceImpl.class);
    @Autowired
    private IDtSchoolService schoolService;
    @Autowired
    private IDtSecurityService securityService;
    @Autowired
    private IDtSchoolChgbasedataService chgService;
    @Autowired
    private GenerateNoUtil generateNoUtil;



    private DtSecurity initSecurityguard(DtSchool dtSchool, SecurityguardRequest securityguardRequest) {
        DtSecurity security = new DtSecurity();
        security.setSecunum(generateNoUtil.generateNum(InscodeEnum.SECURITY.getCode()));
        security.setInscode(securityguardRequest.getInscode());
        security.setSchoolName(dtSchool.getName());
        security.setName(securityguardRequest.getName());
        security.setSex(securityguardRequest.getSex());
        security.setIdcard(securityguardRequest.getIdcard());
        security.setMobile(securityguardRequest.getMobile());
        security.setAddress(securityguardRequest.getAddress());
        security.setPhoto(securityguardRequest.getPhoto().toString());
        if (Objects.nonNull(securityguardRequest.getFingerprint())) {
            security.setFingerprint(securityguardRequest.getFingerprint().toString());
        }

        security.setDrilicence(securityguardRequest.getDrilicence());
        security.setFstdrilicdate(securityguardRequest.getFstdrilicdate());
        security.setDripermitted(securityguardRequest.getDripermitted());
        security.setTeachpermitted(securityguardRequest.getTeachpermitted());
        security.setEmploystatus(Integer.parseInt(securityguardRequest.getEmploystatus()));
        security.setHiredate(securityguardRequest.getHiredate());
        security.setLeavedate(securityguardRequest.getLeavedate());
        security.setSyncStatus(SyncStatus.SUMIT.getCode());
        security.setCheckStatus(CheckStatus.WAIT.getCode());
        security.setCreateTime(LocalDateTime.now());
        security.setCreateBy("sys");
        security.setUpdateTime(LocalDateTime.now());
        security.setUpdateBy("sys");
        return security;
    }


    private void initUpdateSecurityguard(Set<ChgData> origin, Set<ChgData> updata, DtSecurity security,
                                         SecurityguardRequest update) {
        if (!StringUtils.equals(security.getName(), update.getName())) {
            CommonUtils.collectChgData(origin, updata, "name", security.getName(), update.getName(), Datatypes.DATA.getCode());
            security.setName(update.getName());
        }
        if (!StringUtils.equals(security.getSex().toString(), update.getSex().toString())) {
            CommonUtils.collectChgData(origin, updata, "sex", security.getSex().toString(), update.getSex().toString(), Datatypes.DATA.getCode());
            security.setSex(update.getSex());
        }
        if (!StringUtils.equals(security.getIdcard(), update.getIdcard())) {
            CommonUtils.collectChgData(origin, updata, "idcard", security.getIdcard(), update.getIdcard(), Datatypes.DATA.getCode());
            security.setIdcard(update.getIdcard());
        }
        if (!StringUtils.equals(security.getMobile(), update.getMobile())) {
            CommonUtils.collectChgData(origin, updata, "mobile", security.getMobile(), update.getMobile(), Datatypes.DATA.getCode());
            security.setMobile(update.getMobile());
        }
        if (!StringUtils.equals(security.getAddress(), update.getAddress())) {
            CommonUtils.collectChgData(origin, updata, "address", security.getAddress(), update.getAddress(), Datatypes.DATA.getCode());
            security.setAddress(update.getAddress());
        }
        if (Objects.nonNull(update.getPhoto())) {
            if (!StringUtils.equals(security.getPhoto(), update.getPhoto().toString())) {
                CommonUtils.collectChgData(origin, updata, "photo", security.getPhoto(), update.getPhoto().toString(), Datatypes.FILE.getCode());
                security.setPhoto(update.getPhoto().toString());
            }
        }
        if (Objects.nonNull(update.getFingerprint())) {
            if (!StringUtils.equals(security.getFingerprint(), update.getFingerprint().toString())) {
                CommonUtils.collectChgData(origin, updata, "fingerprint", security.getFingerprint(), update.getFingerprint().toString(), Datatypes.FILE.getCode());
                security.setFingerprint(update.getFingerprint().toString());
            }
        }
        if (!StringUtils.equals(security.getDrilicence(), update.getDrilicence())) {
            CommonUtils.collectChgData(origin, updata, "drilicence", security.getDrilicence(), update.getDrilicence(), Datatypes.DATA.getCode());
            security.setDrilicence(update.getDrilicence());
        }
        if (!StringUtils.equals(security.getFstdrilicdate(), update.getFstdrilicdate())) {
            CommonUtils.collectChgData(origin, updata, "fstdrilicdate", security.getFstdrilicdate(), update.getFstdrilicdate(), Datatypes.DATA.getCode());
            security.setFstdrilicdate(update.getFstdrilicdate());
        }
        if (!StringUtils.equals(security.getDripermitted(), update.getDripermitted())) {
            CommonUtils.collectChgData(origin, updata, "dripermitted", security.getDripermitted(), update.getDripermitted(), Datatypes.DATA.getCode());
            security.setDripermitted(update.getDripermitted());
        }
        if (!StringUtils.equals(security.getTeachpermitted(), update.getTeachpermitted())) {
            CommonUtils.collectChgData(origin, updata, "teachpermitted", security.getTeachpermitted(), update.getTeachpermitted(), Datatypes.DATA.getCode());
            security.setTeachpermitted(update.getTeachpermitted());
        }
        if (!StringUtils.equals(security.getEmploystatus().toString(), update.getEmploystatus())) {
            CommonUtils.collectChgData(origin, updata, "employstatus", security.getEmploystatus().toString(), update.getEmploystatus(), Datatypes.DATA.getCode());
            security.setEmploystatus(Integer.parseInt(update.getEmploystatus()));
        }
        if (!StringUtils.equals(security.getHiredate(), update.getHiredate())) {
            CommonUtils.collectChgData(origin, updata, "hiredate", security.getHiredate(), update.getHiredate(), Datatypes.DATA.getCode());
            security.setHiredate(update.getHiredate());
        }
        if (!StringUtils.equals(security.getLeavedate(), update.getLeavedate())) {
            CommonUtils.collectChgData(origin, updata, "leavedate", security.getLeavedate(), update.getLeavedate(), Datatypes.DATA.getCode());
            security.setLeavedate(update.getLeavedate());
        }
        security.setUpdateTime(LocalDateTime.now());
        security.setUpdateBy("sys");
    }


    @Override
    public RestResult<SecurityguardResponse> saveOrUpdateSecurityguard(SecurityguardRequest securityguardRequest) {
        if (StringUtils.isEmpty(securityguardRequest.getSecunum())) { // 备案操作
            logger.info("备案安全员接口请求参数：{}", JSONObject.toJSONString(securityguardRequest));
            DtSchool dtSchool = schoolService.queryByInscode(securityguardRequest.getInscode());
            if (Objects.isNull(dtSchool)) {
                return RestResult.fail(ResponseCode.SCHOO_NOT_EXIST);
            }
            if (!CheckStatus.CHECKED.getCode().equals(dtSchool.getCheckStatus())) {
                return RestResult.fail(ResponseCode.SCHOO_NOT_CHECKED_STATUS);
            }
            if (!SyncStatus.COMPLETE.getCode().equals(dtSchool.getSyncStatus())) {
                return RestResult.fail(ResponseCode.SCHOO_NOT_COMPLETE_STATUS);
            }
            DtSecurity oldSecurity = securityService.queryByIdcard(securityguardRequest.getIdcard());
            if (Objects.nonNull(oldSecurity) && StringUtils.equals(securityguardRequest.getInscode(), oldSecurity.getInscode())) {
                return RestResult.fail(ResponseCode.SECURITY_REPEAT);
            }
            if (Objects.nonNull(oldSecurity) && !StringUtils.equals(securityguardRequest.getInscode(), oldSecurity.getInscode())) {
                return RestResult.fail(ResponseCode.SECURITY_EXIST);
            }
            DtSecurity security = this.initSecurityguard(dtSchool, securityguardRequest);
            int i = securityService.insertDtSecurity(security);
            if (i > 0) {
                SecurityguardResponse response = new SecurityguardResponse();
                response.setSecunum(security.getSecunum());
                return RestResult.success(response);
            } else {
                return RestResult.fail(ResponseCode.FAILED);
            }
        } else { // 修改操作
            logger.info("修改安全员接口请求参数：{}", JSONObject.toJSONString(securityguardRequest));
            DtSchool dtSchool = schoolService.queryByInscode(securityguardRequest.getInscode());
            if (Objects.isNull(dtSchool)) {
                return RestResult.fail(ResponseCode.SCHOO_NOT_EXIST);
            }
            DtSecurity oldSecurity = securityService.queryBySecunum(securityguardRequest.getSecunum());
            if (Objects.isNull(oldSecurity)) {
                return RestResult.fail(ResponseCode.SECURITY_NOT_EXIST);
            }
            Set<ChgData> origin = new HashSet<>();
            Set<ChgData> updata = new HashSet<>();
            this.initUpdateSecurityguard(origin, updata, oldSecurity, securityguardRequest);
            int i = securityService.updateDtSecurity(oldSecurity);
            DtSchoolChgbasedata data = CommonUtils.initChgData(securityguardRequest.getInscode(),
                    securityguardRequest.getSecunum(),
                    Chgtypes.SECURITY, origin, updata);
            chgService.insertDtSchoolChgbasedata(data);
            if (i > 0) {
                SecurityguardResponse response = new SecurityguardResponse();
                response.setSecunum(oldSecurity.getSecunum());
                return RestResult.success(response);
            } else {
                return RestResult.fail(ResponseCode.FAILED);
            }
        }
    }

    @Override
    public RestResult delete(String secunum) {
        logger.info("删除安全员接口请求参数：{}", secunum);
        DtSecurity dtSecurity = securityService.queryBySecunum(secunum);
        if (Objects.isNull(dtSecurity)) {
            return RestResult.fail(ResponseCode.EXAMINE_NOT_EXIST);
        }
        dtSecurity.setDeleted(Delstatus.DELETE.getCode());
        int result = securityService.updateDtSecurity(dtSecurity);
        if (result > 0) {
            return RestResult.success();
        } else {
            return RestResult.fail(ResponseCode.FAILED);
        }
    }
}
