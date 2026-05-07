package com.dtsp.monitor.server.web.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.dtsp.monitor.base.common.utils.StringUtils;
import com.dtsp.monitor.data.system.pub.domain.DtSchool;
import com.dtsp.monitor.data.system.pub.domain.DtSchoolChgbasedata;
import com.dtsp.monitor.data.system.pub.domain.DtSchoolFeerules;
import com.dtsp.monitor.data.system.pub.enums.*;
import com.dtsp.monitor.data.system.pub.service.IDtSchoolChgbasedataService;
import com.dtsp.monitor.data.system.pub.service.IDtSchoolFeerulesService;
import com.dtsp.monitor.data.system.pub.service.IDtSchoolService;
import com.dtsp.monitor.data.system.pub.utils.ChgData;
import com.dtsp.monitor.data.system.pub.utils.CommonUtils;
import com.dtsp.monitor.server.web.common.enums.ResponseCode;
import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.request.CharStandardRequest;
import com.dtsp.monitor.server.web.response.StuResponse;
import com.dtsp.monitor.server.web.service.CharStandardService;
import com.dtsp.monitor.server.web.service.InstitutionService;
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
 * @Date: 2024-07-09
 * @Description:
 */
@Service
public class CharStandardServiceImpl implements CharStandardService {
    private static final Logger logger = LoggerFactory.getLogger(CharStandardServiceImpl.class);
    @Autowired
    private IDtSchoolFeerulesService schoolFeerulesService;
    @Autowired
    private IDtSchoolService schoolService;
    @Autowired
    private InstitutionService institutionService;
    @Autowired
    private IDtSchoolChgbasedataService chgService;

    @Override
    public RestResult charStandard(CharStandardRequest charStandardRequest) {
        logger.info("备案及修改收费标准：{}", JSONObject.toJSONString(charStandardRequest));
        DtSchool oldDtSchool = schoolService.queryByInscode(charStandardRequest.getInscode());
        if (Objects.isNull(oldDtSchool)) {
            return RestResult.fail(ResponseCode.SCHOO_NOT_EXIST);
        }
        if (!CheckStatus.CHECKED.getCode().equals(oldDtSchool.getCheckStatus())) {
            return RestResult.fail(ResponseCode.SCHOO_NOT_CHECKED_STATUS);
        }
        if (!SyncStatus.COMPLETE.getCode().equals(oldDtSchool.getSyncStatus())) {
            return RestResult.fail(ResponseCode.SCHOO_NOT_COMPLETE_STATUS);
        }
        DtSchoolFeerules oldFeerules = schoolFeerulesService.queryBySeq(charStandardRequest.getInscode(), charStandardRequest.getSeq().toString());
        if (Objects.isNull(oldFeerules)) {
            DtSchoolFeerules insertFeerules = this.initFeerules(oldDtSchool, charStandardRequest);
            int i = schoolFeerulesService.insertDtSchoolFeerules(insertFeerules);
            if (i > 0) {
                return RestResult.success();
            }
            return RestResult.fail(ResponseCode.FAILED);
        } else {
            Set<ChgData> origin = new HashSet<>();
            Set<ChgData> updata = new HashSet<>();
            this.initUpdateFeerules(origin, updata, oldFeerules, charStandardRequest);
            int i = schoolFeerulesService.updateDtSchoolFeerules(oldFeerules);
            DtSchoolChgbasedata data = CommonUtils.initChgData(charStandardRequest.getInscode(),
                    charStandardRequest.getSeq().toString(),
                    Chgtypes.FEERULES, origin, updata);
            chgService.insertDtSchoolChgbasedata(data);
            if (i > 0) {
                return RestResult.success();
            } else {
                return RestResult.fail(ResponseCode.FAILED);
            }
        }
    }

    private DtSchoolFeerules initFeerules(DtSchool oldDtSchool, CharStandardRequest charStandardRequest) {
        DtSchoolFeerules feerules = new DtSchoolFeerules();
        feerules.setInscode(charStandardRequest.getInscode());
        feerules.setSchoolName(oldDtSchool.getSchoolname());
        feerules.setSeq(Integer.toString(charStandardRequest.getSeq()));
        feerules.setVehicletype(charStandardRequest.getVehicletype());
        feerules.setTrainningmode(charStandardRequest.getTrainningmode());
        feerules.setSubject(charStandardRequest.getSubject());
        feerules.setTrainningtime(charStandardRequest.getTrainningtime());
        feerules.setChargemode(charStandardRequest.getChargemode());
        feerules.setPaymode(charStandardRequest.getPaymode());
        feerules.setService(charStandardRequest.getService());
        feerules.setPrice(charStandardRequest.getPrice().toString());
        feerules.setClasscurr(charStandardRequest.getClasscurr());
        feerules.setSyncStatus(SyncStatus.SUMIT.getCode());
        feerules.setCreateTime(LocalDateTime.now());
        feerules.setCreateBy("sys");
        feerules.setUpdateTime(LocalDateTime.now());
        feerules.setUpdateBy("sys");
        return feerules;

    }

