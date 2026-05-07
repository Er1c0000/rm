package com.dtsp.monitor.socket.core.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.dtsp.monitor.data.system.pub.domain.DtTcpStudentLogins;
import com.dtsp.monitor.data.system.pub.domain.DtTeachLocations;
import com.dtsp.monitor.data.system.pub.service.IDtDeviceService;
import com.dtsp.monitor.data.system.pub.service.IDtTcpStudentLoginsService;
import com.dtsp.monitor.data.system.pub.service.IDtTeachLocationsService;
import com.dtsp.monitor.socket.common.framework.commons.TcpClientUtils;
import com.dtsp.monitor.socket.common.framework.commons.transform.Bytes;
import com.dtsp.monitor.socket.common.model.DeviceInfo;
import com.dtsp.monitor.socket.common.protocol.commons.transform.attribute.TirePressure;
import com.dtsp.monitor.socket.common.protocol.t808.T0200;
import com.dtsp.monitor.socket.core.service.CzJsTeachLocationsService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/30 上午9:03
 * @Version 1.0
 */

@Service
public class CzJsTeachLocationsServiceImpl implements CzJsTeachLocationsService {
    private static final Logger log = LoggerFactory.getLogger(CzJsTeachLocationsServiceImpl.class.getSimpleName());
    @Autowired
    private IDtTeachLocationsService teachLocationsService;
    @Autowired
    private IDtDeviceService deviceService;
    @Autowired
    private IDtTcpStudentLoginsService czTcpStudentLoginsMapper;

    public void insert(String recNum, T0200 request, String mobile, int type, Long tableId) {
        String deviceId = mobile;
        String plateNo = "";
        DeviceInfo device = TcpClientUtils.getClientDevice(mobile);
        if (device != null) {
            deviceId = device.getDeviceId();
            plateNo = device.getPlateNo();
        }
        DtTcpStudentLogins studentLogins = new DtTcpStudentLogins();
        studentLogins.setMobileNo(mobile);
        List<DtTcpStudentLogins> loginsList = this.czTcpStudentLoginsMapper.selectDtTcpStudentLoginsList(studentLogins);
        if(ObjectUtil.isNotEmpty(loginsList)) {
            DtTcpStudentLogins dtTcpStudentLogins = loginsList.get(0);
            DtTeachLocations location = new DtTeachLocations();
            location.setMarkId(String.valueOf(tableId));
            location.setType(Long.valueOf(type));
            location.setDeviceTime(request.getDateTime());
            location.setDevnum(deviceId);
            location.setRecnum(recNum);
            location.setStunum(dtTcpStudentLogins.getStudentNo());
            location.setMobileNo(mobile);
            location.setPlateNo(plateNo);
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
                TirePressure tirePressure = (TirePressure) request.getAttributes().get(5);
                location.setEngineSpeed(Long.valueOf(Bytes.byteArrayToInt(tirePressure.getValue())));
            } else {
                location.setEngineSpeed(0L);
            }
            this.teachLocationsService.save(location);
            this.deviceService.updateCarStatus(plateNo, request.getLongitude() + "," + request.getLatitude(), true);
        }
    }
}
