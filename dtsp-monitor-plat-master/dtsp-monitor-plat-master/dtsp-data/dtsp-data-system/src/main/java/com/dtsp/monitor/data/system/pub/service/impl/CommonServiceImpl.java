package com.dtsp.monitor.data.system.pub.service.impl;

import com.dtsp.monitor.api.file.remote.FileControllerClient;
import com.dtsp.monitor.base.common.core.text.Convert;
import com.dtsp.monitor.base.common.utils.ShiroUtils;
import com.dtsp.monitor.base.common.vo.Result;
import com.dtsp.monitor.data.entity.response.OssFile;
import com.dtsp.monitor.data.system.pub.Vo.ImageResponse;
import com.dtsp.monitor.data.system.pub.Vo.ResponseCode;
import com.dtsp.monitor.data.system.pub.Vo.RestResult;
import com.dtsp.monitor.data.system.pub.domain.*;
import com.dtsp.monitor.data.system.pub.enums.FileTypes;
import com.dtsp.monitor.data.system.pub.mapper.*;
import com.dtsp.monitor.data.system.pub.service.ICommonService;
import com.dtsp.monitor.data.system.pub.service.IDtFileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CommonServiceImpl implements ICommonService {

    @Autowired
    private CommonMapper commonMapper;
    @Autowired
    private DtBlacklistMapper dtBlacklistMapper;
    @Autowired
    private DtBasedataCheckMapper dtBasedataCheckMapper;
    @Autowired
    private DtCarMapper dtCarMapper;
    @Autowired
    private DtDeviceMapper dtDeviceMapper;
    @Resource
    private DtExamineMapper dtExamineMapper;
    @Autowired
    private DtRegionsMapper dtRegionsMapper;
    @Autowired
    private DtSecurityMapper dtSecurityMapper;
    @Resource
    private DtStudentMapper dtStudentMapper;
    @Autowired
    private DtCoachMapper dtCoachMapper;
    @Autowired
    private DtSchoolMapper dtSchoolMapper;
    @Resource
    private FileControllerClient fileControllerClient;
    @Resource
    private IDtFileService fileService;

    @Autowired
    private DtTransferCarMapper dtTransferCarMapper;

    @Autowired
    private DtTransferCoachMapper dtTransferCoachMapper;

    @Autowired
    private DtStatusChangeMapper dtStatusChangeMapper;

    @Override
    public RestResult<ImageResponse> uploadImage(String type, MultipartFile file) {
        //logger.info("文件信息上传：type={}，name={}", type, file.getOriginalFilename());
        Result<OssFile> result = fileControllerClient.uploadOSS(file);
        //logger.info("文件信息上传,返回的结果：result={}", JSONObject.toJSONString(result));
        if (result.isSuccess()) {
            OssFile dssFile = result.getResult();
            DtFile dtFile = this.initDtFile(type, dssFile);
            int i = fileService.insertDtFile(dtFile);
            if (i > 0) {
                ImageResponse imageResponse = new ImageResponse();
                imageResponse.setId(dtFile.getFileId());
                return RestResult.success(imageResponse);
            }
        }
        return RestResult.fail(ResponseCode.FAILED);
    }

    private DtFile initDtFile(String type, OssFile dssFile) {
        DtFile dtFile = new DtFile();
        dtFile.setFileId(Long.valueOf(FileTypes.getCode1(type) + System.currentTimeMillis()));
        dtFile.setFileName(dssFile.getName());
        dtFile.setFilePath(dssFile.getFilePath());
        //System.out.println("name:"+dssFile.getName());
        //String[] names = dssFile.getName().split("\\.");
        //System.out.println("names大小:"+names.length);
        dtFile.setFileSubject(dssFile.getName().split("\\.")[1]);
        dtFile.setFileType(type);
        dtFile.setUrl(dssFile.getDomain() + dssFile.getFilePath());
        dtFile.setCreateTime(LocalDateTime.now());
        dtFile.setCreateBy("sys");
        dtFile.setUpdateTime(LocalDateTime.now());
        dtFile.setUpdateBy("sys");
        return dtFile;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int changeSyncStatus(String changeType, String ids, Integer syncStatus,String reason) {
        if(changeType.equals("car")){
            DtCar dtCar = new DtCar();
            dtCar.setIds(Convert.toStrArray(ids));
            List<DtCar> cars = dtCarMapper.selectDtCarList(dtCar);
            for (DtCar car : cars) {
                DtBasedataCheck check = new DtBasedataCheck();
                check.setInscode(car.getInscode());
                check.setObjId(car.getId());
                check.setObjnum(car.getCarnum());
                check.setObjname(car.getLicnum());
                if(syncStatus.equals(2)){
                    check.setCheckResult(3);
                }else{
                    check.setCheckResult(4);
                }
                check.setCheckType(5L);
                check.setRemark(reason);
                check.setCreateBy(ShiroUtils.getSysUser().getUserName());
                dtBasedataCheckMapper.insertDtBasedataCheck(check);
            }
        }
        if(changeType.equals("coach")) {
            DtCoach coach = new DtCoach();
            coach.setIds(Convert.toStrArray(ids));
            List<DtCoach> coachs = dtCoachMapper.selectDtCoachList(coach);
            for (DtCoach coa : coachs) {
                DtBasedataCheck check = new DtBasedataCheck();
                check.setInscode(coa.getInscode());
                check.setObjId(coa.getId());
                check.setObjnum(coa.getCoachnum());
                check.setObjname(coa.getCoachName());
                if(syncStatus.equals(2)){
                    check.setCheckResult(3);
                }else{
                    check.setCheckResult(4);
                }
                check.setCheckType(3L);
                check.setRemark(reason);
                check.setCreateBy(ShiroUtils.getSysUser().getUserName());
                dtBasedataCheckMapper.insertDtBasedataCheck(check);
            }
        }
        if(changeType.equals("device")){
            DtDevice device = new DtDevice();
            device.setIds(Convert.toStrArray(ids));
            List<DtDevice> devices = dtDeviceMapper.selectDtDeviceList(device);
            for (DtDevice dtDevice : devices) {
                DtBasedataCheck check = new DtBasedataCheck();
                check.setInscode(dtDevice.getInscode());
                check.setObjId(dtDevice.getId());
                check.setObjnum(dtDevice.getDevnum());
                check.setObjname(dtDevice.getImei());
                if(syncStatus.equals(2)){
                    check.setCheckResult(3);
                }else{
                    check.setCheckResult(4);
                }
                check.setCheckType(4L);
                check.setRemark(reason);
                check.setCreateBy(ShiroUtils.getSysUser().getUserName());
                dtBasedataCheckMapper.insertDtBasedataCheck(check);
            }
        }
        if(changeType.equals("examine")){
            DtExamine examine = new DtExamine();
            examine.setIds(Convert.toStrArray(ids));
            List<DtExamine> examines = dtExamineMapper.selectDtExamineList(examine);
            for (DtExamine dtExamine : examines) {
                DtBasedataCheck check = new DtBasedataCheck();
                check.setInscode(dtExamine.getInscode());
                check.setObjId(dtExamine.getId());
                check.setObjnum(dtExamine.getExamnum());
                check.setObjname(dtExamine.getExamineName());
                if(syncStatus.equals(2)){
                    check.setCheckResult(3);
                }else{
                    check.setCheckResult(4);
                }
                check.setCheckType(7L);
                check.setRemark(reason);
                check.setCreateBy(ShiroUtils.getSysUser().getUserName());
                dtBasedataCheckMapper.insertDtBasedataCheck(check);
            }
        }
        if(changeType.equals("regions")){
            DtRegions regions = new DtRegions();
            regions.setIds(Convert.toStrArray(ids));
            List<DtRegions> list = dtRegionsMapper.selectDtRegionsList(regions);
            for (DtRegions dtRegions : list) {
                DtBasedataCheck check = new DtBasedataCheck();
                check.setInscode(dtRegions.getInscode());
                check.setObjId(dtRegions.getId());
                check.setObjnum(dtRegions.getSeq());
                check.setObjname(dtRegions.getRegionsName());
                if(syncStatus.equals(2)){
                    check.setCheckResult(3);
                }else{
                    check.setCheckResult(4);
                }
                check.setCheckType(9L);
                check.setRemark(reason);
                check.setCreateBy(ShiroUtils.getSysUser().getUserName());
                dtBasedataCheckMapper.insertDtBasedataCheck(check);
            }
        }
        if(changeType.equals("school")){
            DtSchool school = new DtSchool();
            school.setIds(Convert.toStrArray(ids));
            List<DtSchool> schools = dtSchoolMapper.selectDtSchoolList(school);
            for (DtSchool dtSchool : schools) {
                DtBasedataCheck check = new DtBasedataCheck();
                check.setInscode(dtSchool.getInscode());
                check.setObjId(dtSchool.getId().intValue());
                check.setObjnum(dtSchool.getInscode());
                check.setObjname(dtSchool.getShortname());
                if(syncStatus.equals(2)){
                    check.setCheckResult(3);
                }else{
                    check.setCheckResult(4);
                }
                check.setCheckType(2L);
                check.setRemark(reason);
                check.setCreateBy(ShiroUtils.getSysUser().getUserName());
                dtBasedataCheckMapper.insertDtBasedataCheck(check);
            }
        }
        if(changeType.equals("security")){
            DtSecurity security = new DtSecurity();
            security.setIds(Convert.toStrArray(ids));
            List<DtSecurity> securities = dtSecurityMapper.selectDtSecurityList(security);
            for (DtSecurity dtSecurity : securities) {
                DtBasedataCheck check = new DtBasedataCheck();
                check.setInscode(dtSecurity.getInscode());
                check.setObjId(dtSecurity.getId());
                check.setObjnum(dtSecurity.getSecunum());
                check.setObjname(dtSecurity.getSecurityName());
                if(syncStatus.equals(2)){
                    check.setCheckResult(3);
                }else{
                    check.setCheckResult(4);
                }
                check.setCheckType(6L);
                check.setRemark(reason);
                check.setCreateBy(ShiroUtils.getSysUser().getUserName());
                dtBasedataCheckMapper.insertDtBasedataCheck(check);
            }
        }
        if(changeType.equals("student")){
            DtStudent student = new DtStudent();
            student.setIds(Convert.toStrArray(ids));
            List<DtStudent> students = dtStudentMapper.selectDtStudentList(student);
            for (DtStudent dtStudent : students) {
                DtBasedataCheck check = new DtBasedataCheck();
                check.setInscode(dtStudent.getInscode());
                check.setObjId(dtStudent.getId());
                check.setObjnum(dtStudent.getStunum());
                check.setObjname(dtStudent.getStudentName());
                if(syncStatus.equals(2)){
                    check.setCheckResult(3);
                }else{
                    check.setCheckResult(4);
                }
                check.setCheckType(1L);
                check.setRemark(reason);
                check.setCreateBy(ShiroUtils.getSysUser().getUserName());
                dtBasedataCheckMapper.insertDtBasedataCheck(check);
            }
        }
        if(changeType.equals("transferCar")){
            DtTransferCar dtCar = new DtTransferCar();
            dtCar.setIds(Convert.toStrArray(ids));

            List<DtTransferCar> cars = dtTransferCarMapper.selectDtTransferCarList(dtCar);
            for (DtTransferCar car : cars) {
                DtBasedataCheck check = new DtBasedataCheck();
                check.setInscode(car.getInscode());
                check.setObjId(car.getId().intValue());
                check.setObjnum(car.getTransfernum());
                check.setObjname(car.getLicnum());
                if(syncStatus.equals(2)){
                    check.setCheckResult(3);
                }else{
                    check.setCheckResult(4);
                }
                check.setCheckType(13L);
                check.setRemark(reason);
                check.setCreateBy(ShiroUtils.getSysUser().getUserName());
                dtBasedataCheckMapper.insertDtBasedataCheck(check);
            }
        }
        if(changeType.equals("transferCoach")) {
            DtTransferCoach coach = new DtTransferCoach();
            coach.setIds(Convert.toStrArray(ids));
            List<DtTransferCoach> coachs = dtTransferCoachMapper.selectDtTransferCoachList(coach);
            for (DtTransferCoach coa : coachs) {
                DtBasedataCheck check = new DtBasedataCheck();
                check.setInscode(coa.getInscode());
                check.setObjId(coa.getId().intValue());
                check.setObjnum(coa.getTransfernum());
                check.setObjname(coa.getCoachName());
                if(syncStatus.equals(2)){
                    check.setCheckResult(3);
                }else{
                    check.setCheckResult(4);
                }
                check.setCheckType(14L);
                check.setRemark(reason);
                check.setCreateBy(ShiroUtils.getSysUser().getUserName());
                dtBasedataCheckMapper.insertDtBasedataCheck(check);
            }
        }
        return commonMapper.changeSyncStatus(changeType,Convert.toStrArray(ids),syncStatus);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int changeCheckStatus(String changeType, String ids, Integer checkStatus,String reason) {
        if(changeType.equals("car")){
            DtCar dtCar = new DtCar();
            dtCar.setIds(Convert.toStrArray(ids));
            List<DtCar> cars = dtCarMapper.selectDtCarList(dtCar);
            for (DtCar car : cars) {
                DtBasedataCheck check = new DtBasedataCheck();
                check.setInscode(car.getInscode());
                check.setObjId(car.getId());
                check.setObjnum(car.getCarnum());
                check.setObjname(car.getLicnum());
                check.setCheckResult(checkStatus);
                check.setCheckType(5L);
                check.setRemark(reason);
                check.setCreateBy(ShiroUtils.getSysUser().getUserName());
                dtBasedataCheckMapper.insertDtBasedataCheck(check);
            }
        }
        if(changeType.equals("coach")) {
            DtCoach coach = new DtCoach();
            coach.setIds(Convert.toStrArray(ids));
            List<DtCoach> coachs = dtCoachMapper.selectDtCoachList(coach);
            for (DtCoach coa : coachs) {
                DtBasedataCheck check = new DtBasedataCheck();
                check.setInscode(coa.getInscode());
                check.setObjId(coa.getId());
                check.setObjnum(coa.getCoachnum());
                check.setObjname(coa.getCoachName());
                check.setCheckResult(checkStatus);
                check.setCheckType(3L);
                check.setRemark(reason);
                check.setCreateBy(ShiroUtils.getSysUser().getUserName());
                dtBasedataCheckMapper.insertDtBasedataCheck(check);
            }
        }
        if(changeType.equals("device")){
            DtDevice device = new DtDevice();
            device.setIds(Convert.toStrArray(ids));
            List<DtDevice> devices = dtDeviceMapper.selectDtDeviceList(device);
            for (DtDevice dtDevice : devices) {
                DtBasedataCheck check = new DtBasedataCheck();
                check.setInscode(dtDevice.getInscode());
                check.setObjId(dtDevice.getId());
                check.setObjnum(dtDevice.getDevnum());
                check.setObjname(dtDevice.getImei());
                check.setCheckResult(checkStatus);
                check.setCheckType(4L);
                check.setRemark(reason);
                check.setCreateBy(ShiroUtils.getSysUser().getUserName());
                dtBasedataCheckMapper.insertDtBasedataCheck(check);
            }
        }
        if(changeType.equals("examine")){
            DtExamine examine = new DtExamine();
            examine.setIds(Convert.toStrArray(ids));
            List<DtExamine> examines = dtExamineMapper.selectDtExamineList(examine);
            for (DtExamine dtExamine : examines) {
                DtBasedataCheck check = new DtBasedataCheck();
                check.setInscode(dtExamine.getInscode());
                check.setObjId(dtExamine.getId());
                check.setObjnum(dtExamine.getExamnum());
                check.setObjname(dtExamine.getExamineName());
                check.setCheckResult(checkStatus);
                check.setCheckType(7L);
                check.setRemark(reason);
                check.setCreateBy(ShiroUtils.getSysUser().getUserName());
                dtBasedataCheckMapper.insertDtBasedataCheck(check);
            }
        }
        if(changeType.equals("regions")){
            DtRegions regions = new DtRegions();
            regions.setIds(Convert.toStrArray(ids));
            List<DtRegions> list = dtRegionsMapper.selectDtRegionsList(regions);
            for (DtRegions dtRegions : list) {
                DtBasedataCheck check = new DtBasedataCheck();
                check.setInscode(dtRegions.getInscode());
                check.setObjId(dtRegions.getId());
                check.setObjnum(dtRegions.getSeq());
                check.setObjname(dtRegions.getRegionsName());
                check.setCheckResult(checkStatus);
                check.setCheckType(9L);
                check.setRemark(reason);
                check.setCreateBy(ShiroUtils.getSysUser().getUserName());
                dtBasedataCheckMapper.insertDtBasedataCheck(check);
            }
        }
        if(changeType.equals("school")){
            DtSchool school = new DtSchool();
            school.setIds(Convert.toStrArray(ids));
            List<DtSchool> schools = dtSchoolMapper.selectDtSchoolList(school);
            for (DtSchool dtSchool : schools) {
                DtBasedataCheck check = new DtBasedataCheck();
                check.setInscode(dtSchool.getInscode());
                check.setObjId(dtSchool.getId().intValue());
                check.setObjnum(dtSchool.getInscode());
                check.setObjname(dtSchool.getShortname());
                check.setCheckResult(checkStatus);
                check.setCheckType(2L);
                check.setRemark(reason);
                check.setCreateBy(ShiroUtils.getSysUser().getUserName());
                dtBasedataCheckMapper.insertDtBasedataCheck(check);
            }
        }
        if(changeType.equals("security")){
            DtSecurity security = new DtSecurity();
            security.setIds(Convert.toStrArray(ids));
            List<DtSecurity> securities = dtSecurityMapper.selectDtSecurityList(security);
            for (DtSecurity dtSecurity : securities) {
                DtBasedataCheck check = new DtBasedataCheck();
                check.setInscode(dtSecurity.getInscode());
                check.setObjId(dtSecurity.getId());
                check.setObjnum(dtSecurity.getSecunum());
                check.setObjname(dtSecurity.getSecurityName());
                check.setCheckResult(checkStatus);
                check.setCheckType(6L);
                check.setRemark(reason);
                check.setCreateBy(ShiroUtils.getSysUser().getUserName());
                dtBasedataCheckMapper.insertDtBasedataCheck(check);
            }
        }
        if(changeType.equals("student")){
            DtStudent student = new DtStudent();
            student.setIds(Convert.toStrArray(ids));
            List<DtStudent> students = dtStudentMapper.selectDtStudentList(student);
            for (DtStudent dtStudent : students) {
                DtBasedataCheck check = new DtBasedataCheck();
                check.setInscode(dtStudent.getInscode());
                check.setObjId(dtStudent.getId());
                check.setObjnum(dtStudent.getStunum());
                check.setObjname(dtStudent.getStudentName());
                check.setCheckResult(checkStatus);
                check.setCheckType(1L);
                check.setRemark(reason);
                check.setCreateBy(ShiroUtils.getSysUser().getUserName());
                dtBasedataCheckMapper.insertDtBasedataCheck(check);
            }
        }
        if(changeType.equals("transferCar")){
            DtTransferCar dtCar = new DtTransferCar();
            dtCar.setIds(Convert.toStrArray(ids));

            List<DtTransferCar> cars = dtTransferCarMapper.selectDtTransferCarList(dtCar);
            for (DtTransferCar car : cars) {
                DtBasedataCheck check = new DtBasedataCheck();
                check.setInscode(car.getInscode());
                check.setObjId(car.getId().intValue());
                check.setObjnum(car.getTransfernum());
                check.setObjname(car.getLicnum());
                check.setCheckResult(checkStatus);
                check.setCheckType(13L);
                check.setRemark(reason);
                check.setCreateBy(ShiroUtils.getSysUser().getUserName());
                dtBasedataCheckMapper.insertDtBasedataCheck(check);
            }
        }
        if(changeType.equals("transferCoach")) {
            DtTransferCoach coach = new DtTransferCoach();
            coach.setIds(Convert.toStrArray(ids));
            List<DtTransferCoach> coachs = dtTransferCoachMapper.selectDtTransferCoachList(coach);
            for (DtTransferCoach coa : coachs) {
                DtBasedataCheck check = new DtBasedataCheck();
                check.setInscode(coa.getInscode());
                check.setObjId(coa.getId().intValue());
                check.setObjnum(coa.getTransfernum());
                check.setObjname(coa.getCoachName());
                check.setCheckResult(checkStatus);
                check.setCheckType(14L);
                check.setRemark(reason);
                check.setCreateBy(ShiroUtils.getSysUser().getUserName());
                dtBasedataCheckMapper.insertDtBasedataCheck(check);
            }
        }
        return commonMapper.changeCheckStatus(changeType,Convert.toStrArray(ids),checkStatus);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int changeBlackStatus(String changeType, String ids, Integer blackStatus,String reason) {
        //car=教练车,coach=教练,device=设备,examine=考核员,regions=教学区域,school=机构,security=安全员,student=学员
        if(changeType.equals("car")){
            DtCar dtCar = new DtCar();
            dtCar.setIds(Convert.toStrArray(ids));
            List<DtCar> cars = dtCarMapper.selectDtCarList(dtCar);
            for (DtCar car : cars) {
                DtBlacklist dtBlacklist = new DtBlacklist();
                dtBlacklist.setBlacktype(changeType);
                if(blackStatus == 0){
                    dtBlacklist.setInorout(2L);
                }else{
                    dtBlacklist.setInorout(1L);
                }
                dtBlacklist.setInscode(car.getInscode());
                dtBlacklist.setBasecode(car.getCarnum());
                dtBlacklist.setReason(reason);
                dtBlacklist.setCreateBy(ShiroUtils.getSysUser().getUserName());
                dtBlacklistMapper.insertDtBlacklist(dtBlacklist);
            }
        }
        if(changeType.equals("coach")){
            DtCoach coach = new DtCoach();
            coach.setIds(Convert.toStrArray(ids));
            List<DtCoach> coachs = dtCoachMapper.selectDtCoachList(coach);
            for (DtCoach coa : coachs) {
                DtBlacklist dtBlacklist = new DtBlacklist();
                dtBlacklist.setBlacktype(changeType);
                if(blackStatus == 0){
                    dtBlacklist.setInorout(2L);
                }else{
                    dtBlacklist.setInorout(1L);
                }
                dtBlacklist.setInscode(coa.getInscode());
                dtBlacklist.setBasecode(coa.getCoachnum());
                dtBlacklist.setReason(reason);
                dtBlacklist.setCreateBy(ShiroUtils.getSysUser().getUserName());
                dtBlacklistMapper.insertDtBlacklist(dtBlacklist);
            }
        }
        if(changeType.equals("device")){
            DtDevice device = new DtDevice();
            device.setIds(Convert.toStrArray(ids));
            List<DtDevice> devices = dtDeviceMapper.selectDtDeviceList(device);
            for (DtDevice dtDevice : devices) {
                DtBlacklist dtBlacklist = new DtBlacklist();
                dtBlacklist.setBlacktype(changeType);
                if(blackStatus == 0){
                    dtBlacklist.setInorout(2L);
                }else{
                    dtBlacklist.setInorout(1L);
                }
                dtBlacklist.setInscode(dtDevice.getInscode());
                dtBlacklist.setBasecode(dtDevice.getDevnum());
                dtBlacklist.setReason(reason);
                dtBlacklist.setCreateBy(ShiroUtils.getSysUser().getUserName());
                dtBlacklistMapper.insertDtBlacklist(dtBlacklist);
            }
        }
        if(changeType.equals("examine")){
            DtExamine examine = new DtExamine();
            examine.setIds(Convert.toStrArray(ids));
            List<DtExamine> examines = dtExamineMapper.selectDtExamineList(examine);
            for (DtExamine dtExamine : examines) {
                DtBlacklist dtBlacklist = new DtBlacklist();
                dtBlacklist.setBlacktype(changeType);
                if(blackStatus == 0){
                    dtBlacklist.setInorout(2L);
                }else{
                    dtBlacklist.setInorout(1L);
                }
                dtBlacklist.setInscode(dtExamine.getInscode());
                dtBlacklist.setBasecode(dtExamine.getExamnum());
                dtBlacklist.setReason(reason);
                dtBlacklist.setCreateBy(ShiroUtils.getSysUser().getUserName());
                dtBlacklistMapper.insertDtBlacklist(dtBlacklist);
            }
        }
        if(changeType.equals("regions")){
            DtRegions regions = new DtRegions();
            regions.setIds(Convert.toStrArray(ids));
            List<DtRegions> list = dtRegionsMapper.selectDtRegionsList(regions);
            for (DtRegions dtRegions : list) {
                DtBlacklist dtBlacklist = new DtBlacklist();
                dtBlacklist.setBlacktype(changeType);
                if(blackStatus == 0){
                    dtBlacklist.setInorout(2L);
                }else{
                    dtBlacklist.setInorout(1L);
                }
                dtBlacklist.setInscode(dtRegions.getInscode());
                dtBlacklist.setBasecode(dtRegions.getSeq());
                dtBlacklist.setReason(reason);
                dtBlacklist.setCreateBy(ShiroUtils.getSysUser().getUserName());
                dtBlacklistMapper.insertDtBlacklist(dtBlacklist);
            }
        }
        if(changeType.equals("school")){
            DtSchool school = new DtSchool();
            school.setIds(Convert.toStrArray(ids));
            List<DtSchool> schools = dtSchoolMapper.selectDtSchoolList(school);
            for (DtSchool dtSchool : schools) {
                DtBlacklist dtBlacklist = new DtBlacklist();
                dtBlacklist.setBlacktype(changeType);
                if(blackStatus == 0){
                    dtBlacklist.setInorout(2L);
                }else{
                    dtBlacklist.setInorout(1L);
                }
                dtBlacklist.setInscode(dtSchool.getInscode());
                dtBlacklist.setBasecode(dtSchool.getInscode());
                dtBlacklist.setReason(reason);
                dtBlacklist.setCreateBy(ShiroUtils.getSysUser().getUserName());
                dtBlacklistMapper.insertDtBlacklist(dtBlacklist);
            }
        }
        if(changeType.equals("security")){
            DtSecurity security = new DtSecurity();
            security.setIds(Convert.toStrArray(ids));
            List<DtSecurity> securities = dtSecurityMapper.selectDtSecurityList(security);
            for (DtSecurity dtSecurity : securities) {
                DtBlacklist dtBlacklist = new DtBlacklist();
                dtBlacklist.setBlacktype(changeType);
                if(blackStatus == 0){
                    dtBlacklist.setInorout(2L);
                }else{
                    dtBlacklist.setInorout(1L);
                }
                dtBlacklist.setInscode(dtSecurity.getInscode());
                dtBlacklist.setBasecode(dtSecurity.getSecunum());
                dtBlacklist.setReason(reason);
                dtBlacklist.setCreateBy(ShiroUtils.getSysUser().getUserName());
                dtBlacklistMapper.insertDtBlacklist(dtBlacklist);
            }
        }
        if(changeType.equals("student")){
            DtStudent student = new DtStudent();
            student.setIds(Convert.toStrArray(ids));
            List<DtStudent> students = dtStudentMapper.selectDtStudentList(student);
            for (DtStudent dtStudent : students) {
                DtBlacklist dtBlacklist = new DtBlacklist();
                dtBlacklist.setBlacktype(changeType);
                if(blackStatus == 0){
                    dtBlacklist.setInorout(2L);
                }else{
                    dtBlacklist.setInorout(1L);
                }
                dtBlacklist.setInscode(dtStudent.getInscode());
                dtBlacklist.setBasecode(dtStudent.getStunum());
                dtBlacklist.setReason(reason);
                dtBlacklist.setCreateBy(ShiroUtils.getSysUser().getUserName());
                dtBlacklistMapper.insertDtBlacklist(dtBlacklist);
            }
        }
        return commonMapper.changeBlackStatus(changeType,Convert.toStrArray(ids),blackStatus);
    }

    @Override
    public int changeBusistatus(String changeType, String ids, Integer newbusistatus, String reason) {
        //car=教练车,coach=教练,device=设备,examine=考核员,regions=教学区域,school=机构,security=安全员,student=学员
        if(changeType.equals("car")){
            DtCar dtCar = new DtCar();
            dtCar.setIds(Convert.toStrArray(ids));
            List<DtCar> cars = dtCarMapper.selectDtCarList(dtCar);
            for (DtCar car : cars) {
                DtStatusChange statusChange = new DtStatusChange();
                statusChange.setSubtype(changeType);
                statusChange.setOldbusistatus(car.getBusistatus());
                statusChange.setNewbusistatus(newbusistatus);
                statusChange.setInscode(car.getInscode());
                statusChange.setBasecode(car.getCarnum());
                statusChange.setReason(reason);
                statusChange.setCreateBy(ShiroUtils.getSysUser().getUserName());
                dtStatusChangeMapper.insertDtStatusChange(statusChange);
            }
        }
        if(changeType.equals("coach")){
            DtCoach coach = new DtCoach();
            coach.setIds(Convert.toStrArray(ids));
            List<DtCoach> coachs = dtCoachMapper.selectDtCoachList(coach);
            for (DtCoach coa : coachs) {
                DtStatusChange statusChange = new DtStatusChange();
                statusChange.setSubtype(changeType);
                statusChange.setOldbusistatus(coa.getBusistatus());
                statusChange.setNewbusistatus(newbusistatus);
                statusChange.setInscode(coa.getInscode());
                statusChange.setBasecode(coa.getCoachnum());
                statusChange.setReason(reason);
                statusChange.setCreateBy(ShiroUtils.getSysUser().getUserName());
                dtStatusChangeMapper.insertDtStatusChange(statusChange);
            }
        }
        if(changeType.equals("school")){
            DtSchool school = new DtSchool();
            school.setIds(Convert.toStrArray(ids));
            List<DtSchool> schools = dtSchoolMapper.selectDtSchoolList(school);
            for (DtSchool dtSchool : schools) {
                DtStatusChange statusChange = new DtStatusChange();
                statusChange.setSubtype(changeType);
                statusChange.setOldbusistatus(dtSchool.getBusistatus());
                statusChange.setNewbusistatus(newbusistatus);
                statusChange.setInscode(dtSchool.getInscode());
                statusChange.setBasecode(dtSchool.getInscode());
                statusChange.setReason(reason);
                statusChange.setCreateBy(ShiroUtils.getSysUser().getUserName());
                dtStatusChangeMapper.insertDtStatusChange(statusChange);
            }
        }

        return commonMapper.changeBusistatus(changeType,Convert.toStrArray(ids),newbusistatus);

    }
}
