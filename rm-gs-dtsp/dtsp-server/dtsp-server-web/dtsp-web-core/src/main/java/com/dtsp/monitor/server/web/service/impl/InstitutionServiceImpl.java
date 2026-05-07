package com.dtsp.monitor.server.web.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.alibaba.fastjson.JSONObject;
import com.dtsp.monitor.base.common.utils.StringUtils;
import com.dtsp.monitor.data.system.pub.domain.DtSchool;
import com.dtsp.monitor.data.system.pub.domain.DtSchoolChg;
import com.dtsp.monitor.data.system.pub.domain.DtSchoolChgbasedata;
import com.dtsp.monitor.data.system.pub.enums.*;
import com.dtsp.monitor.data.system.pub.service.IDtSchoolChgService;
import com.dtsp.monitor.data.system.pub.service.IDtSchoolChgbasedataService;
import com.dtsp.monitor.data.system.pub.service.IDtSchoolService;
import com.dtsp.monitor.data.system.pub.utils.ChgData;
import com.dtsp.monitor.data.system.pub.utils.CommonUtils;
import com.dtsp.monitor.data.system.pub.utils.GenerateNoUtil;
import com.dtsp.monitor.server.web.common.enums.ResponseCode;
import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.request.InstitutionRequest;
import com.dtsp.monitor.server.web.request.InstitutionUpdateRequest;
import com.dtsp.monitor.server.web.response.InstitutionResponse;
import com.dtsp.monitor.server.web.service.InstitutionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @Author tangziya
 * @Date: 2024-06-21
 * @Description:
 */
@Service
public class InstitutionServiceImpl implements InstitutionService {
    private static final Logger logger = LoggerFactory.getLogger(InstitutionServiceImpl.class);
    @Autowired
    private IDtSchoolService schoolService;
    @Autowired
    private IDtSchoolChgService chgService;
    @Autowired
    private GenerateNoUtil generateNoUtil;
    @Override
    public RestResult<InstitutionResponse> saveOrUpdateInstitution(InstitutionRequest institutionRequest) {
        if (StringUtils.isEmpty(institutionRequest.getInscode())) { // 备案操作
            logger.info("备案培训机构请求参数：{}", JSONObject.toJSONString(institutionRequest));
            DtSchool oldDtSchool = schoolService.queryBySchoolName(institutionRequest.getName());
            if (Objects.nonNull(oldDtSchool)) {
                return RestResult.fail(ResponseCode.SCHOOL_REPEAT);
            }
            DtSchool school = this.initDtSchool(institutionRequest);
            int i = schoolService.insertDtSchool(school);
            if (i > 0) {
                InstitutionResponse response = new InstitutionResponse();
                response.setInscode(school.getInscode());
                return RestResult.success(response);
            }
            return RestResult.fail(ResponseCode.FAILED);
        } else { // 修改操作
            logger.info("修改培训机构接口：{}", JSONObject.toJSONString(institutionRequest));
            DtSchool oldSchool = schoolService.queryByInscode(institutionRequest.getInscode());
            if (Objects.isNull(oldSchool)) {
                return RestResult.fail(ResponseCode.SCHOO_NOT_EXIST);
            }
            // 如果需要记录变更，取消注释并启用以下逻辑
             Set<ChgData> origin = new HashSet<>();
             Set<ChgData> updata = new HashSet<>();
             DtSchool school = this.initDtUpdateSchool(origin, updata, oldSchool, institutionRequest);
             DtSchoolChg data = this.initChgData(institutionRequest.getInscode(), origin, updata);
//            DtSchool school = BeanUtil.copyProperties(institutionRequest, DtSchool.class);
            school.setId(oldSchool.getId()); // 确保更新的是正确的记录
            int i = schoolService.updateDtSchool(school);
            if (i > 0) {
                InstitutionResponse response = new InstitutionResponse();
                response.setInscode(school.getInscode());
                return RestResult.success(response);
            }
            return RestResult.fail(ResponseCode.FAILED);
        }
    }

    @Override
    public RestResult<DtSchool> queryschoolStatus(String inscode) {
        DtSchool dtSchool = schoolService.queryByInscode(inscode);
        if (Objects.isNull(dtSchool)) {
            return RestResult.fail(ResponseCode.SCHOO_NOT_EXIST);
        }
        if (!CheckStatus.CHECKED.getCode().equals(dtSchool.getCheckStatus())) {
            return RestResult.fail(ResponseCode.SCHOO_NOT_CHECKED_STATUS);
        }
        if (!SyncStatus.COMPLETE.getCode().equals(dtSchool.getSyncStatus())) {
            return RestResult.fail(ResponseCode.SCHOO_NOT_COMPLETE_STATUS);
        }
        return RestResult.success(dtSchool);
    }

