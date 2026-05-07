package com.dtsp.monitor.server.web.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.dtsp.monitor.base.common.utils.StringUtils;
import com.dtsp.monitor.data.system.pub.domain.DtCar;
import com.dtsp.monitor.data.system.pub.domain.DtSchool;
import com.dtsp.monitor.data.system.pub.domain.DtSchoolChgbasedata;
import com.dtsp.monitor.data.system.pub.domain.DtTransferCar;
import com.dtsp.monitor.data.system.pub.enums.*;
import com.dtsp.monitor.data.system.pub.service.*;
import com.dtsp.monitor.data.system.pub.utils.ChgData;
import com.dtsp.monitor.data.system.pub.utils.CommonUtils;
import com.dtsp.monitor.data.system.pub.utils.GenerateNoUtil;
import com.dtsp.monitor.server.web.common.enums.ResponseCode;
import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.request.TrainingcarRequest;
import com.dtsp.monitor.server.web.request.TrainingcarSubmitRequest;
import com.dtsp.monitor.server.web.request.TrainingcarUpdateRequest;
import com.dtsp.monitor.server.web.response.TrainingcarResponse;
import com.dtsp.monitor.server.web.service.TrainingCarService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
public class TrainingCarServiceImpl implements TrainingCarService {
    private static final Logger logger = LoggerFactory.getLogger(TrainingCarServiceImpl.class);
    @Autowired
    private IDtSchoolService schoolService;
    @Autowired
    private IDtCarService carService;
    @Autowired
    private IDtSchoolChgbasedataService chgService;
    @Autowired
    private GenerateNoUtil generateNoUtil;
    @Autowired
    private IDtTransferCarService transferCarService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public RestResult<TrainingcarResponse> saveOrUpdateTrainingCar(TrainingcarRequest trainingcarRequest) {
        if (StrUtil.isEmpty(trainingcarRequest.getCarnum())) { // 备案操作
            logger.info("备案教练车接口请求参数：{}", JSONObject.toJSONString(trainingcarRequest));
            DtSchool dtSchool = schoolService.queryByInscode(trainingcarRequest.getInscode());
            if (Objects.isNull(dtSchool)) {
                return RestResult.fail(ResponseCode.SCHOO_NOT_EXIST);//报错：培训机构不存在
            }
            if (!CheckStatus.CHECKED.getCode().equals(dtSchool.getCheckStatus())) {
                return RestResult.fail(ResponseCode.SCHOO_NOT_CHECKED_STATUS);//报错：培训机构未审核通过
            }
            if (!SyncStatus.COMPLETE.getCode().equals(dtSchool.getSyncStatus())) {
                return RestResult.fail(ResponseCode.SCHOO_NOT_COMPLETE_STATUS);//报错：培训机构数据未备案
            }
            //todo 同一个车牌也不能同时备案
            DtCar dtCar = carService.selectByLicnum(trainingcarRequest.getLicnum());
            if (Objects.nonNull(dtCar) && !dtCar.getInscode().equals(trainingcarRequest.getInscode())) {
                return RestResult.fail(ResponseCode.CAR_EXIST);//报错：教练车已在其他学校备案
            }
            DtCar oldCar = carService.queryByLicnum(trainingcarRequest.getInscode(), trainingcarRequest.getLicnum());
            if (Objects.nonNull(oldCar)) {
                return RestResult.fail(ResponseCode.CAR_REPEAT);//报错：教练车重复提交
            }
            DtCar car = this.initCar(dtSchool, trainingcarRequest);
            logger.info("initcar输出结果：{}", JSONObject.toJSONString(car));

            car.setSchoolName(dtSchool.getName());
            //todo 车辆状态默认待审核,后续实现审核逻辑
            car.setCheckStatus(CheckStatus.WAIT.getCode());

            logger.info("备案教练车接口请求参数：{}", JSONObject.toJSONString(car));

            int i = carService.insertDtCar(car);
            if (i > 0) {
                TrainingcarResponse response = new TrainingcarResponse();
                response.setCarnum(car.getCarnum());
                return RestResult.success(response);
            } else {
                return RestResult.fail(ResponseCode.FAILED);//报错：操作失败
            }
        } else { // 修改操作
            logger.info("修改教练车接口请求参数：{}", JSONObject.toJSONString(trainingcarRequest));
            DtSchool dtSchool = schoolService.queryByInscode(trainingcarRequest.getInscode());
            if (Objects.isNull(dtSchool)) {
                return RestResult.fail(ResponseCode.SCHOO_NOT_EXIST);
            }
            DtCar oldCar = carService.queryByCarnumm(trainingcarRequest.getCarnum());
            if (Objects.isNull(oldCar)) {
                return RestResult.fail(ResponseCode.CAR_NOT_EXIST);
            }
            Set<ChgData> origin = new HashSet<>();
            Set<ChgData> updata = new HashSet<>();
            this.initUpdateCar(origin, updata, dtSchool, oldCar, trainingcarRequest);//更新修改信息

            DtCar car = BeanUtil.copyProperties(trainingcarRequest, DtCar.class);
            car.setId(oldCar.getId()); // 确保更新的是正确的记录
            int i = carService.updateDtCar(car);

            DtSchoolChgbasedata data = CommonUtils.initChgData(trainingcarRequest.getInscode(),
                    trainingcarRequest.getCarnum(),
                    Chgtypes.CAR, origin, updata);
            chgService.insertDtSchoolChgbasedata(data);
            if (i > 0) {
                TrainingcarResponse response = new TrainingcarResponse();
                response.setCarnum(car.getCarnum());
                return RestResult.success(response);
            } else {
                return RestResult.fail(ResponseCode.FAILED);
            }
        }
    }


