package com.dtsp.monitor.socket.core.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.dtsp.monitor.data.system.pub.domain.DtCar;
import com.dtsp.monitor.data.system.pub.domain.DtDevice;
import com.dtsp.monitor.data.system.pub.domain.DtTeachLocations;
import com.dtsp.monitor.data.system.pub.domain.DtTeachTime;
import com.dtsp.monitor.data.system.pub.service.IDtCarService;
import com.dtsp.monitor.data.system.pub.service.IDtDeviceService;
import com.dtsp.monitor.data.system.pub.service.IDtTeachLocationsService;
import com.dtsp.monitor.data.system.pub.service.IDtTeachTimeService;
import com.dtsp.monitor.socket.common.framework.commons.TcpClientUtils;
import com.dtsp.monitor.socket.common.framework.commons.transform.Bytes;
import com.dtsp.monitor.socket.common.model.DeviceInfo;
import com.dtsp.monitor.socket.common.protocol.commons.transform.attribute.TirePressure;
import com.dtsp.monitor.socket.common.protocol.t808.T0200;
import com.dtsp.monitor.socket.common.protocol.t808.T8900_0900_time_up;
import com.dtsp.monitor.socket.core.service.CzJsTeachTimesService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/30 上午9:02
 * @Version 1.0
 */

@Service
public class CzJsTeachTimesServiceImpl implements CzJsTeachTimesService {
    private static final Logger log = LoggerFactory.getLogger(CzJsTeachTimesServiceImpl.class.getSimpleName());
    @Autowired
    private IDtTeachTimeService teachTimeService;
    @Autowired
    private IDtTeachLocationsService teachLocationsService;
    @Autowired
    private IDtDeviceService deviceService;
    @Autowired
    private IDtCarService carService;


    public void insert(T8900_0900_time_up request) {
        DtTeachTime reachTimes = new DtTeachTime();
        reachTimes.setCoachnum(request.getCoachNo());
        reachTimes.setRecnum(request.getTimeNo());

        reachTimes.setSubjectid(request.getClassId());
        reachTimes.setStunum(request.getStudentNo());
        reachTimes.setUpType(Long.valueOf(request.getUpType()));
        reachTimes.setMaxspeed(String.valueOf(request.getSpeed()));
        reachTimes.setMileage(String.valueOf(request.getKm()));
        reachTimes.setSubjcode(request.getClassNum());
        reachTimes.setClassId(String.valueOf(Long.parseLong(Integer.toBinaryString(request.getClassId()), 2)));
        reachTimes.setCreateTime(request.getT0200().getDateTime());
        reachTimes.setUpdateTime(LocalDateTime.now());
        reachTimes.setStatus(Long.valueOf(request.getStatus()));
        reachTimes.setLatitude(Long.valueOf(request.getT0200().getLatitude()));
        reachTimes.setLongitude(Long.valueOf(request.getT0200().getLongitude()));

        if (request.getT0200().getAttributes() != null) {
            TirePressure tirePressure = (TirePressure) request.getT0200().getAttributes().get(5);
            reachTimes.setEngineSpeed(Long.valueOf(Bytes.byteArrayToInt(tirePressure.getValue())));
        } else {
            reachTimes.setEngineSpeed(0L);
        }

        this.teachTimeService.save(reachTimes);
        this.insert(request.getT0200(), request.getTimeNo(), request.getStudentNo(), request.getHeader().getMobileNo(), 0, reachTimes.getId());
    }

    public void insert(T0200 request, String timeNo, String studentNo, String mobile, int type, Long tableId) {
        String deviceId = mobile;
        String plateNo = "";
        DtTeachLocations location = new DtTeachLocations();
        DeviceInfo device = TcpClientUtils.getClientDevice(mobile);
        if (device != null) {
            deviceId = device.getDeviceId();
            plateNo = device.getPlateNo();
            location.setDevnum(deviceId);
            location.setPlateNo(plateNo);
        }else{
            String deviceNo = timeNo.substring(0, timeNo.length() - 10);

            List<DtDevice> dtDeviceList = this.deviceService.list(new LambdaQueryWrapper<DtDevice>()
                    .eq(DtDevice::getDevnum, deviceNo));
            if(ObjectUtil.isNotEmpty(dtDeviceList)){
                DtDevice dtDevice = dtDeviceList.get(0);
                deviceId = dtDeviceList.get(0).getDevnum();
                List<DtCar> dtCarList = this.carService.list(new LambdaQueryWrapper<DtCar>()
                        .eq(DtCar::getCarnum, dtDevice.getBindCarnum()));
                if(ObjectUtil.isNotEmpty(dtCarList)){
                    plateNo = dtCarList.get(0).getLicnum();
                }
            }
        }
        location.setDevnum(deviceId);
        location.setPlateNo(plateNo);
        location.setMarkId(String.valueOf(tableId));
        location.setType(Long.valueOf(type));
        location.setDeviceTime(request.getDateTime());
        location.setRecnum(timeNo);
        location.setStunum(studentNo);
        location.setMobileNo(mobile);
        location.setWarningMark(Long.valueOf(request.getWarningMark()));
        location.setStatus(Long.valueOf(request.getStatus()));
        location.setLatitude(Long.valueOf(request.getLatitude()));
        location.setLongitude(Long.valueOf(request.getLongitude()));
        location.setDriveSpeed(Long.valueOf(request.getDriveSpeed()));
        location.setStarSpeed(Long.valueOf(request.getStarSpeed()));
        location.setDirection(Long.valueOf(request.getDirection()));
        location.setMapFenceId(0L);
        location.setCreateTime(LocalDateTime.now());
        if (request.getAttributes() != null) {
            TirePressure tirePressure = (TirePressure)request.getAttributes().get(5);
            location.setEngineSpeed(Long.valueOf(Bytes.byteArrayToInt(tirePressure.getValue())));
        } else {
            location.setEngineSpeed(0L);
        }

        this.teachLocationsService.save(location);
        this.deviceService.updateCarStatus(plateNo, request.getLongitude() + "," + request.getLatitude(), true);
    }

}
