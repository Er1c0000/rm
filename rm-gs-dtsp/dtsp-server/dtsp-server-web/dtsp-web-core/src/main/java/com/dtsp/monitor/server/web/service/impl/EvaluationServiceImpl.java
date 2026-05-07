package com.dtsp.monitor.server.web.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.dtsp.monitor.data.system.pub.domain.DtEvaluation;
import com.dtsp.monitor.data.system.pub.domain.DtStudent;
import com.dtsp.monitor.data.system.pub.service.IDtEvaluationService;
import com.dtsp.monitor.data.system.pub.service.IDtStudentService;
import com.dtsp.monitor.server.web.common.enums.ResponseCode;
import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.request.EvaluationRequest;
import com.dtsp.monitor.server.web.response.EvaluationResponse;
import com.dtsp.monitor.server.web.service.EvaluationService;
import org.apache.commons.collections.CollectionUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

/**
 * @Author tangziya
 * @Date: 2024-07-09
 * @Description:
 */
@Service
public class EvaluationServiceImpl implements EvaluationService {
    private static final Logger logger = LoggerFactory.getLogger(EvaluationServiceImpl.class);
    @Autowired
    private IDtEvaluationService evaluationService;
    @Autowired
    private IDtStudentService studentService;

    @Override
    public RestResult evaluation(EvaluationRequest evaluationRequest) {
        logger.info("评价信息交换接口：{}", JSONObject.toJSONString(evaluationRequest));
        DtStudent oldStudent = studentService.queryByStunum(evaluationRequest.getStunum());
        if (Objects.isNull(oldStudent)) {
            return RestResult.fail(ResponseCode.STUDENT_NOT_EXIST);
        }
        DtEvaluation evaluation = new DtEvaluation();
        evaluation.setInscode(oldStudent.getInscode());
        evaluation.setSchoolName(oldStudent.getSchoolName());
        evaluation.setStunum(evaluationRequest.getStunum());
        evaluation.setEvalobject(evaluationRequest.getEvalobject());
        evaluation.setType(evaluationRequest.getType());
        evaluation.setOverall(evaluationRequest.getOverall());
        evaluation.setPart(evaluationRequest.getPart());
        evaluation.setEvaluatetime(evaluationRequest.getEvaluatetime());
        evaluation.setSrvmanner(evaluationRequest.getSrvmanner());
        evaluation.setTeachlevel(evaluationRequest.getTeachlevel());
        evaluation.setCreateTime(LocalDateTime.now());
        evaluation.setCreateBy("sys");
        evaluation.setUpdateTime(LocalDateTime.now());
        evaluation.setUpdateBy("sys");
        int i = evaluationService.insertDtEvaluation(evaluation);
        if (i > 0) {
            return RestResult.success();
        }
        return RestResult.fail(ResponseCode.FAILED);
    }

    @Override
    public RestResult<List<EvaluationResponse>> evaluationquery(String inscode, String querydate) {
        logger.info("评价信息查询接口：inscode={},querydate={}", inscode, querydate);
        List<EvaluationResponse> responseList = new LinkedList<>();
        List<DtEvaluation> list = evaluationService.evaluationquery(inscode, querydate, querydate);
        if (CollectionUtils.isNotEmpty(list)) {
            list.forEach(eva -> {
                EvaluationResponse evaluationResponse = new EvaluationResponse();
                BeanUtils.copyProperties(eva, evaluationResponse);
                evaluationResponse.setPersonaleval(eva.getTeachlevel());
                responseList.add(evaluationResponse);
            });
        }
        return RestResult.success(responseList);
    }
}
