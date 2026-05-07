package top.rangming.dt.module.dt.service.examine;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import top.rangming.dt.module.dt.controller.admin.examine.vo.*;
import top.rangming.dt.module.dt.dal.dataobject.examine.ExamineDO;
import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.framework.common.pojo.PageParam;
import top.rangming.dt.framework.common.util.object.BeanUtils;

import top.rangming.dt.module.dt.dal.mysql.examine.ExamineMapper;

import static top.rangming.dt.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.dt.module.dt.enums.ErrorCodeConstants.*;

/**
 * 考核员信息 Service 实现类
 *
 * @author KB
 */
@Service
@Validated
public class ExamineServiceImpl implements ExamineService {

    @Resource
    private ExamineMapper examineMapper;

    @Override
    public Integer createExamine(ExamineSaveReqVO createReqVO) {
        // 插入
        ExamineDO examine = BeanUtils.toBean(createReqVO, ExamineDO.class);
        examineMapper.insert(examine);
        // 返回
        return examine.getId();
    }

    @Override
    public void updateExamine(ExamineSaveReqVO updateReqVO) {
        // 校验存在
        validateExamineExists(updateReqVO.getId());
        // 更新
        ExamineDO updateObj = BeanUtils.toBean(updateReqVO, ExamineDO.class);
        examineMapper.updateById(updateObj);
    }

    @Override
    public void deleteExamine(Integer id) {
        // 校验存在
        validateExamineExists(id);
        // 删除
        examineMapper.deleteById(id);
    }

    private void validateExamineExists(Integer id) {
        if (examineMapper.selectById(id) == null) {
            throw exception(EXAMINE_NOT_EXISTS);
        }
    }

    @Override
    public ExamineDO getExamine(Integer id) {
        return examineMapper.selectById(id);
    }

    @Override
    public PageResult<ExamineDO> getExaminePage(ExaminePageReqVO pageReqVO) {
        return examineMapper.selectPage(pageReqVO);
    }

}