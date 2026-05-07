package com.dtsp.monitor.data.system.pub.service.impl;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;

import com.alibaba.fastjson.JSONObject;
import com.dtsp.monitor.base.common.utils.ShiroUtils;
import com.dtsp.monitor.data.system.pub.Vo.Rnum;
import com.dtsp.monitor.data.system.pub.Vo.student.DtTeachSubjectQuery;
import com.dtsp.monitor.data.system.pub.Vo.student.DtTeachSubjectResponse;
import com.dtsp.monitor.data.system.pub.domain.DtTeachRecorddtl;
import com.dtsp.monitor.data.system.pub.domain.DtTeachSubjectReexam;
import com.dtsp.monitor.data.system.pub.enums.CheckStatus;
import com.dtsp.monitor.data.system.pub.mapper.DtTeachRecorddtlMapper;
import com.dtsp.monitor.data.system.pub.mapper.DtTeachSubjectReexamMapper;
import org.apache.commons.collections.CollectionUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.base.common.core.text.Convert;
import com.dtsp.monitor.data.system.pub.domain.DtTeachSubject;
import com.dtsp.monitor.data.system.pub.mapper.DtTeachSubjectMapper;
import com.dtsp.monitor.data.system.pub.service.IDtTeachSubjectService;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

@Service
public class DtTeachSubjectServiceImpl extends ServiceImpl<DtTeachSubjectMapper, DtTeachSubject> implements IDtTeachSubjectService {
    private static final Logger logger = LoggerFactory.getLogger(DtTeachSubjectServiceImpl.class);
    @Autowired
    private DtTeachSubjectMapper dtTeachSubjectMapper;
    @Autowired
    private DtTeachSubjectReexamMapper dtTeachSubjectReexamMapper;
    @Autowired
    private DtTeachRecorddtlMapper dtTeachRecorddtlMapper;

    /**
     * 查询学员阶段培训
     *
     * @param id 学员阶段培训主键
     * @return 学员阶段培训
     */
    @Override
    public DtTeachSubject selectDtTeachSubjectById(Long id) {
        return dtTeachSubjectMapper.selectDtTeachSubjectById(id);
    }

    /**
     * 查询学员阶段培训列表
     *
     * @param dtTeachSubject 学员阶段培训
     * @return 学员阶段培训
     */
    @Override
    public List<DtTeachSubject> selectDtTeachSubjectList(DtTeachSubject dtTeachSubject) {
        return dtTeachSubjectMapper.selectDtTeachSubjectList(dtTeachSubject);
    }

    /**
     * 新增学员阶段培训
     *
     * @param dtTeachSubject 学员阶段培训
     * @return 结果
     */
    @Override
    public int insertDtTeachSubject(DtTeachSubject dtTeachSubject) {
        return dtTeachSubjectMapper.insertDtTeachSubject(dtTeachSubject);
    }

    /**
     * 修改学员阶段培训
     *
     * @param dtTeachSubject 学员阶段培训
     * @return 结果
     */
    @Override
    public int updateDtTeachSubject(DtTeachSubject dtTeachSubject) {
        return dtTeachSubjectMapper.updateDtTeachSubject(dtTeachSubject);
    }

    /**
     * 批量删除学员阶段培训
     *
     * @param ids 需要删除的学员阶段培训主键
     * @return 结果
     */
    @Override
    public int deleteDtTeachSubjectByIds(String ids) {
        return dtTeachSubjectMapper.deleteDtTeachSubjectByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除学员阶段培训信息
     *
     * @param id 学员阶段培训主键
     * @return 结果
     */
    @Override
    public int deleteDtTeachSubjectById(Long id) {
        return dtTeachSubjectMapper.deleteDtTeachSubjectById(id);
    }

    @Override
    @Transactional
    public int changeCheckStatus(String ids, Integer checkStatus, String reason) {

        DtTeachSubject dtTeachSubject = new DtTeachSubject();
        dtTeachSubject.setIds(Convert.toStrArray(ids));
        List<DtTeachSubject> subjects = dtTeachSubjectMapper.selectNeedCheckList(dtTeachSubject);
        if (subjects.isEmpty()) {
            return 0;
        }
        for (DtTeachSubject subject : subjects) {
            DtTeachSubjectReexam dtTeachSubjectReexam = new DtTeachSubjectReexam();
            dtTeachSubjectReexam.setUnionId(subject.getId());
            dtTeachSubjectReexam.setCheckFlag(String.valueOf(checkStatus));
            dtTeachSubjectReexam.setReason(reason);
            dtTeachSubjectReexam.setUserName(ShiroUtils.getSysUser().getUserName());
            dtTeachSubjectReexamMapper.insertDtTeachSubjectReexam(dtTeachSubjectReexam);
        }

        return dtTeachSubjectMapper.changeCheckStatus(Convert.toStrArray(ids), checkStatus, ShiroUtils.getSysUser().getUserName());
    }

    @Override
    public List<DtTeachSubjectResponse> selectTeachSubjectList(DtTeachSubjectQuery dtTeachSubject) {
        return dtTeachSubjectMapper.selectTeachSubjectList(dtTeachSubject);
    }

    @Override
    public void executeTeachSubject(DtTeachSubject subject) {
        //查询所有的
        logger.info("阶段培训记录初审：subject={}", JSONObject.toJSONString(subject));
        try {
            String recArrayStr = subject.getRecArray();
            recArrayStr = recArrayStr.replaceAll("(\\u00a0+| )", "");
            List<Rnum> rnumList = JSONObject.parseArray(recArrayStr, Rnum.class);
            if (CollectionUtils.isNotEmpty(rnumList)) {
                List<String> rnums = rnumList.stream().map(Rnum::getRnum).collect(Collectors.toList());
                List<DtTeachRecorddtl> dtlList = dtTeachRecorddtlMapper.queryTeachRecorddtlList(subject.getStunum(), rnums);
                if (CollectionUtils.isNotEmpty(dtlList)) {
                    //计算该阶段的有效时长和公里数
                    AtomicReference<Long> examValidtime = new AtomicReference<>(0L);
                    BigDecimal mileage = new BigDecimal("0");
                    Set<String> reasonid = new HashSet<>();
                    dtlList.forEach(dtl -> {
                        examValidtime.set(examValidtime.get() + dtl.getExamValidtime());
                        mileage.multiply(new BigDecimal(dtl.getValidMileage()));
                        reasonid.add(dtl.getReasonid());
                    });
                    //先默认
                    subject.setCheckStatus(CheckStatus.CHECKED.getCode());
                    subject.setValidTime(examValidtime.get().toString());
                    subject.setValidMileage(mileage.toString());
                    dtTeachSubjectMapper.updateDtTeachSubject(subject);
                }
            }
        } catch (Exception e) {


        }


    }

    @Override
    public DtTeachSubject queryTeachSubject(String stunum, Integer subject) {
        return dtTeachSubjectMapper.queryTeachSubject(stunum, subject);
    }

    public static void main(String[] args) {
        String recArrayStr = "[{\"rnum\":\"8000\"},{\"rnum\":\"8001\"}]";
        recArrayStr = recArrayStr.replaceAll("(\\u00a0+| )", "");
        List<Rnum> rnums = JSONObject.parseArray(recArrayStr, Rnum.class);

        System.out.println(JSONObject.toJSONString(rnums));
    }

}
