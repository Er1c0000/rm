package com.dtsp.monitor.server.web.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.dtsp.monitor.api.file.remote.FileControllerClient;
import com.dtsp.monitor.base.common.utils.StringUtils;
import com.dtsp.monitor.base.common.vo.Result;
import com.dtsp.monitor.data.entity.response.OssFile;
import com.dtsp.monitor.data.system.pub.domain.DtSchool;
import com.dtsp.monitor.data.system.pub.domain.DtSchoolChgbasedata;
import com.dtsp.monitor.data.system.pub.domain.DtStudent;
import com.dtsp.monitor.data.system.pub.domain.DtStudentContract;
import com.dtsp.monitor.data.system.pub.enums.*;
import com.dtsp.monitor.data.system.pub.service.IDtSchoolChgbasedataService;
import com.dtsp.monitor.data.system.pub.service.IDtSchoolService;
import com.dtsp.monitor.data.system.pub.service.IDtStudentContractService;
import com.dtsp.monitor.data.system.pub.service.IDtStudentService;
import com.dtsp.monitor.data.system.pub.utils.ChgData;
import com.dtsp.monitor.data.system.pub.utils.CommonUtils;
import com.dtsp.monitor.data.system.pub.utils.GenerateNoUtil;
import com.dtsp.monitor.server.web.common.enums.ResponseCode;
import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.request.StudentDelRequest;
import com.dtsp.monitor.server.web.request.StudentRequest;
import com.dtsp.monitor.server.web.request.StudentUpdateRequest;
import com.dtsp.monitor.server.web.request.TransfertRequest;
import com.dtsp.monitor.server.web.response.StuResponse;
import com.dtsp.monitor.server.web.response.StudentResponse;
import com.dtsp.monitor.server.web.response.TraininfoResponse;
import com.dtsp.monitor.server.web.service.StudentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * @Author tangziya
 * @Date: 2024-06-21
 * @Description:
 */
@Service
public class StudentServiceImpl implements StudentService {
    private static final Logger logger = LoggerFactory.getLogger(StudentServiceImpl.class);
    @Autowired
    private IDtSchoolService schoolService;
    @Autowired
    private IDtStudentService studentService;
    @Autowired
    private IDtSchoolChgbasedataService chgService;
    @Autowired
    private GenerateNoUtil generateNoUtil;
    @Autowired
    private IDtStudentContractService studentContractService;
    @Resource
    private FileControllerClient fileControllerClient;

    @Override
    public RestResult<StuResponse> saveOrUpdateStudent(StudentRequest studentRequest) {
        logger.info("备案及修改学员接口请求参数：{}", JSONObject.toJSONString(studentRequest));
        DtSchool dtSchool = schoolService.queryByInscode(studentRequest.getInscode());
        if (Objects.isNull(dtSchool)) {
            return RestResult.fail(ResponseCode.SCHOO_NOT_EXIST);
        }
        if (!CheckStatus.CHECKED.getCode().equals(dtSchool.getCheckStatus())) {
            return RestResult.fail(ResponseCode.SCHOO_NOT_CHECKED_STATUS);
        }
        if (!SyncStatus.COMPLETE.getCode().equals(dtSchool.getSyncStatus())) {
            return RestResult.fail(ResponseCode.SCHOO_NOT_COMPLETE_STATUS);
        }
        if (!Busistatus.OPEN.getCode().equals(dtSchool.getBusistatus())) {
            return RestResult.fail(ResponseCode.SCHOO_NOT_OPEN_STATUS);
        }
        
        // 检查学员是否已存在
        DtStudent oldStudent = studentService.queryByIdcard(studentRequest.getCardtype(), studentRequest.getIdcard());
        
        if (Objects.nonNull(oldStudent)) {
            // 学员已存在，执行修改操作
            return updateExistingStudent(dtSchool, oldStudent, studentRequest);
        } else {
            // 学员不存在，执行新增操作
            return addNewStudent(dtSchool, studentRequest);
        }
    }
    
