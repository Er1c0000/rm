package com.dtsp.monitor.server.web.service;

import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.request.StudentDelRequest;
import com.dtsp.monitor.server.web.request.StudentRequest;
import com.dtsp.monitor.server.web.request.StudentUpdateRequest;
import com.dtsp.monitor.server.web.request.TransfertRequest;
import com.dtsp.monitor.server.web.response.StuResponse;
import com.dtsp.monitor.server.web.response.StudentResponse;
import com.dtsp.monitor.server.web.response.TraininfoResponse;
import org.springframework.web.multipart.MultipartFile;

/**
 * @Author tangziya
 * @Date: 2024-06-21
 * @Description:
 */
public interface StudentService {

    RestResult<StuResponse> addStudent(StudentRequest strudentRequest);

    RestResult<StuResponse> delStudent(StudentDelRequest strudentRequest);

    RestResult updateStudent(StudentUpdateRequest strudentRequest);

    RestResult<StudentResponse> stuinfoquery(String stunum);

    RestResult<TraininfoResponse> traininfo(String stunum);

    RestResult transfert(TransfertRequest transfertRequest);

    RestResult uploadContract(String inscode, String stunum, MultipartFile file);
}
