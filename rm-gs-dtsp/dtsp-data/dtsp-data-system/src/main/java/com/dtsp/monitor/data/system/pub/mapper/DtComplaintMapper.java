package com.dtsp.monitor.data.system.pub.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dtsp.monitor.data.system.pub.domain.DtBlacklist;
import com.dtsp.monitor.data.system.pub.domain.DtComplaint;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
/**
<<<<<<< HEAD
* @author LCP
* @description 针对表【dt_complaint(投诉信息表)】的数据库操作Mapper
* @createDate 2024-07-18 14:15:56
* @Entity generator.domain.DtComplaint
*/
@Repository
public interface DtComplaintMapper extends BaseMapper<DtComplaint>
{
    /**
     * 查询投诉信息
     *
     * @param id 投诉信息主键
     * @return 投诉信息
     */
    public DtComplaint selectDtComplaintById(Long id);

    /**
     * 查询投诉信息列表
     *
     * @param dtComplaint 投诉信息
     * @return 投诉信息集合
     */
    public List<DtComplaint> selectDtComplaintList(DtComplaint dtComplaint);

    /**
     * 新增投诉信息
     *
     * @param dtComplaint 投诉信息
     * @return 结果
     */
    public int insertDtComplaint(DtComplaint dtComplaint);

    /**
     * 修改投诉信息
     *
     * @param dtComplaint 投诉信息
     * @return 结果
     */
    public int updateDtComplaint(DtComplaint dtComplaint);

    /**
     * 删除投诉信息
     *
     * @param id 投诉信息主键
     * @return 结果
     */
    public int deleteDtComplaintById(Long id);
    /**
     * 批量删除投诉信息
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDtComplaintByIds(String[] ids);


    /**
     * @Author liuchuanping
     * @Description //TODO 查询所有投诉信息列表
     * @Date 2024/07/18 14:54
     * @Param * @param null
     * @return * @return {@link List<DtBlacklist> }
     **/
    public List<DtComplaint> selectComplainList(DtComplaint dtComplaint);

    public DtComplaint selectComplatinById(Long id);

    List<DtComplaint> complaintquery(@Param("inscode")String inscode, @Param("startDate")String startDate, @Param("endDate")String endDate);

}