    @Override
    public RestResult delete(String carnum) {
        logger.info("删除教练车接口请求参数：{}", carnum);
        DtCar dtCar = carService.queryByCarnumm(carnum);
        if (Objects.isNull(dtCar)) {
            return RestResult.fail(ResponseCode.CAR_NOT_EXIST);
        }
        dtCar.setDeleted(Delstatus.DELETE.getCode());
        int result = carService.updateDtCar(dtCar);
        if (result > 0) {
            return RestResult.success();
        } else {
            return RestResult.fail(ResponseCode.FAILED);
        }
    }

    @Override
    public RestResult transferPre(TrainingcarRequest trainingcarRequest) {

        logger.info("教练车转入备案接口请求参数：{}", JSONObject.toJSONString(trainingcarRequest));
        DtSchool dtSchool = schoolService.queryByInscode(trainingcarRequest.getInscode());
        if (Objects.isNull(dtSchool)) {
            return RestResult.fail(ResponseCode.SCHOO_NOT_EXIST);
        }
        /*if (!CheckStatus.CHECKED.getCode().equals(dtSchool.getCheckStatus())) {
            return RestResult.fail(ResponseCode.SCHOO_NOT_CHECKED_STATUS);
        }
        if (!SyncStatus.COMPLETE.getCode().equals(dtSchool.getSyncStatus())) {
            return RestResult.fail(ResponseCode.SCHOO_NOT_COMPLETE_STATUS);
        }*/
        DtTransferCar dtTransferCar = this.transferCarService.getOne(new LambdaQueryWrapper<DtTransferCar>().eq(DtTransferCar::getLicnum, trainingcarRequest.getLicnum()));
        if (Objects.nonNull(dtTransferCar)) {
            return RestResult.fail(ResponseCode.CAR_REPEAT);
        }
        DtTransferCar car = this.initDtTransferCar(dtSchool, trainingcarRequest);
        boolean bool = transferCarService.save(car);
        if (bool) {
            TrainingcarResponse response = new TrainingcarResponse();
            response.setCarnum(car.getTransfernum());
            return RestResult.success(response);
        } else {
            return RestResult.fail(ResponseCode.FAILED);
        }

    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public RestResult transferSubmit(TrainingcarSubmitRequest trainingcarRequest) {
        logger.info("教练车转入提交接口请求参数：{}", JSONObject.toJSONString(trainingcarRequest));
        DtTransferCar dtTransferCar = this.transferCarService.getOne(new LambdaQueryWrapper<DtTransferCar>().eq(DtTransferCar::getTransfernum, trainingcarRequest.getTransfernum()));
        if (ObjectUtil.isEmpty(dtTransferCar)) {
            return RestResult.fail(ResponseCode.FAILED);
        }
        if (dtTransferCar.getSyncStatus() != 2) {
            logger.info("教练车[{}]转入备案未通过", dtTransferCar.getLicnum());
            return RestResult.fail(ResponseCode.CAR_NOT_COMPLETE_STATUS);
        }
        DtCar oldCar = carService.selectByLicnum(dtTransferCar.getLicnum());
        if(ObjectUtil.isEmpty(oldCar)){
            logger.info("教练车[{}]基础信息不存在或已删除，请先备案", dtTransferCar.getLicnum());
            return RestResult.fail(ResponseCode.CAR_NOT_COMPLETE_STATUS);
        }
        DtCar update = new DtCar();
        update.setId(oldCar.getId());
        update.setDeleted(Delstatus.DELETE.getCode());
        update.setDeletedAt(LocalDateTime.now());
        this.carService.updateDtCar(update);
        DtCar dtCar = this.initDtTransferCar(oldCar,dtTransferCar);
        int i = carService.insertDtCar(dtCar);
        if (i > 0) {
            TrainingcarResponse response = new TrainingcarResponse();
            response.setCarnum(dtCar.getCarnum());
            return RestResult.success(response);
        } else {
            return RestResult.fail(ResponseCode.FAILED);
        }
    }

        private DtCar initCar(DtSchool dtSchool, TrainingcarRequest trainingcarRequest) {
        DtCar car = new DtCar();
        car.setCarnum(generateNoUtil.generateNum(InscodeEnum.CAR.getCode()));
        logger.info("生成教练车编号：{}", car.getCarnum());
        car.setInscode(trainingcarRequest.getInscode());
        car.setSchoolName(dtSchool.getName());
        car.setFranum(trainingcarRequest.getFranum());
        car.setEngnum(trainingcarRequest.getEngnum());
        car.setLicnum(trainingcarRequest.getLicnum());
        if (StringUtils.isNotEmpty(trainingcarRequest.getPlatecolor())) {
            car.setPlatecolor(Integer.parseInt(trainingcarRequest.getPlatecolor()));
        }
        if (Objects.nonNull(trainingcarRequest.getPhoto())) {
            car.setPhoto(trainingcarRequest.getPhoto().toString());
        }
        if (Objects.nonNull(trainingcarRequest.getPhoto1())) {
            car.setPhoto1(trainingcarRequest.getPhoto1().toString());
        }
        if (Objects.nonNull(trainingcarRequest.getDrilicenseprint())) {
            car.setDrilicenseprint(trainingcarRequest.getDrilicenseprint().toString());
        }
        car.setManufacture(trainingcarRequest.getManufacture());
        car.setBrand(trainingcarRequest.getBrand());
        car.setModel(trainingcarRequest.getModel());
        car.setPerdritype(trainingcarRequest.getPerdritype());
        car.setBuydate(trainingcarRequest.getBuydate());
        car.setSyncStatus(SyncStatus.SUMIT.getCode());
        car.setCheckStatus(CheckStatus.WAIT.getCode());
        return car;
    }

    private void initUpdateCar(Set<ChgData> origin, Set<ChgData> updata, DtSchool dtSchool, DtCar car, TrainingcarRequest update) {
        if (!StringUtils.equals(car.getFranum(), update.getFranum())) {
            CommonUtils.collectChgData(origin, updata, "franum", car.getFranum(), update.getFranum(), Datatypes.DATA.getCode());
            car.setFranum(update.getFranum());
        }
        if (!StringUtils.equals(car.getEngnum(), update.getEngnum())) {
            CommonUtils.collectChgData(origin, updata, "engnum", car.getEngnum(), update.getEngnum(), Datatypes.DATA.getCode());
            car.setEngnum(update.getEngnum());
        }
        if (!StringUtils.equals(car.getLicnum(), update.getLicnum())) {
            CommonUtils.collectChgData(origin, updata, "licnum", car.getLicnum(), update.getLicnum(), Datatypes.DATA.getCode());
            car.setLicnum(update.getLicnum());
        }
        if (StringUtils.isNotEmpty(update.getPlatecolor())) {
            if (!StringUtils.equals(car.getPlatecolor().toString(), update.getPlatecolor())) {
                CommonUtils.collectChgData(origin, updata, "platecolor", car.getPlatecolor().toString(), update.getPlatecolor(), Datatypes.DATA.getCode());
                car.setPlatecolor(Integer.parseInt(update.getPlatecolor()));
            }
        }
        if (Objects.nonNull(update.getPhoto())) {
            if (!StringUtils.equals(car.getPhoto(), update.getPhoto().toString())) {
                CommonUtils.collectChgData(origin, updata, "photo", car.getPhoto(), update.getPhoto().toString(), Datatypes.FILE.getCode());
                car.setPhoto(update.getPhoto().toString());
            }
        }

        if (Objects.nonNull(update.getPhoto1())) {
            if (!StringUtils.equals(car.getPhoto1(), update.getPhoto1().toString())) {
                CommonUtils.collectChgData(origin, updata, "photo1", car.getPhoto1(), update.getPhoto1().toString(), Datatypes.FILE.getCode());
                car.setPhoto1(update.getPhoto1().toString());
            }
        }
        if (Objects.nonNull(update.getDrilicenseprint())) {
            if (!StringUtils.equals(car.getDrilicenseprint(), update.getDrilicenseprint().toString())) {
                CommonUtils.collectChgData(origin, updata, "drilicenseprint", car.getDrilicenseprint(), update.getDrilicenseprint().toString(), Datatypes.FILE.getCode());
                car.setDrilicenseprint(update.getDrilicenseprint().toString());
            }
        }

        if (!StringUtils.equals(car.getManufacture(), update.getManufacture())) {
            CommonUtils.collectChgData(origin, updata, "manufacture", car.getManufacture(), update.getManufacture(), Datatypes.DATA.getCode());
            car.setManufacture(update.getManufacture());
        }
        if (!StringUtils.equals(car.getBrand(), update.getBrand())) {
            CommonUtils.collectChgData(origin, updata, "brand", car.getBrand(), update.getBrand(), Datatypes.DATA.getCode());
            car.setBrand(update.getBrand());
        }
        if (!StringUtils.equals(car.getModel(), update.getModel())) {
            CommonUtils.collectChgData(origin, updata, "model", car.getModel(), update.getModel(), Datatypes.DATA.getCode());
            car.setModel(update.getModel());
        }
        if (!StringUtils.equals(car.getPerdritype(), update.getPerdritype())) {
            CommonUtils.collectChgData(origin, updata, "perdritype", car.getPerdritype(), update.getPerdritype(), Datatypes.DATA.getCode());
            car.setPerdritype(update.getPerdritype());
        }
        if (!StringUtils.equals(car.getBuydate(), update.getBuydate())) {
            CommonUtils.collectChgData(origin, updata, "buydate", car.getBuydate(), update.getBuydate(), Datatypes.DATA.getCode());
            car.setBuydate(update.getBuydate());
        }
    }

    private DtTransferCar initDtTransferCar(DtSchool dtSchool, TrainingcarRequest trainingcarRequest) {
        DtTransferCar car = new DtTransferCar();
        car.setTransfernum(generateNoUtil.generateNum(InscodeEnum.CAR.getCode()));
        car.setInscode(trainingcarRequest.getInscode());
        car.setSchoolName(dtSchool.getName());
        car.setFranum(trainingcarRequest.getFranum());
        car.setEngnum(trainingcarRequest.getEngnum());
        car.setLicnum(trainingcarRequest.getLicnum());
        if (StringUtils.isNotEmpty(trainingcarRequest.getPlatecolor())) {
            car.setPlatecolor(Integer.parseInt(trainingcarRequest.getPlatecolor()));
        }
        if (Objects.nonNull(trainingcarRequest.getPhoto())) {
            car.setPhoto(trainingcarRequest.getPhoto().toString());
        }
        if (Objects.nonNull(trainingcarRequest.getPhoto1())) {
            car.setPhoto1(trainingcarRequest.getPhoto1().toString());
        }
        if (Objects.nonNull(trainingcarRequest.getDrilicenseprint())) {
            car.setDrilicenseprint(trainingcarRequest.getDrilicenseprint().toString());
        }
        car.setManufacture(trainingcarRequest.getManufacture());
        car.setBrand(trainingcarRequest.getBrand());
        car.setModel(trainingcarRequest.getModel());
        car.setPerdritype(trainingcarRequest.getPerdritype());
        car.setBuydate(trainingcarRequest.getBuydate());
        car.setSyncStatus(SyncStatus.SUMIT.getCode());
        car.setCheckStatus(CheckStatus.WAIT.getCode());
        return car;
    }

    private DtCar initDtTransferCar(DtCar oldCar, DtTransferCar trainingcarRequest) {
        DtCar car = new DtCar();
        car.setCarnum(generateNoUtil.generateNum(InscodeEnum.CAR.getCode()));
        car.setInscode(trainingcarRequest.getInscode());
        car.setSchoolName(trainingcarRequest.getSchoolName());
        car.setFranum(oldCar.getFranum());
        car.setEngnum(oldCar.getEngnum());
        car.setLicnum(oldCar.getLicnum());
        car.setPlatecolor(oldCar.getPlatecolor());
        if(StrUtil.isNotBlank(trainingcarRequest.getPhoto())){
            car.setPhoto(trainingcarRequest.getPhoto());
        }else{
            car.setPhoto(oldCar.getPhoto());
        }
        if(StrUtil.isNotBlank(trainingcarRequest.getPhoto1())){
            car.setPhoto1(trainingcarRequest.getPhoto1());
        }else{
            car.setPhoto1(oldCar.getPhoto1());
        }
        if(StrUtil.isNotBlank(trainingcarRequest.getPhoto2())){
            car.setPhoto2(trainingcarRequest.getPhoto2());
        }else{
            car.setPhoto2(oldCar.getPhoto2());
        }
        if(StrUtil.isNotBlank(trainingcarRequest.getPhoto3())){
            car.setPhoto3(trainingcarRequest.getPhoto3());
        }else{
            car.setPhoto3(oldCar.getPhoto3());
        }
        if(StrUtil.isNotBlank(trainingcarRequest.getDrilicenseprint())){
            car.setDrilicenseprint(trainingcarRequest.getDrilicenseprint());
        }else{
            car.setDrilicenseprint(oldCar.getDrilicenseprint());
        }
        car.setManufacture(oldCar.getManufacture());
        car.setBrand(oldCar.getBrand());
        car.setModel(oldCar.getModel());
        car.setPerdritype(oldCar.getPerdritype());
        car.setBuydate(oldCar.getBuydate());
        car.setSyncStatus(SyncStatus.SUMIT.getCode());
        car.setCheckStatus(CheckStatus.WAIT.getCode());
        return car;
    }
}