    private DtSchool initDtSchool(InstitutionRequest institutionRequest) {
        DtSchool school = new DtSchool();
        school.setInscode(generateNoUtil.generateNum(InscodeEnum.SCHOOL.getCode()));
        school.setProvince(institutionRequest.getDistrict().substring(0, 2) + "0000");
        school.setCity(institutionRequest.getDistrict().substring(0, 4) + "00");
        school.setDistrict(institutionRequest.getDistrict());
        school.setName(institutionRequest.getName());
        school.setShortname(institutionRequest.getShortname());
        school.setLicetime(institutionRequest.getLicetime());
        school.setLicnum(institutionRequest.getLicnum());
        school.setBusiness(institutionRequest.getBusiness());
        school.setCreditcode(institutionRequest.getCreditcode());
        school.setAddress(institutionRequest.getAddress());
        school.setPostcode(institutionRequest.getPostcode());
        school.setLegal(institutionRequest.getLegal());
        school.setContact(institutionRequest.getContact());
        school.setPhone(institutionRequest.getPhone());
        school.setBusiscope(institutionRequest.getBusiscope());
        school.setBusistatus(Integer.parseInt(institutionRequest.getBusistatus()));
        school.setSchoollevel(Integer.parseInt(institutionRequest.getLevel()));
        school.setCoachnumber(institutionRequest.getCoachnumber().toString());
        school.setGrasupvnum(institutionRequest.getGrasupvnum().toString());
        school.setSafmngnum(institutionRequest.getSafmngnum().toString());
        school.setTracarnum(institutionRequest.getTracarnum().toString());
        school.setClassroom(institutionRequest.getClassroom().toString());
        school.setThclassroom(institutionRequest.getThclassroom().toString());
        school.setPraticefield(institutionRequest.getPraticefield().toString());
        school.setSyncStatus(SyncStatus.SUMIT.getCode());
        school.setCheckStatus(CheckStatus.WAIT.getCode());
        school.setCreateTime(LocalDateTime.now());
        school.setCreateBy("sys");
        school.setUpdateTime(LocalDateTime.now());
        school.setUpdateBy("sys");
        return school;
    }


