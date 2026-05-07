package com.dtsp.monitor.data.system.pub.service;

import java.util.List;

import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.data.system.pub.domain.DtCheckrec;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 业务申请流水Service接口
 * 
 * @author sh
 * @date 2024-09-18
 */
public interface IDtCheckrecService extends IService<DtCheckrec>
{
    /**
     * 查询业务申请流水
     * 
     * @param applyId 业务申请流水主键
     * @return 业务申请流水
     */
    public DtCheckrec selectDtCheckrecByApplyId(Long applyId);

    /**
     * 查询业务申请流水列表
     * 
     * @param dtCheckrec 业务申请流水
     * @return 业务申请流水集合
     */
    public List<DtCheckrec> selectDtCheckrecList(DtCheckrec dtCheckrec);

    /**
     * 新增业务申请流水
     * 
     * @param dtCheckrec 业务申请流水
     * @return 结果
     */
    public int insertDtCheckrec(DtCheckrec dtCheckrec);

    /**
     * 修改业务申请流水
     * 
     * @param dtCheckrec 业务申请流水
     * @return 结果
     */
    public int updateDtCheckrec(DtCheckrec dtCheckrec);

    /**
     * 批量删除业务申请流水
     * 
     * @param applyIds 需要删除的业务申请流水主键集合
     * @return 结果
     */
    public int deleteDtCheckrecByApplyIds(String applyIds);

    /**
     * 删除业务申请流水信息
     * 
     * @param applyId 业务申请流水主键
     * @return 结果
     */
    public int deleteDtCheckrecByApplyId(Long applyId);

    DtCheckrec selectShCheckrecByBusiId(String applyid);

    AjaxResult addfileSave(DtCheckrec shCheckrec);

    AjaxResult checkedit(DtCheckrec dtCheckrec);
}
