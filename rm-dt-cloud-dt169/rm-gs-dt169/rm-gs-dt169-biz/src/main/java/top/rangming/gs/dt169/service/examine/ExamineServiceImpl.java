package top.rangming.gs.dt169.service.examine;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;

import top.rangming.gs.dt169.controller.admin.examine.vo.ExaminePageReqVO;
import top.rangming.gs.dt169.controller.admin.examine.vo.ExamineSaveReqVO;
import top.rangming.gs.dt169.dal.dataobject.examine.ExamineDO;
import top.rangming.gs.framework.common.pojo.PageResult;
import top.rangming.gs.framework.common.util.object.BeanUtils;

import top.rangming.gs.dt169.dal.mysql.examine.ExamineMapper;

import static top.rangming.gs.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.gs.dt169.enums.ErrorCodeConstants.*;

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
        if(examineMapper.deleteById(id)>0){
            examineMapper.updateDeletedTime(id, LocalDateTime.now());
        };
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