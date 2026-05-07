package com.dtsp.monitor.socket.core.service.impl;


import com.dtsp.monitor.data.system.pub.domain.DtTcpStudentLogins;
import com.dtsp.monitor.data.system.pub.service.*;
import com.dtsp.monitor.socket.common.protocol.t808.T8900_0900_student_login;
import com.dtsp.monitor.socket.core.service.CzJsTeachLocationsService;
import com.dtsp.monitor.socket.core.service.CzTcpStudentLoginsService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/30 上午8:51
 * @Version 1.0
 */
@Service
public class CzTcpStudentLoginsServiceImpl implements CzTcpStudentLoginsService {
    private static final Logger log = LoggerFactory.getLogger(CzTcpStudentLoginsServiceImpl.class);
    @Autowired
    private IDtTcpStudentLoginsService czTcpStudentLoginsMapper;
    @Autowired
    private IDtStudentService czJsStudentsMapper;
    @Autowired
    private IDtSchoolService czJsSchoolsMapper;
    @Autowired
    private IDtCarService czJsCarsMapper;
    @Autowired
    private IDtDeviceService czJsDevicesMapper;
    @Autowired
    private IDtCoachService czJsCoachesMapper;
    @Autowired
    private CzJsTeachLocationsService czJsTeachLocationsService;



    public void insert(T8900_0900_student_login request) {
        DtTcpStudentLogins czTcpStudentLogins = new DtTcpStudentLogins();
        czTcpStudentLogins.setMobileNo((request.getHeader()).getMobileNo());
        czTcpStudentLogins.setTerminalNo(request.getTerminalNo());
        czTcpStudentLogins.setCoachNo(request.getCoachNo());
        czTcpStudentLogins.setStudentNo(request.getStudentNo());
        czTcpStudentLogins.setClassId(String.valueOf(Long.parseLong(Integer.toBinaryString(request.getClassId()), 2)));
        czTcpStudentLogins.setClassName(request.getClassName());
        czTcpStudentLogins.setCreateTime(LocalDateTime.now());
        this.czTcpStudentLoginsMapper.save(czTcpStudentLogins);
        //this.insertStudentUseRecord(request);
        String recNum = request.getTerminalNo()+LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyMMddHHmm"));
        czJsTeachLocationsService.insert(recNum, request.getT0200(), request.getHeader().getMobileNo(), 2, czTcpStudentLogins.getId());

    }

    /*
    private void insertStudentUseRecord(T8900_0900_student_login request) {
        CzTcpStudentUseRecords useRecordsModel = new CzTcpStudentUseRecords();
        useRecordsModel.setMobileNo(((Header)request.getHeader()).getMobileNo());
        useRecordsModel.setTerminalNo(request.getTerminalNo());
        useRecordsModel.setCoachNo(request.getCoachNo());
        useRecordsModel.setStudentNo(request.getStudentNo());
        useRecordsModel.setClassId(String.valueOf(request.getClassId()));
        useRecordsModel.setClassName(request.getClassName());
        Date loginTime = Date.from(request.getT0200().getDateTime().atZone(ZoneId.systemDefault()).toInstant());
        useRecordsModel.setLoginTime(loginTime);
        useRecordsModel.setCreatedAt(new Date());
        useRecordsModel.setUpdatedAt(new Date());
        this.insertByStudent(useRecordsModel);
        this.insertByCoach(useRecordsModel);
        this.insertBySchool(useRecordsModel);
        this.insertByDevice(useRecordsModel);
        this.insertByCar(useRecordsModel);
        if (useRecordsModel.getRemark() != null) {
            useRecordsModel.setRemark(useRecordsModel.getRemark().substring(0, useRecordsModel.getRemark().length() - 1));
        }

        this.czTcpStudentUseRecordsMapper.insertSelective(useRecordsModel);
    }

    private void insertByStudent(CzTcpStudentUseRecords model) {
        CzJsStudents studentInfo = (CzJsStudents)this.czJsStudentsMapper.find("stunum = '" + model.getStudentNo() + "'");
        if (studentInfo == null) {
            model.setRemark(model.getRemark() + "学员不存在，");
        } else {
            model.setStudentName(studentInfo.getName());
            model.setStudentSyncStatus(studentInfo.getSyncStatus());
            model.setCarType(studentInfo.getTraintype());
            model.setInscode(studentInfo.getInscode());
        }
    }

    private void insertByCoach(CzTcpStudentUseRecords model) {
        CzJsCoaches coachInfo = (CzJsCoaches)this.czJsCoachesMapper.find("coachnum = '" + model.getCoachNo() + "'");
        if (coachInfo == null) {
            model.setRemark(model.getRemark() + "教练不存在，");
        } else {
            model.setCoachName(coachInfo.getName());
            model.setCoachSyncStatus(coachInfo.getSyncStatus());
            if (!coachInfo.getTeachpermitted().contains(model.getCarType())) {
                model.setRemark(model.getRemark() + "教练准教车型不匹配，");
            }

        }
    }

    private void insertBySchool(CzTcpStudentUseRecords model) {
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

    private void insertByDevice(CzTcpStudentUseRecords model) {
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

    private void insertByCar(CzTcpStudentUseRecords model) {
        CzJsCars carInfo = (CzJsCars)this.czJsCarsMapper.find("licnum = '" + model.getLicnum() + "'");
        if (carInfo == null) {
            model.setRemark(model.getRemark() + "车辆不存在，");
        } else {
            model.setCarSyncStatus(carInfo.getSyncStatus());
            if (!carInfo.getPerdritype().contains(model.getCarType())) {
                model.setRemark(model.getRemark() + "车辆培训车型不匹配，");
            }

        }
    }
    */
}

