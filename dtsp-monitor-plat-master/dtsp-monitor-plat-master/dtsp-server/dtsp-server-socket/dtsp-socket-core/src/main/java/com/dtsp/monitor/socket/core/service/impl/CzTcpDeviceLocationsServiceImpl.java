package com.dtsp.monitor.socket.core.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.dtsp.monitor.data.system.pub.domain.DtCar;
import com.dtsp.monitor.data.system.pub.domain.DtDevice;
import com.dtsp.monitor.data.system.pub.domain.DtTcpDeviceLocations;
import com.dtsp.monitor.data.system.pub.domain.DtTcpStudentLogins;
import com.dtsp.monitor.data.system.pub.service.IDtCarService;
import com.dtsp.monitor.data.system.pub.service.IDtDeviceService;
import com.dtsp.monitor.data.system.pub.service.IDtTcpDeviceLocationsService;
import com.dtsp.monitor.data.system.pub.service.IDtTcpStudentLoginsService;
import com.dtsp.monitor.socket.common.framework.commons.TcpClientUtils;
import com.dtsp.monitor.socket.common.framework.commons.transform.Bytes;
import com.dtsp.monitor.socket.common.model.DeviceInfo;
import com.dtsp.monitor.socket.common.protocol.commons.transform.attribute.TirePressure;
import com.dtsp.monitor.socket.common.protocol.t808.T0200;
import com.dtsp.monitor.socket.core.service.CzTcpDeviceLocationsService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/30 上午8:50
 * @Version 1.0
 */
@Slf4j
@Service
public class CzTcpDeviceLocationsServiceImpl implements CzTcpDeviceLocationsService {
    @Autowired
    private IDtTcpDeviceLocationsService dtTcpDeviceLocationsService;
    @Autowired
    private IDtTcpStudentLoginsService studentLoginsService;
    @Autowired
    private IDtDeviceService deviceService;
    @Autowired
    private IDtCarService carService;



    public void batchInsert(List<T0200> list) {
        //this.mybatisBatchInsert(list);
        log.info("位置信息上报......");
        this.mybatisBatchInsert(list);
    }

    private void mybatisBatchInsert(List<T0200> list) {
        LocalDateTime now = LocalDateTime.now();
        List<DtTcpDeviceLocations> locations = new ArrayList<>();
        list.stream().forEach(request->{
            String mobileNo = request.getHeader().getMobileNo();
            String deviceId = mobileNo;
            String plateNo = "";
            DeviceInfo device = TcpClientUtils.getClientDevice(mobileNo);
            if (ObjectUtil.isNotEmpty(device)) {
                deviceId = device.getDeviceId();
                plateNo = device.getPlateNo();
            }else{
                List<DtTcpStudentLogins> studentLoginsList = this.studentLoginsService.list(new LambdaQueryWrapper<DtTcpStudentLogins>()
                        .eq(DtTcpStudentLogins::getMobileNo, mobileNo)
                        .last(" order by create_time limit 1"));
                if(ObjectUtil.isNotEmpty(studentLoginsList)){
                    DtTcpStudentLogins studentLogins = studentLoginsList.get(0);
                    deviceId = studentLogins.getTerminalNo();
                    List<DtDevice> deviceList = this.deviceService.list(new LambdaQueryWrapper<DtDevice>()
                            .eq(DtDevice::getDevnum, deviceId));
                    if(ObjectUtil.isNotEmpty(deviceList)){
                        String bindCarnum = deviceList.get(0).getBindCarnum();
                        List<DtCar> dtCarList = this.carService.list(new LambdaQueryWrapper<DtCar>()
                                .eq(DtCar::getCarnum, bindCarnum));
                        if (ObjectUtil.isNotEmpty(dtCarList)){
                            plateNo = dtCarList.get(0).getLicnum();
                        }
                    }
                }
            }
            if(ObjectUtil.isNotEmpty(deviceId) && ObjectUtil.isNotEmpty(plateNo)){
                DtTcpDeviceLocations location = new DtTcpDeviceLocations();
                location.setDeviceTime(request.getDateTime());
                location.setDevnum(deviceId);
                location.setMobileNo(mobileNo);
                location.setPlateNo(plateNo);
                location.setWarningMark(Long.valueOf(request.getWarningMark()));
                location.setStatus(Long.valueOf(request.getStatus()));
                location.setLatitude(Long.valueOf(request.getLatitude()));
                location.setLongitude(Long.valueOf(request.getLongitude()));
                location.setDriveSpeed(Long.valueOf(request.getDriveSpeed()));
                location.setStarSpeed(Long.valueOf(request.getStarSpeed()));
                location.setDirection(Long.valueOf(request.getDirection()));
                location.setMapFenceId(0L);
                location.setCreateTime(now);
                TirePressure tirePressure = (TirePressure)request.getAttributes().get(5);
                location.setEngineSpeed(Long.valueOf(Bytes.byteArrayToInt(tirePressure.getValue())));
                this.deviceService.updateCarStatus(plateNo, request.getLongitude() + "," + request.getLatitude(), false);
                locations.add(location);
            }

        });
        if(!locations.isEmpty()) {
            boolean row = this.dtTcpDeviceLocationsService.saveBatch(locations);
            if (!row) {
                log.warn("主键重复,写入数据库失败{}", locations);
            }
        }

    }
}