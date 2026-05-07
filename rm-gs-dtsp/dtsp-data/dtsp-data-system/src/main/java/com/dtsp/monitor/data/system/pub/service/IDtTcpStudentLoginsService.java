package com.dtsp.monitor.data.system.pub.service;

import java.util.List;
import com.dtsp.monitor.data.system.pub.domain.DtTcpStudentLogins;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * tcp学员登录数据Service接口
 * 
 * @author sh
 * @date 2024-07-13
 */
public interface IDtTcpStudentLoginsService extends IService<DtTcpStudentLogins>
{
    /**
     * 查询tcp学员登录数据
     * 
     * @param id tcp学员登录数据主键
     * @return tcp学员登录数据
     */
    public DtTcpStudentLogins selectDtTcpStudentLoginsById(Long id);

    /**
     * 查询tcp学员登录数据列表
     * 
     * @param dtTcpStudentLogins tcp学员登录数据
     * @return tcp学员登录数据集合
     */
    public List<DtTcpStudentLogins> selectDtTcpStudentLoginsList(DtTcpStudentLogins dtTcpStudentLogins);

    /**
     * 新增tcp学员登录数据
     * 
     * @param dtTcpStudentLogins tcp学员登录数据
     * @return 结果
     */
    public int insertDtTcpStudentLogins(DtTcpStudentLogins dtTcpStudentLogins);

    /**
     * 修改tcp学员登录数据
     * 
     * @param dtTcpStudentLogins tcp学员登录数据
     * @return 结果
     */
    public int updateDtTcpStudentLogins(DtTcpStudentLogins dtTcpStudentLogins);

    /**
     * 批量删除tcp学员登录数据
     * 
     * @param ids 需要删除的tcp学员登录数据主键集合
     * @return 结果
     */
    public int deleteDtTcpStudentLoginsByIds(String ids);

    /**
     * 删除tcp学员登录数据信息
     * 
     * @param id tcp学员登录数据主键
     * @return 结果
     */
    public int deleteDtTcpStudentLoginsById(Long id);
}
