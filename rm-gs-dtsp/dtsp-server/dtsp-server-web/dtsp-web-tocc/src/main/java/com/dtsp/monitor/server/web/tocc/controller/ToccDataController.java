package com.dtsp.monitor.server.web.tocc.controller;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dtsp.monitor.data.system.pub.domain.*;
import com.dtsp.monitor.data.system.pub.service.*;
import com.dtsp.monitor.server.web.common.enums.ResponseCode;
import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.tocc.request.ToccDataRequest;
import com.dtsp.monitor.server.web.tocc.response.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @Author mlx
 * @Date: 2024-12-23
 * @Description: tocc数据交换接口
 */
@RestController
@RequestMapping("/api/tocc")
public class ToccDataController {
    /**
     1、驾培培训机构列表
     2、驾培教练列表
     3、驾培车辆列表
     4、驾培电子围栏
     5、驾培学员列表
     6、培训过程照片
     */
    @Autowired
    private IDtSchoolService schoolService;
    @Autowired
    private IDtCoachService coachService;
    @Autowired
    private IDtCarService carService;
    @Autowired
    private IDtRegionsService regionsService;
    @Autowired
    private IDtStudentService studentService;
    @Autowired
    private IDtTeachTimeService teachTimeService;

    @Autowired
    private IDtTeachRecorddtlService teachRecorddtlService;

    @Autowired
    private IDtFileService fileService;