    private RestResult<StuResponse> addNewStudent(DtSchool dtSchool, StudentRequest studentRequest) {
        DtStudent student = this.initStudent(dtSchool, studentRequest);
        int i = studentService.insertDtStudent(student);
        logger.info("新增学员接口student：{}", JSONObject.toJSONString(student));
        if (i > 0) {
            StuResponse response = new StuResponse();
            response.setStunum(student.getStunum());
            return RestResult.success(response);
        } else {
            return RestResult.fail(ResponseCode.FAILED);
        }
    }
    
    private RestResult<StuResponse> updateExistingStudent(DtSchool dtSchool, DtStudent oldStudent, StudentRequest studentRequest) {
        Set<ChgData> origin = new HashSet<>();
        Set<ChgData> updata = new HashSet<>();
        this.initUpateStudent(origin, updata, dtSchool, oldStudent, studentRequest);
        int i = studentService.updateDtStudent(oldStudent);
        logger.info("修改学员接口student：{}", JSONObject.toJSONString(oldStudent));
        DtSchoolChgbasedata data = CommonUtils.initChgData(studentRequest.getInscode(), oldStudent.getStunum(),
            Chgtypes.STUDENT, origin, updata);
        chgService.insertDtSchoolChgbasedata(data);
        if (i > 0) {
            StuResponse response = new StuResponse();
            response.setStunum(oldStudent.getStunum());
            return RestResult.success(response);
        } else {
            return RestResult.fail(ResponseCode.FAILED);
        }
    }

    @Override
    public RestResult<StuResponse> delStudent(StudentDelRequest studentRequest) {
        logger.info("解除备案学员接口请求参数：{}", JSONObject.toJSONString(studentRequest));
        DtSchool dtSchool = schoolService.queryByInscode(studentRequest.getInscode());
        if (Objects.isNull(dtSchool)) {
            return RestResult.fail(ResponseCode.SCHOO_NOT_EXIST);
        }
        if (!CheckStatus.CHECKED.getCode().equals(dtSchool.getCheckStatus())) {
            return RestResult.fail(ResponseCode.SCHOO_NOT_CHECKED_STATUS);
        }
        if (!SyncStatus.COMPLETE.getCode().equals(dtSchool.getSyncStatus())) {
            return RestResult.fail(ResponseCode.SCHOO_NOT_COMPLETE_STATUS);
        }
        if (!Busistatus.OPEN.getCode().equals(dtSchool.getBusistatus())) {
            return RestResult.fail(ResponseCode.SCHOO_NOT_OPEN_STATUS);
        }
        DtStudent oldStudent = studentService.queryByIdcard(studentRequest.getCardtype(), studentRequest.getIdcard());
        if (Objects.isNull(oldStudent)) {
            return RestResult.fail(ResponseCode.STUDENT_NOT_EXIST);
        }
        boolean bo = this.studentService.removeById(oldStudent.getId());
        if (bo) {
            StuResponse response = new StuResponse();
            response.setStunum(oldStudent.getStunum());
            return RestResult.success(response);
        } else {
            return RestResult.fail(ResponseCode.FAILED);
        }
    }

    @Override
    public RestResult<StudentResponse> stuinfoquery(String stunum) {
        DtStudent oldStudent = studentService.queryByStunum(stunum);
        if (Objects.isNull(oldStudent)) {
            return RestResult.fail(ResponseCode.STUDENT_NOT_EXIST);
        }
        StudentResponse response = new StudentResponse();
        BeanUtils.copyProperties(oldStudent, response);
        return RestResult.success(response);
    }

    @Override
    public RestResult<TraininfoResponse> traininfo(String stunum) {

        return null;
    }

    @Override
    public RestResult transfert(TransfertRequest transfertRequest) {
        return null;
    }

    @Override
    public RestResult uploadContract(String inscode, String stunum, MultipartFile file) {
        logger.info("文件信息上传：inscode={}，stunum={}", inscode, stunum);
        Result<OssFile> result = fileControllerClient.uploadOSS(file);
        logger.info("文件信息上传,返回的结果：result={}", JSONObject.toJSONString(result));
        if (result.isSuccess()) {
            OssFile dssFile = result.getResult();
            DtStudentContract studentContract = this.initStudentContract(inscode, stunum, dssFile);
            int i = studentContractService.insertDtStudentContract(studentContract);
            if (i > 0) {
                return RestResult.success();
            }
        }
        return RestResult.fail(ResponseCode.FAILED);
    }

