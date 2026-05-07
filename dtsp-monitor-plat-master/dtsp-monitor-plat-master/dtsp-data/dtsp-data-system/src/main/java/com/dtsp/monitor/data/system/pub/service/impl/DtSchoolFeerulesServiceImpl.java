package com.dtsp.monitor.data.system.pub.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.base.common.core.text.Convert;
import com.dtsp.monitor.data.system.pub.domain.DtSchoolFeerules;
import com.dtsp.monitor.data.system.pub.mapper.DtSchoolFeerulesMapper;
import com.dtsp.monitor.data.system.pub.service.IDtSchoolFeerulesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 驾校培训收费标准Service接口
 *
 * @author sh
 * @date 2024-07-09
 */
@Service
public class DtSchoolFeerulesServiceImpl extends ServiceImpl<DtSchoolFeerulesMapper, DtSchoolFeerules> implements IDtSchoolFeerulesService {
    @Autowired
    private DtSchoolFeerulesMapper dtSchoolFeerulesMapper;

    /**
     * 查询驾校培训收费标准
     *
     * @param id 驾校培训收费标准主键
     * @return 驾校培训收费标准
     */
    @Override
    public DtSchoolFeerules selectDtSchoolFeerulesById(Long id) {
        return dtSchoolFeerulesMapper.selectDtSchoolFeerulesById(id);
    }

    /**
     * 查询驾校培训收费标准列表
     *
     * @param dtSchoolFeerules 驾校培训收费标准
     * @return 驾校培训收费标准
     */
    @Override
    public List<DtSchoolFeerules> selectDtSchoolFeerulesList(DtSchoolFeerules dtSchoolFeerules) {
        return dtSchoolFeerulesMapper.selectDtSchoolFeerulesList(dtSchoolFeerules);
    }

    /**
     * 新增驾校培训收费标准
     *
     * @param dtSchoolFeerules 驾校培训收费标准
     * @return 结果
     */
    @Override
    public int insertDtSchoolFeerules(DtSchoolFeerules dtSchoolFeerules) {
        return dtSchoolFeerulesMapper.insertDtSchoolFeerules(dtSchoolFeerules);
    }

    /**
     * 修改驾校培训收费标准
     *
     * @param dtSchoolFeerules 驾校培训收费标准
     * @return 结果
     */
    @Override
    public int updateDtSchoolFeerules(DtSchoolFeerules dtSchoolFeerules) {
        return dtSchoolFeerulesMapper.updateDtSchoolFeerules(dtSchoolFeerules);
    }

    /**
     * 批量删除驾校培训收费标准
     *
     * @param ids 需要删除的驾校培训收费标准主键
     * @return 结果
     */
    @Override
    public int deleteDtSchoolFeerulesByIds(String ids) {
        return dtSchoolFeerulesMapper.deleteDtSchoolFeerulesByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除驾校培训收费标准信息
     *
     * @param id 驾校培训收费标准主键
     * @return 结果
     */
    @Override
    public int deleteDtSchoolFeerulesById(Long id) {
        return dtSchoolFeerulesMapper.deleteDtSchoolFeerulesById(id);
    }

    @Override
    public DtSchoolFeerules queryBySeq(String inscode, String seq) {
        return dtSchoolFeerulesMapper.queryBySeq(inscode, seq);
    }
}
