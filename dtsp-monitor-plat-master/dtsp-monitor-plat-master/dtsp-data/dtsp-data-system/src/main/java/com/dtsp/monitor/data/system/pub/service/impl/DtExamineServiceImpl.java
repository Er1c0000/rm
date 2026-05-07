package com.dtsp.monitor.data.system.pub.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.base.common.core.text.Convert;
import com.dtsp.monitor.base.common.utils.ShiroUtils;
import com.dtsp.monitor.data.system.pub.Vo.CheckTotalVo;
import com.dtsp.monitor.data.system.pub.domain.DtExamine;
import com.dtsp.monitor.data.system.pub.mapper.DtExamineMapper;
import com.dtsp.monitor.data.system.pub.mapper.DtJurisdictionMapper;
import com.dtsp.monitor.data.system.pub.mapper.DtSchoolMapper;
import com.dtsp.monitor.data.system.pub.service.IDtExamineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * 考核员信息Service业务层处理
 *
 * @author sh
 * @date 2024-06-24
 */
@Service
public class DtExamineServiceImpl extends ServiceImpl<DtExamineMapper, DtExamine> implements IDtExamineService {
    @Resource
    private DtExamineMapper dtExamineMapper;

    @Autowired
    private DtJurisdictionMapper dtJurisdictionMapper;
    @Autowired
    private DtSchoolMapper dtSchoolMapper;

    /**
     * 查询考核员信息
     *
     * @param id 考核员信息主键
     * @return 考核员信息
     */
    @Override
    public DtExamine selectDtExamineById(Integer id) {
        return dtExamineMapper.selectDtExamineById(id);
    }

    /**
     * 查询考核员信息列表
     *
     * @param dtExamine 考核员信息
     * @return 考核员信息
     */
    @Override
    public List<DtExamine> selectDtExamineList(DtExamine dtExamine) {
        return dtExamineMapper.selectDtExamineList(dtExamine);
    }

    /**
     * 新增考核员信息
     *
     * @param dtExamine 考核员信息
     * @return 结果
     */
    @Override
    public int insertDtExamine(DtExamine dtExamine) {
        //dtExamine.setCreateTime(DateUtils.getNowDate());
        return dtExamineMapper.insertDtExamine(dtExamine);
    }

    /**
     * 修改考核员信息
     *
     * @param dtExamine 考核员信息
     * @return 结果
     */
    @Override
    public int updateDtExamine(DtExamine dtExamine) {
        //dtExamine.setUpdateTime(DateUtils.getNowDate());
        return dtExamineMapper.updateDtExamine(dtExamine);
    }

    /**
     * 批量删除考核员信息
     *
     * @param ids 需要删除的考核员信息主键
     * @return 结果
     */
    @Override
    public int deleteDtExamineByIds(String ids) {
        return dtExamineMapper.deleteDtExamineByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除考核员信息信息
     *
     * @param id 考核员信息主键
     * @return 结果
     */
    @Override
    public int deleteDtExamineById(Integer id) {
        return dtExamineMapper.deleteDtExamineById(id);
    }

    @Override
    public DtExamine queryByIdcard(String idcard) {
        return dtExamineMapper.queryByIdcard(idcard);
    }

    @Override
    public DtExamine queryByExamnum(String examnum) {
        return dtExamineMapper.queryByExamnum(examnum);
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

        Long check = dtExamineMapper.queryExamineCheckByDistrict(jurids,schoolids);
        Long unCheck = dtExamineMapper.queryExamineUnCheckByDistrict(jurids,schoolids);
        CheckTotalVo vo = new CheckTotalVo();
        vo.setExamineCheck(check);
        vo.setExamineUnCheck(unCheck);
        return vo;
    }
}