    private DtStudentContract initStudentContract(String inscode, String stunum, OssFile dssFile) {
        DtStudentContract studentContract = new DtStudentContract();
        studentContract.setInscode(inscode);
        studentContract.setStunum(stunum);
        studentContract.setFileId(System.currentTimeMillis() + "");
        studentContract.setFileUrl(dssFile.getFilePath());
        studentContract.setFileUrl(dssFile.getDomain() + dssFile.getFilePath());
        studentContract.setCreateTime(LocalDateTime.now());
        studentContract.setCreateBy("sys");
        studentContract.setUpdateTime(LocalDateTime.now());
        studentContract.setUpdateBy("sys");
        return studentContract;
    }

    private DtStudent initStudent(DtSchool dtSchool, StudentRequest studentRequest) {
        DtStudent student = new DtStudent();
        student.setStunum(generateNoUtil.generateNum(InscodeEnum.STUDENT.getCode()));
        student.setInscode(studentRequest.getInscode());
        student.setSchoolName(dtSchool.getName());
        student.setCardtype(Integer.parseInt(studentRequest.getCardtype()));
        student.setIdcard(studentRequest.getIdcard());
        student.setNationality(studentRequest.getNationality());
        student.setName(studentRequest.getName());
        student.setSex(Integer.parseInt(studentRequest.getSex()));
        student.setPhone(studentRequest.getPhone());
        student.setAddress(studentRequest.getAddress());
        if (Objects.nonNull(studentRequest.getPhoto())) {
            student.setPhoto(studentRequest.getPhoto().toString());
        }
        if (Objects.nonNull(studentRequest.getPhoto1())) {
            student.setPhoto1(studentRequest.getPhoto1().toString());
        }
        if (Objects.nonNull(studentRequest.getFingerprint())) {
            student.setFingerprint(studentRequest.getFingerprint().toString());
        }
        student.setBusitype(Integer.parseInt(studentRequest.getBusitype()));
        student.setDrilicnum(studentRequest.getDrilicnum());
        student.setFstdrilicdate(studentRequest.getFstdrilicdate());
        student.setPerdritype(studentRequest.getPerdritype());
        student.setTraintype(studentRequest.getTraintype());
        student.setApplydate(studentRequest.getApplydate());
        student.setSyncStatus(SyncStatus.COMPLETE.getCode());
        student.setSourcesType(SourcesType.JISHI_FIRST.getCode());
        student.setCreateTime(LocalDateTime.now());
        student.setCreateBy("sys");
        student.setOpeningdate(studentRequest.getOpeningdate());
        return student;
    }

