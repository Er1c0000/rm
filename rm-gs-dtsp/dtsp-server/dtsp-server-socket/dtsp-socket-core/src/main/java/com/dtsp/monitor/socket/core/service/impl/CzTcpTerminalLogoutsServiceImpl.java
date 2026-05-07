package com.dtsp.monitor.socket.core.service.impl;

import com.dtsp.monitor.data.system.pub.domain.DtTerminalLogouts;
import com.dtsp.monitor.data.system.pub.service.IDtTerminalLogoutsService;
import com.dtsp.monitor.socket.common.protocol.basics.Header;
import com.dtsp.monitor.socket.core.service.CzTcpTerminalLogoutsService;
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
public class CzTcpTerminalLogoutsServiceImpl implements CzTcpTerminalLogoutsService {
    private static final Logger log = LoggerFactory.getLogger(CzTcpTerminalLogoutsServiceImpl.class.getSimpleName());
    @Autowired
    private IDtTerminalLogoutsService terminalLogoutsService;

    public void insert(Header request) {
        DtTerminalLogouts dtTerminalLogouts = new DtTerminalLogouts();
        dtTerminalLogouts.setMobileNo(request.getMobileNo());
        dtTerminalLogouts.setCreatedAt(LocalDateTime.now());
        this.terminalLogoutsService.save(dtTerminalLogouts);
    }
}