    @PostMapping("/data")
    public RestResult toccData(@RequestBody @Valid ToccDataRequest toccDataRequest){
        //根据请求参数dataType类型执行不同的方法
        switch (toccDataRequest.getDataType()){
            case "school":
                IPage<DtSchool> schoolPage = new Page<>(toccDataRequest.getCurrent(), toccDataRequest.getSize());
                IPage<DtSchool> schoolPageList = this.schoolService.page(schoolPage, new LambdaQueryWrapper<DtSchool>()
                        .between(DtSchool::getUpdateTime, toccDataRequest.getStartTime(), toccDataRequest.getEndTime())
                        .orderByAsc(DtSchool::getId));

                ToccDataResponse<DtSchoolResponse> schoolResponse = new ToccDataResponse<>();
                schoolResponse.setTotal(schoolPageList.getTotal());
                schoolResponse.setCurrent(schoolPageList.getCurrent());
                schoolResponse.setSize(schoolPageList.getSize());
                List<DtSchoolResponse> schoolResponses = schoolPageList.getRecords().stream().map(d->{
                    DtSchoolResponse response = new DtSchoolResponse();
                    BeanUtil.copyProperties(d, response);
                    return response;
                }).collect(Collectors.toList());
                schoolResponse.setResults(schoolResponses);
                return RestResult.success(schoolResponse);
            case "coach":
                IPage<DtCoach> coachPage = new Page<>(toccDataRequest.getCurrent(), toccDataRequest.getSize());
                IPage<DtCoach> coachPageList = this.coachService.page(coachPage, new LambdaQueryWrapper<DtCoach>()
                        .between(DtCoach::getUpdateTime, toccDataRequest.getStartTime(), toccDataRequest.getEndTime())
                        .orderByAsc(DtCoach::getId));

                ToccDataResponse<DtCoachResponse> coachResponse = new ToccDataResponse<>();
                coachResponse.setTotal(coachPageList.getTotal());
                coachResponse.setCurrent(coachPageList.getCurrent());
                coachResponse.setSize(coachPageList.getSize());
                List<DtCoachResponse> coachResponses = coachPageList.getRecords().stream().map(d->{
                    DtCoachResponse response = new DtCoachResponse();
                    BeanUtil.copyProperties(d, response);
                    return response;
                }).collect(Collectors.toList());
                coachResponse.setResults(coachResponses);
                return RestResult.success(coachResponse);
            case "region":
                IPage<DtRegions> regionPage = new Page<>(toccDataRequest.getCurrent(), toccDataRequest.getSize());
                IPage<DtRegions> regionPageList = this.regionsService.page(regionPage, new LambdaQueryWrapper<DtRegions>()
                        .between(DtRegions::getUpdateTime, toccDataRequest.getStartTime(), toccDataRequest.getEndTime())
                        .orderByAsc(DtRegions::getId));

                ToccDataResponse<DtRegionsResponse> regionResponse = new ToccDataResponse<>();
                regionResponse.setTotal(regionPageList.getTotal());
                regionResponse.setCurrent(regionPageList.getCurrent());
                regionResponse.setSize(regionPageList.getSize());
                List<DtRegionsResponse> regionResponses = regionPageList.getRecords().stream().map(d->{
                    DtRegionsResponse response = new DtRegionsResponse();
                    BeanUtil.copyProperties(d, response);
                    return response;
                }).collect(Collectors.toList());
                regionResponse.setResults(regionResponses);
                return RestResult.success(regionResponse);
            case "car":
                IPage<DtCar> carPage = new Page<>(toccDataRequest.getCurrent(), toccDataRequest.getSize());
                IPage<DtCar> carPageList = this.carService.page(carPage, new LambdaQueryWrapper<DtCar>()
                        .between(DtCar::getUpdateTime, toccDataRequest.getStartTime(), toccDataRequest.getEndTime())
                        .orderByAsc(DtCar::getId));


                ToccDataResponse<DtCarResponse> carResponse = new ToccDataResponse<>();
                carResponse.setTotal(carPageList.getTotal());
                carResponse.setCurrent(carPageList.getCurrent());
                carResponse.setSize(carPageList.getSize());
                List<DtCarResponse> carResponses = carPageList.getRecords().stream().map(d->{
                    DtCarResponse response = new DtCarResponse();
                    BeanUtil.copyProperties(d, response);
                    return response;
                }).collect(Collectors.toList());
                carResponse.setResults(carResponses);
                return RestResult.success(carResponse);
            case "student":
                IPage<DtStudent> studentPage = new Page<>(toccDataRequest.getCurrent(), toccDataRequest.getSize());
                IPage<DtStudent> studentPageList = this.studentService.page(studentPage, new LambdaQueryWrapper<DtStudent>()
                        .between(DtStudent::getUpdateTime, toccDataRequest.getStartTime(), toccDataRequest.getEndTime())
                        .orderByAsc(DtStudent::getId));

                ToccDataResponse<DtStudentResponse> studentResponse = new ToccDataResponse<>();
                studentResponse.setTotal(studentPageList.getTotal());
                studentResponse.setCurrent(studentPageList.getCurrent());
                studentResponse.setSize(studentPageList.getSize());
                List<DtStudentResponse> studentResponses = studentPageList.getRecords().stream().map(d->{
                    DtStudentResponse response = new DtStudentResponse();
                    BeanUtil.copyProperties(d, response);
                    return response;
                }).collect(Collectors.toList());
                studentResponse.setResults(studentResponses);
                return RestResult.success(studentResponse);
            case "teachImg":
                IPage<DtTeachRecorddtl> teachTimePage = new Page<>(toccDataRequest.getCurrent(), toccDataRequest.getSize());

                QueryWrapper<DtTeachRecorddtl> query = new QueryWrapper<DtTeachRecorddtl>()
                        .select("id, subjectid, class_id, inscode, stunum, coachnum, coach_name, carnum, licnum, devnum, platnum, recnum, class_code, traintype, part_code, project_code, subjcode, photo1, photo2, photo3, starttime, endtime, duration, mileage, avevelocity, coacmt, total, part1, part2, part3, part4, comment_id, complaint_id, region_id, check_type, is_report, reasonid, reasondesc, busi_type,appeal_status,create_time, create_by, update_time, update_by, deleted_at, exam_validtime, reexam_validtime, lastexam_validtime, valid_mileage, (select f.url from dt_file f where f.id=photo1) as photo1Url, (select f.url from dt_file f where f.id=photo2) as photo2Url, (select f.url from dt_file f where f.id=photo3) as photo3Url");
                query.lambda()
                        .between(DtTeachRecorddtl::getCreateTime, toccDataRequest.getStartTime(), toccDataRequest.getEndTime())
                        .orderByAsc(DtTeachRecorddtl::getId);
                IPage<DtTeachRecorddtl> teachRecorddtlPageList = this.teachRecorddtlService.page(teachTimePage, query);
                ToccDataResponse<DtTeachRecorddtlResponse> teachTecordResponse = new ToccDataResponse<>();
                teachTecordResponse.setTotal(teachRecorddtlPageList.getTotal());
                teachTecordResponse.setCurrent(teachRecorddtlPageList.getCurrent());
                teachTecordResponse.setSize(teachRecorddtlPageList.getSize());
                List<DtTeachRecorddtlResponse> teachTecordResponses = teachRecorddtlPageList.getRecords().stream().map(d->{
                    DtTeachRecorddtlResponse response = new DtTeachRecorddtlResponse();
                    BeanUtil.copyProperties(d, response);
                    return response;
                }).collect(Collectors.toList());
                teachTecordResponse.setResults(teachTecordResponses);
                return RestResult.success(teachTecordResponse);
            default:
                return RestResult.fail(ResponseCode.FAILED);
        }
    }


}