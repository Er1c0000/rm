package com.dtsp.monitor.socket.core.service.impl;

import com.dtsp.monitor.socket.common.protocol.t808.T8900_0900_coach_logout;
import com.dtsp.monitor.socket.core.service.CzTcpCoachLogoutsService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/30 上午8:50
 * @Version 1.0
 */

@Service
public class CzTcpCoachLogoutsServiceImpl implements CzTcpCoachLogoutsService {
    private static final Logger log = LoggerFactory.getLogger(CzTcpCoachLogoutsServiceImpl.class.getSimpleName());
   /* @Autowired
    private CzTcpCoachLogoutsMapper czTcpCoachLogoutsMapper;
    @Autowired
    private CzTcpCoachUseRecordsMapper czTcpCoachUseRecordsMapper;*/

    public CzTcpCoachLogoutsServiceImpl() {
    }

    public void insert(T8900_0900_coach_logout request) {
      /*  CzTcpCoachLogouts czTcpCoachLogouts = new CzTcpCoachLogouts();
        czTcpCoachLogouts.setMobileNo(((Header)request.getHeader()).getMobileNo());
        czTcpCoachLogouts.setTerminalNo(request.getTerminalNo());
        czTcpCoachLogouts.setCreatedAt(new Date());
        Integer id = this.czTcpCoachLogoutsMapper.insertSelective(czTcpCoachLogouts);
        this.coachUseRecordByLogout(request);
        CzJsTeachLocationsService czJsTeachLocationsService = (CzJsTeachLocationsService)BeanHelper.getBean(CzJsTeachLocationsService.class);
        czJsTeachLocationsService.insert(request.getT0200(), ((Header)request.getHeader()).getMobileNo(), 5, czTcpCoachLogouts.getId());
        CzJsDevicesService czJsDevicesService = (CzJsDevicesService)BeanHelper.getBean(CzJsDevicesService.class);
        czJsDevicesService.updateCarStatus(request.getTerminalNo(), 1, request.getT0200().getLongitude() + "," + request.getT0200().getLatitude());
   */
    }

    /*private void coachUseRecordByLogout(T8900_0900_coach_logout request) {
        CzTcpCoachUseRecords records = (CzTcpCoachUseRecords)this.czTcpCoachUseRecordsMapper.find("terminal_no = '" + request.getTerminalNo() + "' and coach_no = '" + request.getCoachNo() + "'", "login_time desc");
        if (records != null) {
            CzTcpCoachUseRecords model = new CzTcpCoachUseRecords();
            Date logoutTime = Date.from(request.getT0200().getDateTime().atZone(ZoneId.systemDefault()).toInstant());
            model.setLogoutTime(logoutTime);
            model.setUpdatedAt(new Date());
            this.czTcpCoachUseRecordsMapper.updateByPrimaryKeySelective(model);
        }
    }*/
}

