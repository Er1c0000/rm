package top.rangming.nrv.module.nrv.admin.service.stadRated;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadRated.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadRated.StadRatedPassengerComplaintDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;
import top.rangming.nrv.framework.common.util.object.BeanUtils;

import top.rangming.nrv.module.nrv.admin.dal.mysql.stadRated.StadRatedPassengerComplaintMapper;

import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.*;

/**
 * 乘客投诉信息 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class StadRatedPassengerComplaintServiceImpl implements StadRatedPassengerComplaintService {

    @Resource
    private StadRatedPassengerComplaintMapper stadRatedPassengerComplaintMapper;

    @Override
    public Long createStadRatedPassengerComplaint(StadRatedPassengerComplaintSaveReqVO createReqVO) {
        // 插入
        StadRatedPassengerComplaintDO stadRatedPassengerComplaint = BeanUtils.toBean(createReqVO, StadRatedPassengerComplaintDO.class);
        stadRatedPassengerComplaintMapper.insert(stadRatedPassengerComplaint);
        // 返回
        return stadRatedPassengerComplaint.getId();
    }

    @Override
    public void updateStadRatedPassengerComplaint(StadRatedPassengerComplaintSaveReqVO updateReqVO) {
        // 校验存在
        validateStadRatedPassengerComplaintExists(updateReqVO.getId());
        // 更新
        StadRatedPassengerComplaintDO updateObj = BeanUtils.toBean(updateReqVO, StadRatedPassengerComplaintDO.class);
        stadRatedPassengerComplaintMapper.updateById(updateObj);
    }

    @Override
    public void deleteStadRatedPassengerComplaint(Long id) {
        // 校验存在
        validateStadRatedPassengerComplaintExists(id);
        // 删除
        stadRatedPassengerComplaintMapper.deleteById(id);
    }

    private void validateStadRatedPassengerComplaintExists(Long id) {
        if (stadRatedPassengerComplaintMapper.selectById(id) == null) {
            throw exception(STAD_RATED_PASSENGER_COMPLAINT_NOT_EXISTS);
        }
    }

    @Override
    public StadRatedPassengerComplaintDO getStadRatedPassengerComplaint(Long id) {
        return stadRatedPassengerComplaintMapper.selectById(id);
    }

    @Override
    public PageResult<StadRatedPassengerComplaintDO> getStadRatedPassengerComplaintPage(StadRatedPassengerComplaintPageReqVO pageReqVO) {
        return stadRatedPassengerComplaintMapper.selectPage(pageReqVO);
    }

}