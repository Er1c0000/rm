package com.dtsp.monitor.data.system.pub.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dtsp.monitor.data.system.pub.Vo.student.DtStudentContractQuery;
import com.dtsp.monitor.data.system.pub.Vo.student.DtStudentContractResponse;
import com.dtsp.monitor.data.system.pub.domain.DtStudentContract;

import java.util.List;

/**
 * 学员合同信息Mapper接口
 * 
 * @author sh
 * @date 2024-09-17
 */
public interface DtStudentContractMapper extends BaseMapper<DtStudentContract>
{
    /**
     * 查询学员合同信息
     * 
     * @param id 学员合同信息主键
     * @return 学员合同信息
     */
    public DtStudentContract selectDtStudentContractById(Long id);

    /**
     * 查询学员合同信息列表
     * 
     * @param dtStudentContract 学员合同信息
     * @return 学员合同信息集合
     */
    public List<DtStudentContractResponse> selectDtStudentContractList(DtStudentContractQuery dtStudentContract);

    /**
     * 新增学员合同信息
     * 
     * @param dtStudentContract 学员合同信息
     * @return 结果
     */
    public int insertDtStudentContract(DtStudentContract dtStudentContract);

    /**
     * 修改学员合同信息
     * 
     * @param dtStudentContract 学员合同信息
     * @return 结果
     */
    public int updateDtStudentContract(DtStudentContract dtStudentContract);

    /**
     * 删除学员合同信息
     * 
     * @param id 学员合同信息主键
     * @return 结果
     */
    public int deleteDtStudentContractById(Long id);

    /**
     * 批量删除学员合同信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDtStudentContractByIds(String[] ids);
}