    private DtStudent initUpateStudent(Set<ChgData> origin, Set<ChgData> updata, DtSchool dtSchool, DtStudent student,
        StudentRequest update) {
        student.setInscode(update.getInscode());
        student.setSchoolName(dtSchool.getName());
        if (!StringUtils.equals(student.getCardtype().toString(), update.getCardtype())) {
            CommonUtils.collectChgData(origin, updata, "cardtype", student.getCardtype().toString(),
                update.getCardtype(), Datatypes.DATA.getCode());
            student.setCardtype(Integer.parseInt(update.getCardtype()));
        }
        if (!StringUtils.equals(student.getIdcard(), update.getIdcard())) {
            CommonUtils.collectChgData(origin, updata, "idcard", student.getIdcard(), update.getIdcard(),
                Datatypes.DATA.getCode());
            student.setIdcard(update.getIdcard());
        }
        if (!StringUtils.equals(student.getNationality(), update.getNationality())) {
            CommonUtils.collectChgData(origin, updata, "nationality", student.getNationality(), update.getNationality(),
                Datatypes.DATA.getCode());
            student.setNationality(update.getNationality());
        }
        if (!StringUtils.equals(student.getName(), update.getName())) {
            CommonUtils.collectChgData(origin, updata, "name", student.getName(), update.getName(),
                Datatypes.DATA.getCode());
            student.setName(update.getName());
        }
        if (!StringUtils.equals(student.getSex().toString(), update.getSex())) {
            CommonUtils.collectChgData(origin, updata, "sex", student.getSex().toString(), update.getSex(),
                Datatypes.DATA.getCode());
            student.setSex(Integer.parseInt(update.getSex()));
        }
        if (!StringUtils.equals(student.getPhone(), update.getPhone())) {
            CommonUtils.collectChgData(origin, updata, "phone", student.getPhone(), update.getPhone(),
                Datatypes.DATA.getCode());
            student.setPhone(update.getPhone());
        }

        if (!StringUtils.equals(student.getAddress(), update.getAddress())) {
            CommonUtils.collectChgData(origin, updata, "address", student.getAddress(), update.getAddress(),
                Datatypes.DATA.getCode());
            student.setAddress(update.getAddress());
        }
        if (Objects.nonNull(update.getPhoto())) {
            if (!StringUtils.equals(student.getPhoto(), update.getPhoto().toString())) {
                CommonUtils.collectChgData(origin, updata, "photo", student.getPhoto(), update.getPhoto().toString(),
                    Datatypes.FILE.getCode());
                student.setPhoto(update.getPhoto().toString());
            }
        }
        if (Objects.nonNull(update.getPhoto1())) {
            if (!StringUtils.equals(student.getPhoto1(), update.getPhoto1().toString())) {
                CommonUtils.collectChgData(origin, updata, "photo1", student.getPhoto1(), update.getPhoto1().toString(),
                        Datatypes.FILE.getCode());
                student.setPhoto1(update.getPhoto1().toString());
            }
        }
        if (Objects.nonNull(update.getFingerprint())) {
            if (!StringUtils.equals(student.getFingerprint(), update.getFingerprint().toString())) {
                CommonUtils.collectChgData(origin, updata, "fingerprint", student.getFingerprint(),
                    update.getFingerprint().toString(), Datatypes.FILE.getCode());
                student.setFingerprint(update.getFingerprint().toString());
            }
        }

        if (StringUtils.isNotEmpty(update.getBusitype())) {
            if (!StringUtils.equals(student.getBusitype().toString(), update.getBusitype())) {
                CommonUtils.collectChgData(origin, updata, "busitype", student.getBusitype().toString(),
                    update.getBusitype(), Datatypes.DATA.getCode());
                student.setBusitype(Integer.parseInt(update.getBusitype()));
            }
        }
        if (!StringUtils.equals(student.getDrilicnum(), update.getDrilicnum())) {
            CommonUtils.collectChgData(origin, updata, "drilicnum", student.getDrilicnum(), update.getDrilicnum(),
                Datatypes.DATA.getCode());
            student.setDrilicnum(update.getDrilicnum());
        }
        if (StringUtils.isNotEmpty(update.getFstdrilicdate())) {
            if (!StringUtils.equals(student.getFstdrilicdate(), update.getFstdrilicdate())) {
                CommonUtils.collectChgData(origin, updata, "fstdrilicdate", student.getFstdrilicdate(),
                    update.getFstdrilicdate(), Datatypes.DATA.getCode());
                student.setFstdrilicdate(update.getFstdrilicdate());
            }
        }
        if (!StringUtils.equals(student.getPerdritype(), update.getPerdritype())) {
            CommonUtils.collectChgData(origin, updata, "perdritype", student.getPerdritype(), update.getPerdritype(),
                Datatypes.DATA.getCode());
            student.setPerdritype(update.getPerdritype());
        }
        if (!StringUtils.equals(student.getTraintype(), update.getTraintype())) {
            CommonUtils.collectChgData(origin, updata, "traintype", student.getTraintype(), update.getTraintype(),
                Datatypes.DATA.getCode());
            student.setTraintype(update.getTraintype());
        }
        if (!StringUtils.equals(student.getApplydate(), update.getApplydate())) {
            CommonUtils.collectChgData(origin, updata, "applydate", student.getApplydate(), update.getApplydate(),
                Datatypes.DATA.getCode());
            student.setApplydate(update.getApplydate());
        }
        student.setUpdateTime(LocalDateTime.now());
        student.setUpdateBy("sys");
        return student;
    }

    public static void main(String[] args) {
        System.out.println(LocalDateTime.parse("20240703"));
    }

}
