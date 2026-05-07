package com.dtsp.monitor.data.system.pub.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.base.common.core.text.Convert;
import com.dtsp.monitor.base.common.utils.ShiroUtils;
import com.dtsp.monitor.base.common.utils.StringUtils;
import com.dtsp.monitor.data.system.pub.Vo.CarDistrictVo;
import com.dtsp.monitor.data.system.pub.Vo.CheckTotalVo;
import com.dtsp.monitor.data.system.pub.Vo.RealCntVo;
import com.dtsp.monitor.data.system.pub.domain.DtCar;
import com.dtsp.monitor.data.system.pub.domain.DtFile;
import com.dtsp.monitor.data.system.pub.domain.SysConfig;
import com.dtsp.monitor.data.system.pub.mapper.*;
import com.dtsp.monitor.data.system.pub.service.IDtCarService;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.compress.utils.Lists;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 车辆信息Service业务层处理
 *
 * @author sh
 * @date 2024-06-24
 */
@Service
public class DtCarServiceImpl extends ServiceImpl<DtCarMapper, DtCar> implements IDtCarService {
    @Autowired
    private DtCarMapper dtCarMapper;
    @Autowired
    private DtJurisdictionMapper dtJurisdictionMapper;
    @Autowired
    private DtSchoolMapper dtSchoolMapper;
    @Autowired
    private SysConfigMapper sysConfigMapper;

    @Autowired
    private DtFileMapper dtFileMapper;

    @Autowired
    private DtRegionsMapper regionsMapper;

    @Autowired
    private DtExamineMapper examineMapper;

    @Autowired
    private DtSecurityMapper securityMapper;

    @Autowired
    private DtCoachMapper coachMapper;


    /**
     * 查询车辆信息
     *
     * @param id 车辆信息主键
     * @return 车辆信息
     */
    @Override
    public DtCar selectDtCarById(Integer id) {
        return dtCarMapper.selectDtCarById(id);
    }

    /**
     * 查询车辆信息列表
     *
     * @param dtCar 车辆信息
     * @return 车辆信息
     */
    @Override
    public List<DtCar> selectDtCarList(DtCar dtCar) {
        List<DtCar> list = dtCarMapper.selectDtCarList(dtCar);
        if (!list.isEmpty()){
            Set<String> fileids = list.stream()
                    .map(DtCar::getPhoto)
                    .collect(Collectors.toCollection(HashSet::new));

            List<DtFile> files = dtFileMapper.queryByFileids(fileids);
            Map<String,String> filemap = new HashMap<>();
            if(!files.isEmpty()){
                for (DtFile file : files) {
                    filemap.put(String.valueOf(file.getFileId()),file.getUrl());
                }
            }
            list.forEach(car -> {
                if(!files.isEmpty()){
                    if(filemap.get(car.getPhoto()) != null){
                        car.setPhotourl(filemap.get(car.getPhoto()));
                    }else{
                        car.setPhotourl(car.getPhoto());
                    }
                }else{
                    car.setPhotourl(car.getPhoto());
                }
            });
        }
        return list;
    }

    /**
     * 新增车辆信息
     *
     * @param dtCar 车辆信息
     * @return 结果
     */
    @Override
    public int insertDtCar(DtCar dtCar) {
        return dtCarMapper.insertDtCar(dtCar);
    }

    /**
     * 修改车辆信息
     *
     * @param dtCar 车辆信息
     * @return 结果
     */
    @Override
    public int updateDtCar(DtCar dtCar) {
        return dtCarMapper.updateDtCar(dtCar);
    }

