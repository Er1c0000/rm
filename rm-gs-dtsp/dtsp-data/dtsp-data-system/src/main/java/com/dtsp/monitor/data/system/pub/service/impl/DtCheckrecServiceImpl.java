package com.dtsp.monitor.data.system.pub.service.impl;

import java.util.List;

import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.data.system.pub.domain.DtStudent;
import com.dtsp.monitor.data.system.pub.mapper.DtStudentMapper;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.data.system.pub.mapper.DtCheckrecMapper;
import com.dtsp.monitor.data.system.pub.domain.DtCheckrec;
import com.dtsp.monitor.data.system.pub.service.IDtCheckrecService;
import com.dtsp.monitor.base.common.core.text.Convert;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

/**
 * 业务申请流水Service业务层处理
 * 
 * @author sh
 * @date 2024-09-18
 */
@Service
public class DtCheckrecServiceImpl extends ServiceImpl<DtCheckrecMapper, DtCheckrec> implements IDtCheckrecService
{
    @Autowired
    private DtCheckrecMapper dtCheckrecMapper;
    @Resource
    private DtStudentMapper dtStudentMapper;
    /**
     * 查询业务申请流水
     * 
     * @param applyId 业务申请流水主键
     * @return 业务申请流水
     */
    @Override
    public DtCheckrec selectDtCheckrecByApplyId(Long applyId)
    {
        return dtCheckrecMapper.selectDtCheckrecByApplyId(applyId);
    }

    /**
     * 查询业务申请流水列表
     * 
     * @param dtCheckrec 业务申请流水
     * @return 业务申请流水
     */
    @Override
    public List<DtCheckrec> selectDtCheckrecList(DtCheckrec dtCheckrec)
    {
        List<DtCheckrec> list = dtCheckrecMapper.selectDtCheckrecList(dtCheckrec);
        if (CollectionUtils.isNotEmpty(list)) {
            //转换时间格式
            list.forEach(st -> {
                        int length = st.getIdcard().length();
                        String temp1 = st.getIdcard().substring(0, 6);
                        String temp2 = "********";
                        String temp3 = st.getIdcard().substring(length - 3, length);
                        st.setIdcard(temp1 + temp2 + temp3);
                    }
            );
        }
        return list;
    }

    /**
     * 新增业务申请流水
     * 
     * @param dtCheckrec 业务申请流水
     * @return 结果
     */
    @Override
    public int insertDtCheckrec(DtCheckrec dtCheckrec)
    {
        return dtCheckrecMapper.insertDtCheckrec(dtCheckrec);
    }

    /**
     * 修改业务申请流水
     * 
     * @param dtCheckrec 业务申请流水
     * @return 结果
     */
    @Override
    public int updateDtCheckrec(DtCheckrec dtCheckrec)
    {
        return dtCheckrecMapper.updateDtCheckrec(dtCheckrec);
    }

    /**
     * 批量删除业务申请流水
     * 
     * @param applyIds 需要删除的业务申请流水主键
     * @return 结果
     */
    @Override
    public int deleteDtCheckrecByApplyIds(String applyIds)
    {
        return dtCheckrecMapper.deleteDtCheckrecByApplyIds(Convert.toStrArray(applyIds));
    }

    /**
     * 删除业务申请流水信息
     * 
     * @param applyId 业务申请流水主键
     * @return 结果
     */
    @Override
    public int deleteDtCheckrecByApplyId(Long applyId)
    {
        return dtCheckrecMapper.deleteDtCheckrecByApplyId(applyId);
    }

    @Override
    public DtCheckrec selectShCheckrecByBusiId(String applyid) {
        return dtCheckrecMapper.selectShCheckrecByBusiId(applyid);
    }

    @Override
    @Transactional
    public AjaxResult addfileSave(DtCheckrec shCheckrec) {
        DtStudent student = dtStudentMapper.selectDtStudentById(Integer.valueOf(shCheckrec.getBusiId()));
        if(null == student){
            return AjaxResult.error("学员信息不存在！");
        }

        if(student.getStatus() != 1){
            if(shCheckrec.getTranstype() == 4L){//4-退学申请 5-转学申请
                return AjaxResult.error("学员当前状态不能申请退学！");
            }
            if(shCheckrec.getTranstype() == 5L){//4-退学申请 5-转学申请
                return AjaxResult.error("学员当前状态不能申请转学！");
            }
        }/*else{
            if(shCheckrec.getTranstype() == 4L){//4-退学申请 5-转学申请
                student.setStatus(2);
            }
            if(shCheckrec.getTranstype() == 5L){//4-退学申请 5-转学申请
                student.setStatus(3);
            }
            dtStudentMapper.updateDtStudent(student);
        }*/

        int num = dtCheckrecMapper.insertDtCheckrec(shCheckrec);
        return num>0?AjaxResult.success("申请成功"):AjaxResult.error("申请失败");
    }

    @Override
    @Transactional
    public AjaxResult checkedit(DtCheckrec dtCheckrec) {
        DtCheckrec checkrec = dtCheckrecMapper.selectDtCheckrecByApplyId(dtCheckrec.getApplyId());
        if(null==checkrec){
            return AjaxResult.error("记录不存在！");
        }
        if(checkrec.getStatus()!=1){
            return AjaxResult.error("记录已审核！");
        }
        String id = checkrec.getBusiId();
        if(dtCheckrec.getStatus()==2L) {//审核通过
            DtStudent student = new DtStudent();
            if(checkrec.getTranstype() == 4L){//4-退学申请 5-转学申请
                student.setStatus(2);
            }
            if(checkrec.getTranstype() == 5L){//4-退学申请 5-转学申请
                student.setStatus(3);
            }
            student.setId(Integer.valueOf(id));
            dtStudentMapper.updateDtStudent(student);
        }

        int num = dtCheckrecMapper.updateDtCheckrec(dtCheckrec);
        return num>0?AjaxResult.success("审核完成"):AjaxResult.error("审核不通过");
    }
}
