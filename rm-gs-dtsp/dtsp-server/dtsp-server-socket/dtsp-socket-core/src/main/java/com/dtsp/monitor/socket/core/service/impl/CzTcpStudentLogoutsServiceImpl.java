package com.dtsp.monitor.socket.core.service.impl;

import com.dtsp.monitor.socket.common.protocol.t808.T8900_0900_student_logout;
import com.dtsp.monitor.socket.core.service.CzTcpStudentLogoutsService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/30 上午8:51
 * @Version 1.0
 */

@Service
public class CzTcpStudentLogoutsServiceImpl implements CzTcpStudentLogoutsService {
    private static final Logger log = LoggerFactory.getLogger(CzTcpStudentLogoutsServiceImpl.class.getSimpleName());
    /*@Autowired
    private CzTcpStudentLogoutsMapper czTcpStudentLogoutsMapper;
    @Autowired
    private CzTcpStudentUseRecordsMapper czTcpStudentUseRecordsMapper;*/

    public CzTcpStudentLogoutsServiceImpl() {
    }

    public void insert(T8900_0900_student_logout request) {
       /* CzTcpStudentLogouts czTcpStudentLogouts = new CzTcpStudentLogouts();
        czTcpStudentLogouts.setMobileNo(((Header)request.getHeader()).getMobileNo());
        czTcpStudentLogouts.setTerminalNo(request.getTerminalNo());
        czTcpStudentLogouts.setTotalKm(String.valueOf(request.getTotalKm()));
        czTcpStudentLogouts.setTotalTime(String.valueOf(request.getTotalTime()));
        czTcpStudentLogouts.setStudentNo(request.getStudentNo());
        czTcpStudentLogouts.setClassId(String.valueOf(Long.parseLong(Integer.toBinaryString(request.getClassId()), 2)));
        czTcpStudentLogouts.setCreatedAt(new Date());
        Integer id = this.czTcpStudentLogoutsMapper.insertSelective(czTcpStudentLogouts);
        this.studentUseRecordByLogout(request);
        CzJsTeachLocationsService czJsTeachLocationsService = (CzJsTeachLocationsService)BeanHelper.getBean(CzJsTeachLocationsService.class);
        czJsTeachLocationsService.insert(request.getT0200(), ((Header)request.getHeader()).getMobileNo(), 3, czTcpStudentLogouts.getId());
    */
    }

   /* private void studentUseRecordByLogout(T8900_0900_student_logout request) {
        CzTcpStudentUseRecords records = (CzTcpStudentUseRecords)this.czTcpStudentUseRecordsMapper.find("terminal_no = '" + request.getTerminalNo() + "' and student_no = '" + request.getStudentNo() + "' and class_id = '" + request.getClassId() + "'", "login_time desc");
        if (records != null) {
            CzTcpStudentUseRecords model = new CzTcpStudentUseRecords();
            Date logoutTime = Date.from(request.getDateTime().atZone(ZoneId.systemDefault()).toInstant());
            model.setLogoutTime(logoutTime);
            model.setTotalTime(String.valueOf(request.getTotalTime()));
            model.setTotalKm(String.valueOf(request.getTotalKm()));
            model.setUpdatedAt(new Date());
            this.czTcpStudentUseRecordsMapper.updateByPrimaryKeySelective(model);
        }
    }*/
}