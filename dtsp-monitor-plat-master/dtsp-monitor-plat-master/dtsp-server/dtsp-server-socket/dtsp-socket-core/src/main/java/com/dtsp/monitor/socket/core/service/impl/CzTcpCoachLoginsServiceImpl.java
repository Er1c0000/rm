package com.dtsp.monitor.socket.core.service.impl;

import com.dtsp.monitor.socket.common.protocol.t808.T8900_0900_coach_login;
import com.dtsp.monitor.socket.core.service.CzTcpCoachLoginsService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/30 上午8:49
 * @Version 1.0
 */

@Service
public class CzTcpCoachLoginsServiceImpl implements CzTcpCoachLoginsService {
    private static final Logger log = LoggerFactory.getLogger(CzTcpCoachLoginsServiceImpl.class);
    /*@Autowired
    private CzTcpCoachLoginsMapper czTcpCoachLoginsMapper;
    @Autowired
    private CzJsSchoolsMapper czJsSchoolsMapper;
    @Autowired
    private CzJsCarsMapper czJsCarsMapper;
    @Autowired
    private CzJsDevicesMapper czJsDevicesMapper;
    @Autowired
    private CzJsCoachesMapper czJsCoachesMapper;
    @Autowired
    private CzTcpCoachUseRecordsMapper czTcpCoachUseRecordsMapper;*/


    public void insert(T8900_0900_coach_login request) {
        /*CzTcpCoachLogins czTcpCoachLogins = new CzTcpCoachLogins();
        czTcpCoachLogins.setMobileNo(((Header)request.getHeader()).getMobileNo());
        czTcpCoachLogins.setTerminalNo(request.getTerminalNo());
        czTcpCoachLogins.setCoachNo(request.getCoachNo());
        czTcpCoachLogins.setCoachIdentity(request.getCoachIdentity());
        czTcpCoachLogins.setCarType(request.getCoachType());
        czTcpCoachLogins.setCreatedAt(new Date());
        Integer id = this.czTcpCoachLoginsMapper.insertSelective(czTcpCoachLogins);
        this.insertCoachUseRecord(request);
        CzJsTeachLocationsService czJsTeachLocationsService = (CzJsTeachLocationsService)BeanHelper.getBean(CzJsTeachLocationsService.class);
        czJsTeachLocationsService.insert(request.getT0200(), ((Header)request.getHeader()).getMobileNo(), 4, czTcpCoachLogins.getId());
        CzJsDevicesService czJsDevicesService = (CzJsDevicesService)BeanHelper.getBean(CzJsDevicesService.class);
        czJsDevicesService.updateCarStatus(request.getTerminalNo(), 0, request.getT0200().getLongitude() + "," + request.getT0200().getLatitude());
    */
    }
    /*
    private void insertCoachUseRecord(T8900_0900_coach_login request) {
        CzTcpCoachUseRecords useRecordsModel = new CzTcpCoachUseRecords();
        useRecordsModel.setMobileNo(((Header)request.getHeader()).getMobileNo());
        useRecordsModel.setTerminalNo(request.getTerminalNo());
        useRecordsModel.setCoachNo(request.getCoachNo());
        useRecordsModel.setCoachIdentity(request.getCoachIdentity());
        useRecordsModel.setCarType(request.getCoachType());
        Date loginTime = Date.from(request.getT0200().getDateTime().atZone(ZoneId.systemDefault()).toInstant());
        useRecordsModel.setLoginTime(loginTime);
        useRecordsModel.setCreatedAt(new Date());
        useRecordsModel.setUpdatedAt(new Date());
        this.insertByCoach(useRecordsModel);
        this.insertBySchool(useRecordsModel);
        this.insertByDevice(useRecordsModel);
        this.insertByCar(useRecordsModel);
        if (useRecordsModel.getRemark() != null) {
            useRecordsModel.setRemark(useRecordsModel.getRemark().substring(0, useRecordsModel.getRemark().length() - 1));
        }

        this.czTcpCoachUseRecordsMapper.insertSelective(useRecordsModel);
    }

    private void insertByCoach(CzTcpCoachUseRecords model) {
        CzJsCoaches coachInfo = (CzJsCoaches)this.czJsCoachesMapper.find("coachnum = '" + model.getCoachNo() + "'");
        if (coachInfo == null) {
            model.setRemark(model.getRemark() + "教练不存在，");
        } else {
            model.setCoachName(coachInfo.getName());
            model.setCoachSyncStatus(coachInfo.getSyncStatus());
            model.setInscode(coachInfo.getInscode());
            if (!coachInfo.getTeachpermitted().contains(model.getCarType())) {
                model.setRemark(model.getRemark() + "教练准教车型不匹配，");
            }

        }
    }

    private void insertBySchool(CzTcpCoachUseRecords model) {
        CzJsSchools schoolInfo = (CzJsSchools)this.czJsSchoolsMapper.find("inscode = '" + model.getInscode() + "'");
        if (schoolInfo == null) {
            model.setRemark(model.getRemark() + "驾校不存在，");
        } else {
            model.setShortname(schoolInfo.getName());
            model.setSchoolSyncStatus(schoolInfo.getSyncStatus());
            if (!schoolInfo.getBusiscope().contains(model.getCarType())) {
                model.setRemark(model.getRemark() + "驾校经营范围不匹配，");
            }

        }
    }

    private void insertByDevice(CzTcpCoachUseRecords model) {
        CzJsDevices deviceInfo = (CzJsDevices)this.czJsDevicesMapper.find("inscode = '" + model.getInscode() + "'");
        if (deviceInfo == null) {
            model.setRemark(model.getRemark() + "设备不存在，");
        } else {
            model.setTerminalSyncStatus(deviceInfo.getSyncStatus());
            if (deviceInfo.getBindStatus() != 1) {
                model.setRemark(model.getRemark() + "设备未绑定车辆，");
            }

            model.setLicnum(deviceInfo.getBindCarnum());
        }
    }

    private void insertByCar(CzTcpCoachUseRecords model) {
        CzJsCars carInfo = (CzJsCars)this.czJsCarsMapper.find("licnum = '" + model.getLicnum() + "'");
        if (carInfo == null) {
            model.setRemark(model.getRemark() + "车辆不存在，");
        } else {
            model.setCarSyncStatus(carInfo.getSyncStatus());
            if (!carInfo.getPerdritype().contains(model.getCarType())) {
                model.setRemark(model.getRemark() + "车辆培训车型不匹配，");
            }

        }
    }*/
}