    private void initUpdateFeerules(Set<ChgData> origin, Set<ChgData> updata, DtSchoolFeerules feerules, CharStandardRequest update) {
        if (!StringUtils.equals(feerules.getVehicletype(), update.getVehicletype())) {
            CommonUtils.collectChgData(origin, updata, "vehicletype", feerules.getVehicletype(), update.getVehicletype(), Datatypes.DATA.getCode());
            feerules.setVehicletype(update.getVehicletype());
        }
        if (!StringUtils.equals(Integer.toString(feerules.getTrainningmode()), Integer.toString(update.getTrainningmode()))) {
            CommonUtils.collectChgData(origin, updata, "trainningmode", Integer.toString(feerules.getTrainningmode()), Integer.toString(update.getTrainningmode()), Datatypes.DATA.getCode());
            feerules.setTrainningmode(update.getTrainningmode());
        }
        if (!StringUtils.equals(Integer.toString(feerules.getSubject()), Integer.toString(update.getSubject()))) {
            CommonUtils.collectChgData(origin, updata, "subject", Integer.toString(feerules.getSubject()), Integer.toString(update.getSubject()), Datatypes.DATA.getCode());
            feerules.setSubject(update.getSubject());
        }
        if (!StringUtils.equals(Integer.toString(feerules.getTrainningtime()), Integer.toString(update.getTrainningtime()))) {
            CommonUtils.collectChgData(origin, updata, "trainningtime", Integer.toString(feerules.getTrainningtime()), Integer.toString(update.getTrainningtime()), Datatypes.DATA.getCode());
            feerules.setTrainningtime(update.getTrainningtime());
        }
        if (!StringUtils.equals(Integer.toString(feerules.getChargemode()), Integer.toString(update.getChargemode()))) {
            CommonUtils.collectChgData(origin, updata, "chargemode", Integer.toString(feerules.getChargemode()), Integer.toString(update.getChargemode()), Datatypes.DATA.getCode());
            feerules.setChargemode(update.getChargemode());
        }
        if (!StringUtils.equals(Integer.toString(feerules.getPaymode()), Integer.toString(update.getPaymode()))) {
            CommonUtils.collectChgData(origin, updata, "paymode", Integer.toString(feerules.getPaymode()), Integer.toString(update.getPaymode()), Datatypes.DATA.getCode());
            feerules.setPaymode(update.getPaymode());
        }
        if (!StringUtils.equals(feerules.getService(), update.getService())) {
            CommonUtils.collectChgData(origin, updata, "service", feerules.getService(), update.getService(), Datatypes.DATA.getCode());
            feerules.setService(update.getService());
        }
        if (Objects.nonNull(update.getPrice())) {
            if (!StringUtils.equals(feerules.getPrice(), update.getPrice().toString())) {
                CommonUtils.collectChgData(origin, updata, "price", feerules.getPrice(), update.getPrice().toString(), Datatypes.DATA.getCode());
                feerules.setPrice(update.getPrice().toString());
            }
        }
        if (!StringUtils.equals(feerules.getClasscurr(), update.getClasscurr())) {
            CommonUtils.collectChgData(origin, updata, "classcurr", feerules.getClasscurr(), update.getClasscurr(), Datatypes.DATA.getCode());
            feerules.setClasscurr(update.getClasscurr());
        }
        feerules.setUpdateTime(LocalDateTime.now());
        feerules.setUpdateBy("sys");
    }

    @Override
    public RestResult delete(String inscode, String seq) {
        logger.info("删除收费标准：inscode={},seq={}", inscode, seq);
        DtSchoolFeerules oldFeerules = schoolFeerulesService.queryBySeq(inscode, seq);
        if (Objects.isNull(oldFeerules)) {
            return RestResult.fail(ResponseCode.FEERULES_NOT_EXIST);
        }
        oldFeerules.setDelstatus(Delstatus.DELETE.getCode());
        int result = schoolFeerulesService.updateDtSchoolFeerules(oldFeerules);
        if (result > 0) {
            return RestResult.success();
        } else {
            return RestResult.fail(ResponseCode.FAILED);
        }
    }
}
