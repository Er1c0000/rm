package com.dtsp.monitor.data.system.pub.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dtsp.monitor.base.common.core.domain.Ztree;
import com.dtsp.monitor.data.system.pub.Vo.CheckTotalVo;
import com.dtsp.monitor.data.system.pub.Vo.RealCntVo;
import com.dtsp.monitor.data.system.pub.Vo.RealDataVo;
import com.dtsp.monitor.data.system.pub.Vo.student.DtSchoolStatusTotalVo;
import com.dtsp.monitor.data.system.pub.Vo.student.DtSchoolStuTotalVo;
import com.dtsp.monitor.data.system.pub.domain.DtSchool;

import java.util.List;

/**
 * @Author tzy
 * @Date: 2024-6-23
 * @Description:
 */
public interface IDtSchoolService extends IService<DtSchool> {

    DtSchool queryBySchoolName(String schoolname);

    DtSchool queryByInscode(String inscode);

    /**
     * 查询培训机构
     *
     * @param id 培训机构，即驾校主键
     * @return 培训机构，即驾校
     */
    DtSchool selectDtSchoolById(Long id);

    /**
     * 查询培训机构，即驾校列表
     *
     * @param dtSchool 培训机构，即驾校
     * @return 培训机构，即驾校集合
     */
    List<DtSchool> selectDtSchoolList(DtSchool dtSchool);

    /**
     * 查询培训机构，即驾校列表
     *
     * @param dtSchool 培训机构，即驾校
     * @return 培训机构，即驾校集合
     */
    List<DtSchoolStuTotalVo> selectDtSchoolStuList(DtSchool dtSchool);

    /**
     * 查询培训机构，即驾校列表
     *
     * @return 培训机构，即驾校集合
     */
    List<DtSchoolStatusTotalVo> selectDtSchoolStatusList(DtSchool dtSchool);


    /**
     * 新增培训机构，即驾校
     *
     * @param dtSchool 培训机构，即驾校
     * @return 结果
     */
    int insertDtSchool(DtSchool dtSchool);

    /**
     * 修改培训机构，即驾校
     *
     * @param dtSchool 培训机构，即驾校
     * @return 结果
     */
    int updateDtSchool(DtSchool dtSchool);

    /**
     * 批量删除培训机构，即驾校
     *
     * @param ids 需要删除的培训机构，即驾校主键集合
     * @return 结果
     */
    int deleteDtSchoolByIds(String ids);

    /**
     * 删除培训机构，即驾校信息
     *
     * @param id 培训机构，即驾校主键
     * @return 结果
     */
    int deleteDtSchoolById(Long id);

    int changeStatus(String ids, Integer status);

    /**
     * 首页实时数据统计
     * @return 结果
     */
    RealDataVo countRealData();

    List<Long> selectSchoolidsByUserid(Long userId);

    List<Ztree> userSchoolTreeData(DtSchool school);

    /**
     * 统计区域培训机构数量
     *
     * @return 结果
     */
    List<RealCntVo> calSchoolCntByDistrict();

    List<DtSchool> queryBySchoolname(String schoolname);

    List<Ztree> selectDistrictTree();


    /**
     * 统计待审核/今日审核数据
     *
     * @return 结果
     */
    CheckTotalVo checkTotalByDistrict();
}
