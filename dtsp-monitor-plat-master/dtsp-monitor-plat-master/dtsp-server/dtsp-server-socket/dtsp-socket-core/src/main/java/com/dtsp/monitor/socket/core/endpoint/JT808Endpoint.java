package com.dtsp.monitor.socket.core.endpoint;

import com.dtsp.monitor.base.common.utils.spring.SpringUtils;
import com.dtsp.monitor.socket.common.framework.mvc.annotation.AsyncBatch;
import com.dtsp.monitor.socket.common.framework.mvc.annotation.Endpoint;
import com.dtsp.monitor.socket.common.framework.mvc.annotation.Mapping;
import com.dtsp.monitor.socket.common.framework.session.Session;
import com.dtsp.monitor.socket.common.protocol.basics.Header;
import com.dtsp.monitor.socket.common.protocol.t808.*;
import com.dtsp.monitor.socket.core.service.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/29 上午10:11
 * @Version 1.0
 */

@Endpoint
@Component
public class JT808Endpoint {
    private static final Logger log = LoggerFactory.getLogger(JT808Endpoint.class.getSimpleName());
    private AtomicInteger serialNo = new AtomicInteger();

    public JT808Endpoint() {
    }

    @Mapping(
            types = {"0x0002"},
            desc = "终端心跳"
    )
    public void heartBeat(Header header, Session session) {
        log.info("心跳{}", header);
    }

    @Mapping(
            types = {"0x01f0"},
            desc = "平台登录请求"
    )
    public T81F0 平台登录请求(T01F0 request, Session session) {
        T81F0 t81F0 = new T81F0(((Header)request.getHeader()).getMobileNo(), this.serialNo.addAndGet(1));
        CzTcpPlatsService service = (CzTcpPlatsService) SpringUtils.getBean(CzTcpPlatsService.class);
        int errorCode = service.handleLogin(request, session);
        t81F0.setResult(errorCode);
        return t81F0;
    }

    @Mapping(
            types = {"0x01f1"},
            desc = "平台登出请求"
    )
    public void 平台登出请求(T01F1 request, Session session) {
        CzTcpPlatsService service = (CzTcpPlatsService)SpringUtils.getBean(CzTcpPlatsService.class);
        service.handleLogout(request, session);
    }

    @Mapping(
            types = {"0x0900_0x0101"},
            desc = "上报教练员登录"
    )
    public void 上报教练员登录(T8900_0900_coach_login request, Session session) {
        CzTcpCoachLoginsService service = (CzTcpCoachLoginsService)SpringUtils.getBean(CzTcpCoachLoginsService.class);
        service.insert(request);
    }

    @Mapping(
            types = {"0x0900_0x0102"},
            desc = "上报教练员登出"
    )
    public void 上报教练员登出(T8900_0900_coach_logout request, Session session) {
        CzTcpCoachLogoutsService service = (CzTcpCoachLogoutsService)SpringUtils.getBean(CzTcpCoachLogoutsService.class);
        service.insert(request);
    }

    @Mapping(
            types = {"0x0900_0x0201"},
            desc = "上报学员登录"
    )
    public void 上报学员登录(T8900_0900_student_login request, Session session) {
        CzTcpStudentLoginsService service = (CzTcpStudentLoginsService)SpringUtils.getBean(CzTcpStudentLoginsService.class);
        service.insert(request);
    }

    @Mapping(
            types = {"0x0900_0x0202"},
            desc = "上报学员登出"
    )
    public void 上报学员登出(T8900_0900_student_logout request, Session session) {
        CzTcpStudentLogoutsService service = (CzTcpStudentLogoutsService)SpringUtils.getBean(CzTcpStudentLogoutsService.class);
        service.insert(request);
    }

    @Mapping(
            types = {"0x0900_0x0203"},
            desc = "上报学时记录"
    )
    public void 上报学时记录(T8900_0900_time_up request, Session session) {
        CzJsTeachTimesService service = (CzJsTeachTimesService)SpringUtils.getBean(CzJsTeachTimesService.class);
        service.insert(request);
    }

    @Mapping(
            types = {"0x0100"},
            desc = "终端注册"
    )
    public void 终端注册(T0100 request, Session session) {
        CzTcpTerminalRegistersService service = (CzTcpTerminalRegistersService)SpringUtils.getBean(CzTcpTerminalRegistersService.class);
        service.insert(request);
    }

    @Mapping(
            types = {"0x0003"},
            desc = "终端注销"
    )
    public void 终端注销(Header header, Session session) {
        CzTcpTerminalLogoutsService service = (CzTcpTerminalLogoutsService)SpringUtils.getBean(CzTcpTerminalLogoutsService.class);
        service.insert(header);
    }

    @Mapping(
            types = {"0x0102"},
            desc = "终端鉴权"
    )
    public void 终端鉴权(T0102 request, Session session) {
        CzTcpTerminalAuthsService service = (CzTcpTerminalAuthsService)SpringUtils.getBean(CzTcpTerminalAuthsService.class);
        service.insert(request);
    }

    @AsyncBatch
    @Mapping(
            types = {"0x0200"},
            desc = "位置信息汇报"
    )
    public void 位置信息汇报(List<T0200> list) {
        CzTcpDeviceLocationsService service = (CzTcpDeviceLocationsService)SpringUtils.getBean(CzTcpDeviceLocationsService.class);
        service.batchInsert(list);
    }

    @Mapping(
            types = {"0x0900_0x0305"},
            desc = "照片上传初始化"
    )
    public void 照片上传初始化应答(T8900_0900_photo_up_init request, Session session) {
        CzTcpPhotoUpInitsService service = (CzTcpPhotoUpInitsService)SpringUtils.getBean(CzTcpPhotoUpInitsService.class);
        service.insert(request);
    }

    @Mapping(
            types = {"0x0900_0x0306"},
            desc = "照片上传数据包"
    )
    public void 上传照片数据包(T8900_0900_photo_up_data request, Session session) {
        CzTcpPhotoUpDatasService service = (CzTcpPhotoUpDatasService)SpringUtils.getBean(CzTcpPhotoUpDatasService.class);
        service.insert(request);
    }
}
