package com.dtsp.monitor.server.web.service;

import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.request.DevassignRequest;
import com.dtsp.monitor.server.web.request.DeviceRequest;
import com.dtsp.monitor.server.web.response.DeviceResponse;

/**
 * @Author tangziya
 * @Date: 2024-06-21
 * @Description:
 */
public interface DeviceService {

    RestResult<DeviceResponse> addDevice(DeviceRequest deviceRequest);

    RestResult devassign(DevassignRequest devassignRequest);

    RestResult devRembinding(DevassignRequest devassignRequest);

    RestResult delete(String devnum);
}
