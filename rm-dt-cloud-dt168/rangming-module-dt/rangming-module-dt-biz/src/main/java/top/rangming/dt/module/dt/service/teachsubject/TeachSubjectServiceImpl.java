package top.rangming.dt.module.dt.service.teachsubject;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import top.rangming.dt.module.dt.controller.admin.teachsubject.vo.*;
import top.rangming.dt.module.dt.dal.dataobject.teachsubject.TeachSubjectDO;
import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.framework.common.pojo.PageParam;
import top.rangming.dt.framework.common.util.object.BeanUtils;

import top.rangming.dt.module.dt.dal.mysql.teachsubject.TeachSubjectMapper;

import static top.rangming.dt.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.dt.module.dt.enums.ErrorCodeConstants.*;

/**
 * 学员阶段培训 Service 实现类
 *
 * @author 廖渝阳
 */
@Service
@Validated
public class TeachSubjectServiceImpl implements TeachSubjectService {

    @Resource
    private TeachSubjectMapper teachSubjectMapper;

    @Override
    public Integer createTeachSubject(TeachSubjectSaveReqVO createReqVO) {
        // 插入
        TeachSubjectDO teachSubject = BeanUtils.toBean(createReqVO, TeachSubjectDO.class);
        teachSubjectMapper.insert(teachSubject);
        // 返回
        return teachSubject.getId();
    }

    @Override
    public void updateTeachSubject(TeachSubjectSaveReqVO updateReqVO) {
        // 校验存在
        validateTeachSubjectExists(updateReqVO.getId());
        // 更新
        TeachSubjectDO updateObj = BeanUtils.toBean(updateReqVO, TeachSubjectDO.class);
        teachSubjectMapper.updateById(updateObj);
    }

    @Override
    public void deleteTeachSubject(Integer id) {
        // 校验存在
        validateTeachSubjectExists(id);
        // 删除
        teachSubjectMapper.deleteById(id);
    }

    private void validateTeachSubjectExists(Integer id) {
        if (teachSubjectMapper.selectById(id) == null) {
            throw exception(TEACH_SUBJECT_NOT_EXISTS);
        }
    }

    @Override
    public TeachSubjectDO getTeachSubject(Integer id) {
        return teachSubjectMapper.selectById(id);
    }

    @Override
    public PageResult<TeachSubjectDO> getTeachSubjectPage(TeachSubjectPageReqVO pageReqVO) {
        return teachSubjectMapper.selectPage(pageReqVO);
    }

}