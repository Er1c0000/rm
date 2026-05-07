package com.dtsp.monitor.data.system.pub.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.data.system.pub.mapper.DtTcpStudentLoginsMapper;
import com.dtsp.monitor.data.system.pub.domain.DtTcpStudentLogins;
import com.dtsp.monitor.data.system.pub.service.IDtTcpStudentLoginsService;
import com.dtsp.monitor.base.common.core.text.Convert;

/**
 * tcp学员登录数据Service业务层处理
 * 
 * @author sh
 * @date 2024-07-13
 */
@Service
public class DtTcpStudentLoginsServiceImpl extends ServiceImpl<DtTcpStudentLoginsMapper, DtTcpStudentLogins> implements IDtTcpStudentLoginsService
{
    @Autowired
    private DtTcpStudentLoginsMapper dtTcpStudentLoginsMapper;

    /**
     * 查询tcp学员登录数据
     * 
     * @param id tcp学员登录数据主键
     * @return tcp学员登录数据
     */
    @Override
    public DtTcpStudentLogins selectDtTcpStudentLoginsById(Long id)
    {
        return dtTcpStudentLoginsMapper.selectDtTcpStudentLoginsById(id);
    }

    /**
     * 查询tcp学员登录数据列表
     * 
     * @param dtTcpStudentLogins tcp学员登录数据
     * @return tcp学员登录数据
     */
    @Override
    public List<DtTcpStudentLogins> selectDtTcpStudentLoginsList(DtTcpStudentLogins dtTcpStudentLogins)
    {
        return dtTcpStudentLoginsMapper.selectDtTcpStudentLoginsList(dtTcpStudentLogins);
    }

    /**
     * 新增tcp学员登录数据
     * 
     * @param dtTcpStudentLogins tcp学员登录数据
     * @return 结果
     */
    @Override
    public int insertDtTcpStudentLogins(DtTcpStudentLogins dtTcpStudentLogins)
    {
        //dtTcpStudentLogins.setCreateTime(DateUtils.getNowDate());
        return dtTcpStudentLoginsMapper.insertDtTcpStudentLogins(dtTcpStudentLogins);
    }

    /**
     * 修改tcp学员登录数据
     * 
     * @param dtTcpStudentLogins tcp学员登录数据
     * @return 结果
     */
    @Override
    public int updateDtTcpStudentLogins(DtTcpStudentLogins dtTcpStudentLogins)
    {
        //dtTcpStudentLogins.setUpdateTime(DateUtils.getNowDate());
        return dtTcpStudentLoginsMapper.updateDtTcpStudentLogins(dtTcpStudentLogins);
    }

    /**
     * 批量删除tcp学员登录数据
     * 
     * @param ids 需要删除的tcp学员登录数据主键
     * @return 结果
     */
    @Override
    public int deleteDtTcpStudentLoginsByIds(String ids)
    {
        return dtTcpStudentLoginsMapper.deleteDtTcpStudentLoginsByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除tcp学员登录数据信息
     * 
     * @param id tcp学员登录数据主键
     * @return 结果
     */
    @Override
    public int deleteDtTcpStudentLoginsById(Long id)
    {
        return dtTcpStudentLoginsMapper.deleteDtTcpStudentLoginsById(id);
    }
}