    /**
     * 批量删除车辆信息
     *
     * @param ids 需要删除的车辆信息主键
     * @return 结果
     */
    @Override
    public int deleteDtCarByIds(String ids) {
        return dtCarMapper.deleteDtCarByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除车辆信息信息
     *
     * @param id 车辆信息主键
     * @return 结果
     */
    @Override
    public int deleteDtCarById(Integer id) {
        return dtCarMapper.deleteDtCarById(id);
    }

    @Override
    public DtCar queryByLicnum(String inscode, String licnum) {
        return dtCarMapper.queryByLicnum(inscode, licnum);
    }

    @Override
    public DtCar selectByLicnum(String licnum) {
        return dtCarMapper.selectByLicnum(licnum);
    }

    @Override
    public DtCar queryByCarnumm(String carnum) {
        return dtCarMapper.queryByCarnumm(carnum);
    }

    @Override
    public int changeBusistatus(DtCar dtCar) {
        return dtCarMapper.changeBusistatus(dtCar);
    }

    @Override
    public void updateCarStatus(String plateNo, String location, boolean boo) {
        if (plateNo != null) {
            LambdaUpdateWrapper<DtCar> updateWrapper = new LambdaUpdateWrapper<DtCar>()
                    .eq(DtCar::getLicnum, plateNo)
                    .set(DtCar::getLocation, location)
                    .set(DtCar::getOnlineTime, LocalDateTime.now());
            if(boo){
                updateWrapper.set(DtCar::getPxOnlineTime, LocalDateTime.now());
            }
            this.update(updateWrapper);
        }

    }

    @Override
    public int calCarCnt(List<Long> jurids,List<Long> schoolids) {
        return dtCarMapper.calCarCnt(jurids,schoolids);
    }

    @Override
    public List<RealCntVo> calCarCntByDistrict() {
        List<RealCntVo> realCntList = new ArrayList<>();
        List<Long> jurids = new ArrayList<>();
        List<Long> schoolids = new ArrayList<>();
        if(!ShiroUtils.getSysUser().isAdmin()){
            jurids = dtJurisdictionMapper.selectJuridsByUserid(ShiroUtils.getSysUser().getUserId());
        }
        if(!ShiroUtils.getSysUser().isAdmin()){
            schoolids = dtSchoolMapper.selectSchoolidsByUserid(ShiroUtils.getSysUser().getUserId());
        }

        List<CarDistrictVo> list = dtCarMapper.queryCarByDistrict(jurids,schoolids);
        if (CollectionUtils.isNotEmpty(list)) {
            Map<String, List<CarDistrictVo>> map = list.stream().filter(s -> StringUtils.isNotEmpty(s.getDistrictName())).collect(Collectors.groupingBy(CarDistrictVo::getDistrictName));
            RealCntVo realCntVo = null;
            for (Map.Entry<String, List<CarDistrictVo>> entry : map.entrySet()) {
                realCntVo = new RealCntVo();
                List<CarDistrictVo> vos = map.get(entry.getKey());
                realCntVo.setDistrictName(entry.getKey());
                if (CollectionUtils.isNotEmpty(vos)) {
                    realCntVo.setCnt(vos.size());
                } else {
                    realCntVo.setCnt(0);
                }
                realCntList.add(realCntVo);
            }
        }
        return realCntList;
    }

    @Override
    public Long getCarOnlineCnt() {
        SysConfig config = sysConfigMapper.checkConfigKeyUnique("car_online_time");
        if(ObjectUtil.isNotEmpty(config)){
            Integer minute = Integer.valueOf(config.getConfigValue());
            return dtCarMapper.getCarOnlineCnt(minute);
        }
        return 0L;
    }

    @Override
    public List<DtCar> getCarOnlineList() {
        SysConfig config = sysConfigMapper.checkConfigKeyUnique("car_online_time");
        if(ObjectUtil.isNotEmpty(config)){
            Integer minute = Integer.valueOf(config.getConfigValue());
            return dtCarMapper.getCarOnlineList(minute);
        }
        return Lists.newArrayList();
    }

    @Override
    public List<DtCar> getCarNotOnlineList() {
        SysConfig config = sysConfigMapper.checkConfigKeyUnique("car_online_time");
        if(ObjectUtil.isNotEmpty(config)){
            Integer minute = Integer.valueOf(config.getConfigValue());
            return dtCarMapper.getCarNotOnlineList(minute);
        }
        return Lists.newArrayList();
    }

    @Override
    public Long getCarPxOnlineCnt() {
        SysConfig config = sysConfigMapper.checkConfigKeyUnique("car_px_online_time");
        if(ObjectUtil.isNotEmpty(config)){
            Integer minute = Integer.valueOf(config.getConfigValue());
            return dtCarMapper.getCarPxOnlineCnt(minute);
        }
        return 0L;
    }

    @Override
    public CheckTotalVo checkTotalByDistrict() {
        List<Long> jurids = new ArrayList<>();
        List<Long> schoolids = new ArrayList<>();
        if(!ShiroUtils.getSysUser().isAdmin()){
            jurids = dtJurisdictionMapper.selectJuridsByUserid(ShiroUtils.getSysUser().getUserId());
        }
        if(!ShiroUtils.getSysUser().isAdmin()){
            schoolids = dtSchoolMapper.selectSchoolidsByUserid(ShiroUtils.getSysUser().getUserId());
        }
        Long unCheckCount = dtCarMapper.queryCarUnCheckByDistrict(jurids,schoolids);
        Long checkCount = dtCarMapper.queryCarCheckByDistrict(jurids,schoolids);
        CheckTotalVo vo  = new CheckTotalVo();
        vo.setCarCheck(checkCount);
        vo.setCarUnCheck(unCheckCount);
        return vo;
    }
}
