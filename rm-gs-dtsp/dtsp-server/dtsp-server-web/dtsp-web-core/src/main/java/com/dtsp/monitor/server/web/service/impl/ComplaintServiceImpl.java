package com.dtsp.monitor.server.web.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.dtsp.monitor.data.system.pub.domain.DtComplaint;
import com.dtsp.monitor.data.system.pub.domain.DtEvaluation;
import com.dtsp.monitor.data.system.pub.domain.DtStudent;
import com.dtsp.monitor.data.system.pub.service.IDtComplaintService;
import com.dtsp.monitor.data.system.pub.service.IDtStudentService;
import com.dtsp.monitor.server.web.common.enums.ResponseCode;
import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.request.ComplaintRequest;
import com.dtsp.monitor.server.web.response.ComplaintResponse;
import com.dtsp.monitor.server.web.response.EvaluationResponse;
import com.dtsp.monitor.server.web.service.ComplaintService;
import org.apache.commons.collections.CollectionUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

@Service
public class ComplaintServiceImpl implements ComplaintService {

    private static final Logger logger = LoggerFactory.getLogger(ComplaintServiceImpl.class);
    @Autowired
    private IDtComplaintService complaintService;
    @Autowired
    private IDtStudentService studentService;

    @Override
    public RestResult complaint(ComplaintRequest complaintRequest) {
        logger.info("投诉信息交换接口：{}", JSONObject.toJSONString(complaintRequest));
        DtStudent oldStudent = studentService.queryByStunum(complaintRequest.getStunum());
        if (Objects.isNull(oldStudent)) {
            return RestResult.fail(ResponseCode.STUDENT_NOT_EXIST);
        }
        DtComplaint complaint = new DtComplaint();
        complaint.setInscode(oldStudent.getInscode());
        complaint.setSchoolName(oldStudent.getSchoolName());
        complaint.setStunum(complaintRequest.getStunum());
        complaint.setObjenum(complaintRequest.getObjenum());
        complaint.setType(complaintRequest.getType());
        complaint.setCdate(complaintRequest.getCdate());
        complaint.setContent(complaintRequest.getContent());
        complaint.setDepaopinion(complaintRequest.getDepaopinion());
        complaint.setSchopinion(complaintRequest.getSchopinion());
        complaint.setCreateTime(LocalDateTime.now());
        complaint.setCreateBy("sys");
        complaint.setUpdateTime(LocalDateTime.now());
        complaint.setUpdateBy("sys");
        int i = complaintService.insertDtComplaint(complaint);
        if (i > 0) {
            return RestResult.success();
        }
        return RestResult.fail(ResponseCode.FAILED);
    }

    @Override
    public RestResult<List<ComplaintResponse>> complaintquery(String inscode, String querydate) {
        logger.info("投诉信息查询接口：inscode={},querydate={}", inscode, querydate);
        List<ComplaintResponse> responseList = new LinkedList<>();
        List<DtComplaint> list = complaintService.complaintquery(inscode, querydate, querydate);
        if (CollectionUtils.isNotEmpty(list)) {
            list.forEach(eva -> {
                ComplaintResponse complaintResponse = new ComplaintResponse();
                BeanUtils.copyProperties(eva, complaintResponse);
                responseList.add(complaintResponse);
            });
        }
        return RestResult.success(responseList);
    }
}
