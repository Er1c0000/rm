package com.dtsp.monitor.socket.core.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.dtsp.monitor.data.system.pub.domain.DtCar;
import com.dtsp.monitor.data.system.pub.domain.DtDevice;
import com.dtsp.monitor.data.system.pub.domain.DtTerminalAuths;
import com.dtsp.monitor.data.system.pub.service.IDtCarService;
import com.dtsp.monitor.data.system.pub.service.IDtDeviceService;
import com.dtsp.monitor.data.system.pub.service.IDtTerminalAuthsService;
import com.dtsp.monitor.socket.common.framework.commons.TcpClientUtils;
import com.dtsp.monitor.socket.common.model.DeviceInfo;
import com.dtsp.monitor.socket.common.protocol.t808.T0102;
import com.dtsp.monitor.socket.core.service.CzTcpTerminalAuthsService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/30 上午8:51
 * @Version 1.0
 */

@Service
public class CzTcpTerminalAuthsServiceImpl implements CzTcpTerminalAuthsService {
    private static final Logger log = LoggerFactory.getLogger(CzTcpTerminalAuthsServiceImpl.class.getSimpleName());
    @Autowired
    private IDtTerminalAuthsService terminalAuthsService;
    @Autowired
    private IDtDeviceService deviceService;
    @Autowired
    private IDtCarService carService;


    public void insert(T0102 request) {
        DtTerminalAuths terminalAuths = new DtTerminalAuths();
        terminalAuths.setMobileNo((request.getHeader()).getMobileNo());
        terminalAuths.setAuthAt(LocalDateTime.now());
        terminalAuths.setCreatedAt(LocalDateTime.now());
        DtDevice czJsDevices = new DtDevice();
        czJsDevices.setBindSim(request.getHeader().getMobileNo());
        DtDevice model = deviceService.getOne(new LambdaQueryWrapper<DtDevice>()
                .eq(DtDevice::getBindSim, request.getHeader().getMobileNo()));
        if (ObjectUtil.isNotEmpty(model)) {
            DeviceInfo deviceInfo = new DeviceInfo();
            deviceInfo.setDeviceId(model.getDevnum());
            DtCar car = this.carService.queryByCarnumm(model.getBindCarnum());
            if (ObjectUtil.isNotEmpty(car)) {
                deviceInfo.setPlateNo(car.getLicnum());
                deviceInfo.setPlateColor(String.valueOf(car.getPlatecolor()));
                TcpClientUtils.setClientDevice(request.getHeader().getMobileNo(), deviceInfo);
            }
        }
        this.terminalAuthsService.save(terminalAuths);
    }
}
