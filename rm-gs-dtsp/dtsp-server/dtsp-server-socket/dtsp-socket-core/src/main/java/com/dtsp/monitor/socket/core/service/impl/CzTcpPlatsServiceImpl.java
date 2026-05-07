package com.dtsp.monitor.socket.core.service.impl;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.RandomUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.dtsp.monitor.data.system.pub.domain.DtTcpPlatLogins;
import com.dtsp.monitor.data.system.pub.domain.DtTcpPlats;
import com.dtsp.monitor.data.system.pub.service.IDtTcpPlatLoginsService;
import com.dtsp.monitor.data.system.pub.service.IDtTcpPlatsService;
import com.dtsp.monitor.socket.common.framework.session.Session;
import com.dtsp.monitor.socket.common.protocol.t808.T01F0;
import com.dtsp.monitor.socket.common.protocol.t808.T01F1;
import com.dtsp.monitor.socket.core.service.CzTcpPlatsService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.net.InetSocketAddress;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/30 上午8:50
 * @Version 1.0
 */

@Service
public class CzTcpPlatsServiceImpl implements CzTcpPlatsService {
    private static final Logger log = LoggerFactory.getLogger(CzTcpPlatsServiceImpl.class.getSimpleName());
    @Autowired
    private IDtTcpPlatsService dtTcpPlatsService;
    @Autowired
    private IDtTcpPlatLoginsService loginsService;

    public static void main(String[] args) {
        System.out.println(RandomUtil.randomString(16));
    }
    public int handleLogin(T01F0 request, Session session) {
        DtTcpPlats tcpPlats = this.dtTcpPlatsService.getOne(new LambdaQueryWrapper<DtTcpPlats>()
                .eq(DtTcpPlats::getPlatNum, request.getPlatNum()));
        int errorCode = 0;
        String ip = ((InetSocketAddress)session.getChannel().remoteAddress()).getAddress().getHostAddress();
        log.info("ip:{}", ip);
        if (tcpPlats == null) {
            errorCode = 3;
        } else if (!tcpPlats.getIp().equals(ip)) {
            errorCode = 1;
        } else if (tcpPlats.getJoinCode() != request.getPlatCode()) {
            errorCode = 2;
        } else if (!tcpPlats.getPassword().equals(request.getPlatSecret())) {
            errorCode = 4;
        } else if (session.isAuth()) {
            errorCode = 5;
        }

        this.addRecord(errorCode, 1, request.getPlatNum());
        if (errorCode == 0) {
            tcpPlats.setUpdateTime(LocalDateTime.now());
            this.dtTcpPlatsService.updateById(tcpPlats);
            session.setIsAuth(true);
        }

        return errorCode;
    }

   public void handleLogout(T01F1 request, Session session) {
        DtTcpPlats record = new DtTcpPlats();
        record.setPlatNum(request.getPlatNum());
        record.setPassword(request.getPlatSecret());
        List<DtTcpPlats> tcpPlatsList = this.dtTcpPlatsService.selectDtTcpPlatsList(record);
        if (ObjectUtil.isNotEmpty(tcpPlatsList) && tcpPlatsList.size() > 0) {
            DtTcpPlats tcpPlats = tcpPlatsList.get(0);
            if(tcpPlats.getTcpStatus() == 1) {
                tcpPlats.setTcpStatus(0L);
                tcpPlats.setUpdateTime(LocalDateTime.now());
                this.dtTcpPlatsService.updateById(tcpPlats);
                session.setIsAuth(false);
            }
        }
        this.addRecord(0, 2, request.getPlatNum());
    }

    public void addRecord(int errorCode, int type, String platNum) {
        DtTcpPlatLogins record = new DtTcpPlatLogins();
        record.setCreateTime(LocalDateTime.now());
        record.setErrorCode(Long.valueOf(errorCode));
        record.setType(Long.valueOf(type));
        record.setPlatNum(platNum);
        this.loginsService.save(record);
    }
}

