package com.dtsp.monitor.server.web.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.dtsp.monitor.base.common.utils.StringUtils;
import com.dtsp.monitor.data.system.pub.domain.DtRegions;
import com.dtsp.monitor.data.system.pub.domain.DtSchool;
import com.dtsp.monitor.data.system.pub.domain.DtSchoolChgbasedata;
import com.dtsp.monitor.data.system.pub.enums.*;
import com.dtsp.monitor.data.system.pub.service.IDtRegionsService;
import com.dtsp.monitor.data.system.pub.service.IDtSchoolChgbasedataService;
import com.dtsp.monitor.data.system.pub.service.IDtSchoolService;
import com.dtsp.monitor.data.system.pub.utils.ChgData;
import com.dtsp.monitor.data.system.pub.utils.CommonUtils;
import com.dtsp.monitor.server.web.common.enums.ResponseCode;
import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.request.RegionRequest;
import com.dtsp.monitor.server.web.response.RegionReviewResponse;
import com.dtsp.monitor.server.web.service.RegionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
public class RegionServiceImpl implements RegionService {
    private static final Logger logger = LoggerFactory.getLogger(RegionServiceImpl.class);
    @Autowired
    private IDtSchoolService schoolService;
    @Autowired
    private IDtRegionsService regionsService;
    @Autowired
    private IDtSchoolChgbasedataService chgService;

    @Override
    public RestResult addOrUpdateRegion(RegionRequest regionRequest) {
        logger.info("新增修改教学区域请求参数：{}", JSONObject.toJSONString(regionRequest));
        DtSchool dtSchool = schoolService.queryByInscode(regionRequest.getInscode());
        if (Objects.isNull(dtSchool)) {
            return RestResult.fail(ResponseCode.SCHOO_NOT_EXIST);
        }
        if (!CheckStatus.CHECKED.getCode().equals(dtSchool.getCheckStatus())) {
            return RestResult.fail(ResponseCode.SCHOO_NOT_CHECKED_STATUS);
        }
        if (!SyncStatus.COMPLETE.getCode().equals(dtSchool.getSyncStatus())) {
            return RestResult.fail(ResponseCode.SCHOO_NOT_COMPLETE_STATUS);
        }
        DtRegions oldRegions = regionsService.queryBySeq(regionRequest.getInscode(), regionRequest.getSeq());
        int result;
        if (Objects.isNull(oldRegions)) {
            DtRegions regions = this.initDtRegions(dtSchool, regionRequest);
            result = regionsService.insertDtRegions(regions);
        } else {
            Set<ChgData> origin = new HashSet<>();
            Set<ChgData> updata = new HashSet<>();
            this.initDtUpdateRegions(origin, updata, oldRegions, regionRequest);
            result = regionsService.updateDtRegions(oldRegions);
            DtSchoolChgbasedata data = CommonUtils.initChgData(regionRequest.getInscode(), regionRequest.getSeq(),
                Chgtypes.REGIONS, origin, updata);
            chgService.insertDtSchoolChgbasedata(data);
        }
        if (result > 0) {
            return RestResult.success();
        } else {
            return RestResult.fail(ResponseCode.FAILED);
        }
    }

    private DtRegions initDtRegions(DtSchool dtSchool, RegionRequest regionRequest) {
        DtRegions regions = new DtRegions();
        regions.setInscode(dtSchool.getInscode());
        regions.setSchoolName(dtSchool.getSchoolname());
        regions.setSeq(regionRequest.getSeq());
        regions.setRegionsName(regionRequest.getName());
        regions.setAddress(regionRequest.getAddress());
        if(Objects.nonNull(regionRequest.getArea())){
            regions.setArea(regionRequest.getArea().toString());
        }
        regions.setType(regionRequest.getType());
        regions.setVehicletype(regionRequest.getVehicletype());
        regions.setPolygon(regionRequest.getPolygon());
        if (Objects.nonNull(regionRequest.getTotalvehnum())) {
            regions.setTotalvehnum(regionRequest.getTotalvehnum().toString());
        }
        if (Objects.nonNull(regionRequest.getCurvehnum())) {
            regions.setCurvehnum(regionRequest.getCurvehnum().toString());
        }
        regions.setFileId(regionRequest.getFileId());
        regions.setSyncStatus(SyncStatus.SUMIT.getCode());
        regions.setCheckStatus(CheckStatus.WAIT.getCode());
        regions.setSourceType(SourcesType.JISHI_FIRST.getCode());
        regions.setCreateTime(LocalDateTime.now());
        regions.setCreateBy("sys");
        regions.setUpdateTime(LocalDateTime.now());
        regions.setUpdateBy("sys");
        return regions;
    }

