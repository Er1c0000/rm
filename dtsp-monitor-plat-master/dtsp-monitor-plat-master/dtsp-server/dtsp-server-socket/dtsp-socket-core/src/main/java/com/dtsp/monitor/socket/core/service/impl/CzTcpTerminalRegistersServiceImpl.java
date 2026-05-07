package com.dtsp.monitor.socket.core.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.dtsp.monitor.data.system.pub.domain.DtTerminalRegisters;
import com.dtsp.monitor.data.system.pub.service.IDtTerminalRegistersService;
import com.dtsp.monitor.socket.common.protocol.t808.T0100;
import com.dtsp.monitor.socket.core.service.CzTcpTerminalRegistersService;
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
public class CzTcpTerminalRegistersServiceImpl implements CzTcpTerminalRegistersService {
    private static final Logger log = LoggerFactory.getLogger(CzTcpTerminalRegistersServiceImpl.class.getSimpleName());
    @Autowired
    private IDtTerminalRegistersService terminalRegistersService;


    public void insert(T0100 request) {

        String sn = request.getSn();
        DtTerminalRegisters terminalRegisters = new DtTerminalRegisters();
        terminalRegisters.setMobileNo(request.getHeader().getMobileNo());
        terminalRegisters.setProvinceId(String.valueOf(request.getProvinceId()));
        terminalRegisters.setCityId(String.valueOf(request.getCityId()));
        terminalRegisters.setVenderId(request.getVenderId());
        terminalRegisters.setModelName(request.getModel());
        terminalRegisters.setSn(sn);
        terminalRegisters.setImei(request.getImei());
        terminalRegisters.setPlateColor(String.valueOf(request.getPlateColor()));
        terminalRegisters.setPlateNo(request.getPlateNo());
        terminalRegisters.setCreatedAt(LocalDateTime.now());
        DtTerminalRegisters registers = this.terminalRegistersService.getOne(new LambdaQueryWrapper<DtTerminalRegisters>()
                .eq(DtTerminalRegisters::getSn, sn));
        if(ObjectUtil.isEmpty(registers)) {
            this.terminalRegistersService.save(terminalRegisters);
        }else{
            terminalRegisters.setId(registers.getId());
            this.terminalRegistersService.updateById(terminalRegisters);
        }
    }
}