    private DtSchool initDtUpdateSchool(Set<ChgData> origin, Set<ChgData> updata, DtSchool school, InstitutionRequest update) {
        if (!StringUtils.equals(school.getDistrict(), update.getDistrict())) {
            CommonUtils.collectChgData(origin, updata, "province", school.getProvince(), update.getDistrict().substring(0, 2) + "0000", Datatypes.DATA.getCode());
            CommonUtils.collectChgData(origin, updata, "city", school.getCity(), update.getDistrict().substring(0, 4) + "00", Datatypes.DATA.getCode());
            CommonUtils.collectChgData(origin, updata, "district", school.getDistrict(), update.getDistrict(), Datatypes.DATA.getCode());
            school.setProvince(update.getDistrict().substring(0, 2) + "0000");
            school.setCity(update.getDistrict().substring(0, 4) + "00");
            school.setDistrict(update.getDistrict());
        }
        if (!StringUtils.equals(school.getName(), update.getName())) {
            CommonUtils.collectChgData(origin, updata, "name", school.getName(), update.getName(), Datatypes.DATA.getCode());
            school.setName(update.getName());
        }
        if (!StringUtils.equals(school.getShortname(), update.getShortname())) {
            CommonUtils.collectChgData(origin, updata, "shortname", school.getShortname(), update.getShortname(), Datatypes.DATA.getCode());
            school.setShortname(update.getShortname());
        }
        if (!StringUtils.equals(school.getLicetime(), update.getLicetime())) {
            CommonUtils.collectChgData(origin, updata, "licetime", school.getLicetime(), update.getLicetime(), Datatypes.DATA.getCode());
            school.setLicetime(update.getLicetime());
        }
        if (!StringUtils.equals(school.getLicnum(), update.getLicnum())) {
            CommonUtils.collectChgData(origin, updata, "licnum", school.getLicnum(), update.getLicnum(), Datatypes.DATA.getCode());
            school.setLicnum(update.getLicnum());
        }
        if (!StringUtils.equals(school.getBusiness(), update.getBusiness())) {
            CommonUtils.collectChgData(origin, updata, "business", school.getBusiness(), update.getBusiness(), Datatypes.DATA.getCode());
            school.setBusiness(update.getBusiness());
        }
        if (!StringUtils.equals(school.getCreditcode(), update.getCreditcode())) {
            CommonUtils.collectChgData(origin, updata, "creditcode", school.getCreditcode(), update.getCreditcode(), Datatypes.DATA.getCode());
            school.setCreditcode(update.getCreditcode());
        }
        if (!StringUtils.equals(school.getAddress(), update.getAddress())) {
            CommonUtils.collectChgData(origin, updata, "creditcode", school.getAddress(), update.getAddress(), Datatypes.DATA.getCode());
            school.setAddress(update.getAddress());
        }
        if (!StringUtils.equals(school.getPostcode(), update.getPostcode())) {
            CommonUtils.collectChgData(origin, updata, "postcode", school.getPostcode(), update.getPostcode(), Datatypes.DATA.getCode());
            school.setPostcode(update.getPostcode());
        }
        if (!StringUtils.equals(school.getLegal(), update.getLegal())) {
            CommonUtils.collectChgData(origin, updata, "legal", school.getLegal(), update.getLegal(), Datatypes.DATA.getCode());
            school.setLegal(update.getLegal());
        }
        if (!StringUtils.equals(school.getContact(), update.getContact())) {
            CommonUtils.collectChgData(origin, updata, "contact", school.getContact(), update.getContact(), Datatypes.DATA.getCode());
            school.setContact(update.getContact());
        }
        if (!StringUtils.equals(school.getPhone(), update.getPhone())) {
            CommonUtils.collectChgData(origin, updata, "phone", school.getPhone(), update.getPhone(), Datatypes.DATA.getCode());
            school.setPhone(update.getPhone());
        }
        if (!StringUtils.equals(school.getBusiscope(), update.getBusiscope())) {
            CommonUtils.collectChgData(origin, updata, "busiscope", school.getBusiscope(), update.getBusiscope(), Datatypes.DATA.getCode());
            school.setBusiscope(update.getBusiscope());
        }
        if (!StringUtils.equals(school.getBusistatus().toString(), update.getBusistatus())) {
            CommonUtils.collectChgData(origin, updata, "busistatus", school.getBusistatus().toString(), update.getBusistatus(), Datatypes.DATA.getCode());
            school.setBusistatus(Integer.parseInt(update.getBusistatus()));
        }
        if (!StringUtils.equals(school.getSchoollevel().toString(), update.getLevel())) {
            CommonUtils.collectChgData(origin, updata, "schoollevel", school.getSchoollevel().toString(), update.getLevel(), Datatypes.DATA.getCode());
            school.setSchoollevel(Integer.parseInt(update.getLevel()));
        }
        if (!StringUtils.equals(school.getCoachnumber(), update.getCoachnumber().toString())) {
            CommonUtils.collectChgData(origin, updata, "coachnumber", school.getCoachnumber(), update.getCoachnumber().toString(), Datatypes.DATA.getCode());
            school.setCoachnumber(update.getCoachnumber().toString());
        }
        if (!StringUtils.equals(school.getGrasupvnum(), update.getGrasupvnum().toString())) {
            CommonUtils.collectChgData(origin, updata, "grasupvnum", school.getGrasupvnum(), update.getGrasupvnum().toString(), Datatypes.DATA.getCode());
            school.setGrasupvnum(update.getGrasupvnum().toString());
        }
        if (!StringUtils.equals(school.getSafmngnum(), update.getSafmngnum().toString())) {
            CommonUtils.collectChgData(origin, updata, "safmngnum", school.getSafmngnum(), update.getSafmngnum().toString(), Datatypes.DATA.getCode());
            school.setSafmngnum(update.getSafmngnum().toString());
        }
        if (!StringUtils.equals(school.getTracarnum(), update.getTracarnum().toString())) {
            CommonUtils.collectChgData(origin, updata, "tracarnum", school.getTracarnum(), update.getTracarnum().toString(), Datatypes.DATA.getCode());
            school.setTracarnum(update.getTracarnum().toString());
        }
        if (Objects.nonNull(update.getClassroom())) {
            if (!StringUtils.equals(school.getClassroom(), update.getClassroom().toString())) {
                CommonUtils.collectChgData(origin, updata, "classroom", school.getClassroom(), update.getClassroom().toString(), Datatypes.DATA.getCode());
                school.setClassroom(update.getClassroom().toString());
            }
        }
        if (Objects.nonNull(update.getThclassroom())) {
            if (!StringUtils.equals(school.getThclassroom(), update.getThclassroom().toString())) {
                CommonUtils.collectChgData(origin, updata, "thclassroom", school.getThclassroom(), update.getThclassroom().toString(), Datatypes.DATA.getCode());
                school.setThclassroom(update.getThclassroom().toString());
            }
        }
        if (!StringUtils.equals(school.getPraticefield(), update.getPraticefield().toString())) {
            CommonUtils.collectChgData(origin, updata, "praticefield", school.getPraticefield(), update.getPraticefield().toString(), Datatypes.DATA.getCode());
            school.setPraticefield(update.getPraticefield().toString());
        }
        school.setUpdateTime(LocalDateTime.now());
        school.setUpdateBy("sys");
        return school;
    }

    private DtSchoolChg initChgData(String inscode, Set<ChgData> origin, Set<ChgData> updata) {
        DtSchoolChg data = new DtSchoolChg();
        data.setInscode(inscode);
        data.setChgTime(LocalDateTime.now());
        data.setOldData(JSONObject.toJSONString(origin));
        data.setNewData(JSONObject.toJSONString(updata));
        data.setSourcesType(SourcesType.JISHI.getCode());
        return data;
    }

}