    private void initDtUpdateRegions(Set<ChgData> origin, Set<ChgData> updata, DtRegions regions,
        RegionRequest update) {
        regions.setSeq(update.getSeq());
        if (!StringUtils.equals(regions.getRegionsName(), update.getName())) {
            CommonUtils.collectChgData(origin, updata, "regionsName", regions.getRegionsName(), update.getName(),
                Datatypes.DATA.getCode());
            regions.setRegionsName(update.getName());
        }
        if (!StringUtils.equals(regions.getAddress(), update.getAddress())) {
            CommonUtils.collectChgData(origin, updata, "address", regions.getAddress(), update.getAddress(),
                Datatypes.DATA.getCode());
            regions.setAddress(update.getAddress());
        }
        if (!StringUtils.equals(regions.getArea(), update.getArea().toString())) {
            CommonUtils.collectChgData(origin, updata, "address", regions.getArea(), update.getArea().toString(),
                Datatypes.DATA.getCode());
            regions.setArea(update.getArea().toString());
        }
        if (!StringUtils.equals(regions.getType().toString(), update.getType().toString())) {
            CommonUtils.collectChgData(origin, updata, "type", regions.getType().toString(),
                update.getType().toString(), Datatypes.DATA.getCode());
            regions.setType(update.getType());
        }
        if (!StringUtils.equals(regions.getVehicletype(), update.getVehicletype())) {
            CommonUtils.collectChgData(origin, updata, "vehicletype", regions.getVehicletype(), update.getVehicletype(),
                Datatypes.DATA.getCode());
            regions.setVehicletype(update.getVehicletype());
        }
        if (Objects.nonNull(update.getTotalvehnum())) {
            if (!StringUtils.equals(regions.getTotalvehnum(), update.getTotalvehnum().toString())) {
                CommonUtils.collectChgData(origin, updata, "totalvehnum", regions.getTotalvehnum(),
                    update.getTotalvehnum().toString(), Datatypes.DATA.getCode());
                regions.setTotalvehnum(update.getTotalvehnum().toString());
            }
        }
        if (Objects.nonNull(update.getCurvehnum())) {
            if (!StringUtils.equals(regions.getCurvehnum(), update.getCurvehnum().toString())) {
                CommonUtils.collectChgData(origin, updata, "curvehnum", regions.getCurvehnum(),
                    update.getCurvehnum().toString(), Datatypes.DATA.getCode());
                regions.setCurvehnum(update.getCurvehnum().toString());
            }
        }
        if (!StringUtils.equals(regions.getFileId(), update.getFileId())) {
            CommonUtils.collectChgData(origin, updata, "fileId", regions.getFileId(), update.getFileId(),
                Datatypes.DATA.getCode());
            regions.setFileId(update.getFileId());
        }
        if (!StringUtils.equals(regions.getPolygon(), update.getPolygon())) {
            CommonUtils.collectChgData(origin, updata, "polygon", regions.getPolygon(), update.getPolygon(),
                    Datatypes.DATA.getCode());
            regions.setPolygon(update.getPolygon());
        }
        regions.setSourceType(SourcesType.JISHI.getCode());
        regions.setUpdateTime(LocalDateTime.now());
        regions.setUpdateBy("sys");
    }

    @Override
    public RestResult<RegionReviewResponse> regionReview(String inscode, String seq) {
        DtRegions dtRegions = regionsService.queryBySeq(inscode, seq);
        if (Objects.isNull(dtRegions)) {
            return RestResult.fail(ResponseCode.REGIONS_NOT_EXIST);
        }
        RegionReviewResponse response = new RegionReviewResponse();
        response.setInscode(dtRegions.getInscode());
        response.setSeq(dtRegions.getSeq());
        if (CheckStatus.CHECKED.getCode() == dtRegions.getCheckStatus()) {
            response.setFlag("1");
        } else {
            response.setFlag("2");
            response.setReason("");
        }
        return RestResult.success(response);
    }

    @Override
    public RestResult delete(String inscode, String seq) {
        DtRegions dtRegions = regionsService.queryBySeq(inscode, seq);
        if (Objects.isNull(dtRegions)) {
            return RestResult.fail(ResponseCode.REGIONS_NOT_EXIST);
        }
        dtRegions.setDelstatus(Delstatus.DELETE.getCode());
        int result = regionsService.updateDtRegions(dtRegions);
        if (result > 0) {
            return RestResult.success();
        } else {
            return RestResult.fail(ResponseCode.FAILED);
        }
    }

}
