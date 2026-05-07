package com.dtsp.monitor.server.web.service;

import com.dtsp.monitor.data.system.pub.domain.DtComplaint;
import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.request.ComplaintRequest;
import com.dtsp.monitor.server.web.response.ComplaintResponse;

import java.util.List;

public interface ComplaintService {
    RestResult complaint(ComplaintRequest complaintRequest);

    RestResult<List<ComplaintResponse>> complaintquery(String inscode, String querydate);
}
