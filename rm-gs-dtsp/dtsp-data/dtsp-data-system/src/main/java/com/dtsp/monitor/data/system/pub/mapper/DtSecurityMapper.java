package com.dtsp.monitor.data.system.pub.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dtsp.monitor.data.system.pub.domain.DtSecurity;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 安全员Mapper接口
 *
 * @author sh
 * @date 2024-06-24
 */
@Repository
public interface DtSecurityMapper extends BaseMapper<DtSecurity> {
    /**
     * 查询安全员
     *
     * @param id 安全员主键
     * @return 安全员
     */
    DtSecurity selectDtSecurityById(Long id);

    /**
     * 查询安全员列表
     *
     * @param dtSecurity 安全员
     * @return 安全员集合
     */
    List<DtSecurity> selectDtSecurityList(DtSecurity dtSecurity);

    /**
     * 新增安全员
     *
     * @param dtSecurity 安全员
     * @return 结果
     */
    int insertDtSecurity(DtSecurity dtSecurity);

    /**
     * 修改安全员
     *
     * @param dtSecurity 安全员
     * @return 结果
     */
    int updateDtSecurity(DtSecurity dtSecurity);

    /**
     * 删除安全员
     *
     * @param id 安全员主键
     * @return 结果
     */
    int deleteDtSecurityById(Integer id);

    /**
     * 批量删除安全员
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteDtSecurityByIds(String[] ids);

    DtSecurity queryByIdcard(@Param("idcard") String idcard);

    DtSecurity queryBySecunum(@Param("secunum") String secunum);



    /**
     * 查询今日审核
     *
     */
    Long querySecurityCheckByDistrict(List<Long> jurids, List<Long> schoolids);

    /**
     * 查询未审核
     *
     */
    Long querySecurityUnCheckByDistrict(List<Long> jurids, List<Long> schoolids);

}
