package com.dtsp.monitor.socket.core.service.impl;

import com.dtsp.monitor.data.system.pub.domain.DtPhotoUpInits;
import com.dtsp.monitor.data.system.pub.service.IDtPhotoUpInitsService;
import com.dtsp.monitor.socket.common.protocol.t808.T8900_0900_photo_up_init;
import com.dtsp.monitor.socket.core.service.CzJsTeachLocationsService;
import com.dtsp.monitor.socket.core.service.CzTcpPhotoUpInitsService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/30 上午8:50
 * @Version 1.0
 */

@Service
public class CzTcpPhotoUpInitsServiceImpl implements CzTcpPhotoUpInitsService {
    private static final Logger log = LoggerFactory.getLogger(CzTcpPhotoUpInitsServiceImpl.class.getSimpleName());

    @Autowired
    private IDtPhotoUpInitsService photoUpInitsService;
    @Autowired
    private CzJsTeachLocationsService czJsTeachLocationsService;

    public void insert(T8900_0900_photo_up_init request) {
        DtPhotoUpInits photoUpInits = new DtPhotoUpInits();
        photoUpInits.setMobileNo(request.getHeader().getMobileNo());
        photoUpInits.setTerminalNo(request.getTerminalNo());
        photoUpInits.setPhotoNum(request.getPhotoNum());
        photoUpInits.setStudentNo(request.getStudentOrCoachNum());
        photoUpInits.setUpMode(String.valueOf(request.getUpMode()));
        photoUpInits.setPhotoSize(String.valueOf(request.getPhotoSize()));
        photoUpInits.setChannelNo(String.valueOf(request.getChannelNo()));
        photoUpInits.setEventType(String.valueOf(request.getEventType()));
        photoUpInits.setFaceNum(String.valueOf(request.getFaceNum()));
        photoUpInits.setClassId(String.valueOf(request.getClassId()));
        photoUpInits.setCreatedAt(LocalDateTime.now());
        this.photoUpInitsService.save(photoUpInits);
        String recNum = request.getTerminalNo()+LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyMMddHHmm"));
        czJsTeachLocationsService.insert(recNum, request.getT0200(), request.getHeader().getMobileNo(), 1, photoUpInits.getId());
    }
}
