package com.dtsp.monitor.data.system.pub.service;

import java.util.List;

import com.dtsp.monitor.base.common.core.domain.Ztree;
import com.dtsp.monitor.data.system.pub.domain.DtJurisdiction;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 管辖机构，本手工维护Service接口
 * 
 * @author sh
 * @date 2024-07-29
 */
public interface IDtJurisdictionService extends IService<DtJurisdiction>
{
    /**
     * 查询管辖机构，本手工维护
     * 
     * @param jurid 管辖机构，本手工维护主键
     * @return 管辖机构，本手工维护
     */
    public DtJurisdiction selectDtJurisdictionByJurid(Long jurid);

    /**
     * 查询管辖机构，本手工维护列表
     * 
     * @param dtJurisdiction 管辖机构，本手工维护
     * @return 管辖机构，本手工维护集合
     */
    public List<DtJurisdiction> selectDtJurisdictionList(DtJurisdiction dtJurisdiction);

    /**
     * 新增管辖机构，本手工维护
     * 
     * @param dtJurisdiction 管辖机构，本手工维护
     * @return 结果
     */
    public int insertDtJurisdiction(DtJurisdiction dtJurisdiction);

    /**
     * 修改管辖机构，本手工维护
     * 
     * @param dtJurisdiction 管辖机构，本手工维护
     * @return 结果
     */
    public int updateDtJurisdiction(DtJurisdiction dtJurisdiction);

    /**
     * 批量删除管辖机构，本手工维护
     * 
     * @param jurids 需要删除的管辖机构，本手工维护主键集合
     * @return 结果
     */
    public int deleteDtJurisdictionByJurids(String jurids);

    /**
     * 删除管辖机构，本手工维护信息
     * 
     * @param jurid 管辖机构，本手工维护主键
     * @return 结果
     */
    public int deleteDtJurisdictionByJurid(Long jurid);

    /**
     * 查询管辖机构，本手工维护树列表
     * 
     * @return 所有管辖机构，本手工维护信息
     */
    public List<Ztree> selectDtJurisdictionTree();

    List<Long> selectChiledcodeList(Long jurid);

    List<Long> selectJuridsByUserid(Long userId);
}
