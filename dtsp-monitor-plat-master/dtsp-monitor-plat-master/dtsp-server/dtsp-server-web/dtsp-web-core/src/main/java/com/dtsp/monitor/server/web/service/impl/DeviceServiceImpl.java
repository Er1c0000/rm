package com.dtsp.monitor.server.web.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.dtsp.monitor.base.common.utils.StringUtils;
import com.dtsp.monitor.data.system.pub.domain.DtCar;
import com.dtsp.monitor.data.system.pub.domain.DtDevice;
import com.dtsp.monitor.data.system.pub.domain.DtSchool;
import com.dtsp.monitor.data.system.pub.enums.*;
import com.dtsp.monitor.data.system.pub.service.IDtCarService;
import com.dtsp.monitor.data.system.pub.service.IDtDeviceService;
import com.dtsp.monitor.data.system.pub.service.IDtSchoolService;
import com.dtsp.monitor.data.system.pub.utils.GenerateNoUtil;
import com.dtsp.monitor.server.web.common.enums.ResponseCode;
import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.request.DevassignRequest;
import com.dtsp.monitor.server.web.request.DeviceRequest;
import com.dtsp.monitor.server.web.response.DeviceResponse;
import com.dtsp.monitor.server.web.service.DeviceService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * @Author tangziya
 * @Date: 2024-06-21
 * @Description:
 */
@Service
public class DeviceServiceImpl implements DeviceService {

    private static final Logger logger = LoggerFactory.getLogger(CoachServiceImpl.class);
    @Autowired
    private IDtSchoolService schoolService;
    @Autowired
    private IDtDeviceService deviceService;
    @Autowired
    private IDtCarService carService;
    @Autowired
    private GenerateNoUtil generateNoUtil;
    @Override
    public RestResult<DeviceResponse> addDevice(DeviceRequest deviceRequest) {
        logger.info("备案计时终端请求参数：{}", JSONObject.toJSONString(deviceRequest));
        DtSchool dtSchool = schoolService.queryByInscode(deviceRequest.getInscode());
        if (Objects.isNull(dtSchool)) {
            return RestResult.fail(ResponseCode.SCHOO_NOT_EXIST);
        }
        if (!CheckStatus.CHECKED.getCode().equals(dtSchool.getCheckStatus())) {
            return RestResult.fail(ResponseCode.SCHOO_NOT_CHECKED_STATUS);
        }
        if (!SyncStatus.COMPLETE.getCode().equals(dtSchool.getSyncStatus())) {
            return RestResult.fail(ResponseCode.SCHOO_NOT_COMPLETE_STATUS);
        }
        DtDevice oldDevice = deviceService.queryByImei(deviceRequest.getImei());
        if (Objects.nonNull(oldDevice)) {
            return RestResult.fail(ResponseCode.DEVICE_REPEAT);
        }
        DtDevice device = this.initDevice(dtSchool, deviceRequest);
        int i = deviceService.insertDtDevice(device);
        if (i > 0) {
            DeviceResponse response = new DeviceResponse();
            response.setDevnum(device.getDevnum());
            return RestResult.success(response);
        } else {
            return RestResult.fail(ResponseCode.FAILED);
        }
    }

    @Override
    public RestResult devassign(DevassignRequest devassignRequest) {
        DtDevice oldDevice = deviceService.queryByDevnum(devassignRequest.getDevnum());
        //计时终端不存在
        if (Objects.isNull(oldDevice)) {
            return RestResult.fail(ResponseCode.DEVICE_NOT_EXIST);
        }
        //车辆不存在
        DtCar oldCar = carService.queryByCarnumm(devassignRequest.getCarnum());
        if (Objects.isNull(oldCar)) {
            return RestResult.fail(ResponseCode.CAR_NOT_EXIST);
        }
        //车载计程计时终端已经绑定
        DtDevice bindDtDevice = deviceService.queryByDevnumCarnum(devassignRequest.getDevnum(), devassignRequest.getCarnum());
        if (Objects.nonNull(bindDtDevice) && BindStatus.COMPLETE.getCode().intValue() == bindDtDevice.getBindStatus().intValue()) {
            return RestResult.fail(ResponseCode.DEVICE_CAR_EXIST);
        }
        oldDevice.setBindCarnum(devassignRequest.getCarnum());
        oldDevice.setBindSim(devassignRequest.getSim());
        oldDevice.setBindStatus(BindStatus.COMPLETE.getCode());
        int result = deviceService.updateDtDevice(oldDevice);
        if (result > 0) {
            return RestResult.success();
        } else {
            return RestResult.fail(ResponseCode.FAILED);
        }
    }

    @Override
    public RestResult devRembinding(DevassignRequest devassignRequest) {
        DtDevice oldDevice = deviceService.queryByDevnum(devassignRequest.getDevnum());
        //计时终端不存在
        if (Objects.isNull(oldDevice)) {
            return RestResult.fail(ResponseCode.DEVICE_NOT_EXIST);
        }
        DtCar oldCar = carService.queryByCarnumm(devassignRequest.getCarnum());
        //车辆不存在
        if (Objects.isNull(oldCar)) {
            return RestResult.fail(ResponseCode.CAR_NOT_EXIST);
        }
        if (!StringUtils.equals(oldDevice.getBindCarnum(), devassignRequest.getCarnum())) {
            return RestResult.fail(ResponseCode.DEVICE_CAR_NOT_EXIST);
        }
        if (BindStatus.COMPLETE.getCode().intValue() == oldDevice.getBindStatus().intValue()) {
            oldDevice.setBindStatus(BindStatus.CANCEL.getCode());
            int result = deviceService.updateDtDevice(oldDevice);
            if (result > 0) {
                return RestResult.success();
            } else {
                return RestResult.fail(ResponseCode.FAILED);
            }
        }
        return RestResult.success();
    }

    private DtDevice initDevice(DtSchool dtSchool, DeviceRequest deviceRequest) {
        DtDevice device = new DtDevice();
        device.setDevnum(generateNoUtil.generateNum(InscodeEnum.DEVICE.getCode()));
        device.setInscode(deviceRequest.getInscode());
        device.setSchoolName(dtSchool.getSchoolname());
        device.setTermtype(deviceRequest.getTermtype());
        device.setVender(deviceRequest.getVender());
        device.setModel(deviceRequest.getModel());
        device.setImei(deviceRequest.getImei());
        device.setSn(deviceRequest.getSn());
        device.setCert(deviceRequest.getCerbase64());
        device.setBindStatus(BindStatus.WAIT.getCode());
        device.setSyncStatus(SyncStatus.SUMIT.getCode());
        device.setCheckStatus(CheckStatus.WAIT.getCode());
        device.setSourceType(SourcesType.SCHOOL.getCode());
        device.setCreateTime(LocalDateTime.now());
        device.setCreateBy("sys");
        device.setUpdateTime(LocalDateTime.now());
        device.setUpdateBy("sys");
        return device;
    }

    @Override
    public RestResult delete(String devnum) {
        DtDevice tDevice = deviceService.queryByDevnum(devnum);
        if (Objects.isNull(tDevice)) {
            return RestResult.fail(ResponseCode.DEVICE_NOT_EXIST);
        }
        tDevice.setDelstatus(Delstatus.DELETE.getCode());
        int result = deviceService.updateDtDevice(tDevice);
        if (result > 0) {
            return RestResult.success();
        } else {
            return RestResult.fail(ResponseCode.FAILED);
        }
    }
}
