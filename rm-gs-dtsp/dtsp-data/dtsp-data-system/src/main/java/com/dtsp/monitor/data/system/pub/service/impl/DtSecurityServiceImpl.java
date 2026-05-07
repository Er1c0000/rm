package com.dtsp.monitor.data.system.pub.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.base.common.core.text.Convert;
import com.dtsp.monitor.base.common.utils.ShiroUtils;
import com.dtsp.monitor.data.system.pub.Vo.CheckTotalVo;
import com.dtsp.monitor.data.system.pub.domain.DtSecurity;
import com.dtsp.monitor.data.system.pub.mapper.DtJurisdictionMapper;
import com.dtsp.monitor.data.system.pub.mapper.DtSchoolMapper;
import com.dtsp.monitor.data.system.pub.mapper.DtSecurityMapper;
import com.dtsp.monitor.data.system.pub.service.IDtSecurityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * 安全员Service业务层处理
 *
 * @author sh
 * @date 2024-06-24
 */
@Service
public class DtSecurityServiceImpl extends ServiceImpl<DtSecurityMapper, DtSecurity> implements IDtSecurityService {
    @Autowired
    private DtSecurityMapper dtSecurityMapper;

    @Autowired
    private DtJurisdictionMapper dtJurisdictionMapper;
    @Autowired
    private DtSchoolMapper dtSchoolMapper;


    /**
     * 查询安全员
     *
     * @param id 安全员主键
     * @return 安全员
     */
    @Override
    public DtSecurity selectDtSecurityById(Long id) {
        return dtSecurityMapper.selectDtSecurityById(id);
    }

    /**
     * 查询安全员列表
     *
     * @param dtSecurity 安全员
     * @return 安全员
     */
    @Override
    public List<DtSecurity> selectDtSecurityList(DtSecurity dtSecurity) {
        return dtSecurityMapper.selectDtSecurityList(dtSecurity);
    }

    /**
     * 新增安全员
     *
     * @param dtSecurity 安全员
     * @return 结果
     */
    @Override
    public int insertDtSecurity(DtSecurity dtSecurity) {
        return dtSecurityMapper.insertDtSecurity(dtSecurity);
    }

    /**
     * 修改安全员
     *
     * @param dtSecurity 安全员
     * @return 结果
     */
    @Override
    public int updateDtSecurity(DtSecurity dtSecurity) {
        return dtSecurityMapper.updateDtSecurity(dtSecurity);
    }

    /**
     * 批量删除安全员
     *
     * @param ids 需要删除的安全员主键
     * @return 结果
     */
    @Override
    public int deleteDtSecurityByIds(String ids) {
        return dtSecurityMapper.deleteDtSecurityByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除安全员信息
     *
     * @param id 安全员主键
     * @return 结果
     */
    @Override
    public int deleteDtSecurityById(Integer id) {
        return dtSecurityMapper.deleteDtSecurityById(id);
    }

    @Override
    public DtSecurity queryByIdcard(String idcard) {
        return dtSecurityMapper.queryByIdcard(idcard);
    }

    @Override
    public DtSecurity queryBySecunum(String secunum) {
        return dtSecurityMapper.queryBySecunum(secunum);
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

        Long check = dtSecurityMapper.querySecurityCheckByDistrict(jurids,schoolids);
        Long unCheck = dtSecurityMapper.querySecurityUnCheckByDistrict(jurids,schoolids);
        CheckTotalVo vo = new CheckTotalVo();
        vo.setSecurityCheck(check);
        vo.setSecurityUnCheck(unCheck);
        return vo;
    }
}
