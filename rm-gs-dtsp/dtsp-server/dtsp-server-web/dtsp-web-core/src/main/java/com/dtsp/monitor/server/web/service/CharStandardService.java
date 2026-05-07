package com.dtsp.monitor.server.web.service;

import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.request.CharStandardRequest;
import com.dtsp.monitor.server.web.request.ClassRecordRequest;
import com.dtsp.monitor.server.web.response.StuResponse;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * @Author tangziya
 * @Date: 2024-06-21
 * @Description:
 */
public interface CharStandardService {

    RestResult charStandard(CharStandardRequest charStandardRequest);

    RestResult delete(String inscode,String seq);

}
