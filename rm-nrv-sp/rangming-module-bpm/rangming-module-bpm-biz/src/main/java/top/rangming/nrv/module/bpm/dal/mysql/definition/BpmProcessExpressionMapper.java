package top.rangming.nrv.module.bpm.dal.mysql.definition;

import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.module.bpm.controller.admin.definition.vo.expression.BpmProcessExpressionPageReqVO;
import top.rangming.nrv.module.bpm.dal.dataobject.definition.BpmProcessExpressionDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * BPM 流程表达式 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface BpmProcessExpressionMapper extends BaseMapperX<BpmProcessExpressionDO> {

    default PageResult<BpmProcessExpressionDO> selectPage(BpmProcessExpressionPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<BpmProcessExpressionDO>()
                .likeIfPresent(BpmProcessExpressionDO::getName, reqVO.getName())
                .eqIfPresent(BpmProcessExpressionDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(BpmProcessExpressionDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(BpmProcessExpressionDO::getId));
    }

}