package com.dtsp.monitor.data.system.pub.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.base.common.core.text.Convert;
import com.dtsp.monitor.data.system.pub.Vo.student.DtStudentContractQuery;
import com.dtsp.monitor.data.system.pub.Vo.student.DtStudentContractResponse;
import com.dtsp.monitor.data.system.pub.domain.DtStudentContract;
import com.dtsp.monitor.data.system.pub.mapper.DtStudentContractMapper;
import com.dtsp.monitor.data.system.pub.service.IDtStudentContractService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 学员合同信息Service业务层处理
 * 
 * @author sh
 * @date 2024-09-17
 */
@Service
public class DtStudentContractServiceImpl extends ServiceImpl<DtStudentContractMapper, DtStudentContract> implements IDtStudentContractService
{
    @Autowired
    private DtStudentContractMapper dtStudentContractMapper;

    /**
     * 查询学员合同信息
     * 
     * @param id 学员合同信息主键
     * @return 学员合同信息
     */
    @Override
    public DtStudentContract selectDtStudentContractById(Long id)
    {
        return dtStudentContractMapper.selectDtStudentContractById(id);
    }

    /**
     * 查询学员合同信息列表
     * 
     * @param dtStudentContract 学员合同信息
     * @return 学员合同信息
     */
    @Override
    public List<DtStudentContractResponse> selectDtStudentContractList(DtStudentContractQuery dtStudentContract)
    {
        return dtStudentContractMapper.selectDtStudentContractList(dtStudentContract);
    }

    /**
     * 新增学员合同信息
     * 
     * @param dtStudentContract 学员合同信息
     * @return 结果
     */
    @Override
    public int insertDtStudentContract(DtStudentContract dtStudentContract)
    {
        dtStudentContract.setCreateTime(LocalDateTime.now());
        return dtStudentContractMapper.insertDtStudentContract(dtStudentContract);
    }

    /**
     * 修改学员合同信息
     * 
     * @param dtStudentContract 学员合同信息
     * @return 结果
     */
    @Override
    public int updateDtStudentContract(DtStudentContract dtStudentContract)
    {
        dtStudentContract.setUpdateTime(LocalDateTime.now());
        return dtStudentContractMapper.updateDtStudentContract(dtStudentContract);
    }

    /**
     * 批量删除学员合同信息
     * 
     * @param ids 需要删除的学员合同信息主键
     * @return 结果
     */
    @Override
    public int deleteDtStudentContractByIds(String ids)
    {
        return dtStudentContractMapper.deleteDtStudentContractByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除学员合同信息信息
     * 
     * @param id 学员合同信息主键
     * @return 结果
     */
    @Override
    public int deleteDtStudentContractById(Long id)
    {
        return dtStudentContractMapper.deleteDtStudentContractById(id);
    }
}
