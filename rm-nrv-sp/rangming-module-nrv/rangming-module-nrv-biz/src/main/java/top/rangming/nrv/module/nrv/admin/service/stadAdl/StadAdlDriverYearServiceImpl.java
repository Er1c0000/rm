package top.rangming.nrv.module.nrv.admin.service.stadAdl;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadAdl.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadAdl.StadAdlDriverYearDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;
import top.rangming.nrv.framework.common.util.object.BeanUtils;

import top.rangming.nrv.module.nrv.admin.dal.mysql.stadAdl.StadAdlDriverYearMapper;

import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.*;

/**
 * 行政审批驾驶员年龄汇总 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class StadAdlDriverYearServiceImpl implements StadAdlDriverYearService {

    @Resource
    private StadAdlDriverYearMapper stadAdlDriverYearMapper;

    @Override
    public Integer createStadAdlDriverYear(StadAdlDriverYearSaveReqVO createReqVO) {
        // 插入
        StadAdlDriverYearDO stadAdlDriverYear = BeanUtils.toBean(createReqVO, StadAdlDriverYearDO.class);
        stadAdlDriverYearMapper.insert(stadAdlDriverYear);
        // 返回
        return stadAdlDriverYear.getId();
    }

    @Override
    public void updateStadAdlDriverYear(StadAdlDriverYearSaveReqVO updateReqVO) {
        // 校验存在
        validateStadAdlDriverYearExists(updateReqVO.getId());
        // 更新
        StadAdlDriverYearDO updateObj = BeanUtils.toBean(updateReqVO, StadAdlDriverYearDO.class);
        stadAdlDriverYearMapper.updateById(updateObj);
    }

    @Override
    public void deleteStadAdlDriverYear(Integer id) {
        // 校验存在
        validateStadAdlDriverYearExists(id);
        // 删除
        stadAdlDriverYearMapper.deleteById(id);
    }

    private void validateStadAdlDriverYearExists(Integer id) {
        if (stadAdlDriverYearMapper.selectById(id) == null) {
            throw exception(STAD_ADL_DRIVER_YEAR_NOT_EXISTS);
        }
    }

    @Override
    public StadAdlDriverYearDO getStadAdlDriverYear(Integer id) {
        return stadAdlDriverYearMapper.selectById(id);
    }

    @Override
    public PageResult<StadAdlDriverYearDO> getStadAdlDriverYearPage(StadAdlDriverYearPageReqVO pageReqVO) {
        return stadAdlDriverYearMapper.selectPage(pageReqVO);
    }

}