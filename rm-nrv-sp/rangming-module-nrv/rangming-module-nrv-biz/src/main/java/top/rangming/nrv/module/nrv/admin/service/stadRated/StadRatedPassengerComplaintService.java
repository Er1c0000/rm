package top.rangming.nrv.module.nrv.admin.service.stadRated;

import java.util.*;
import javax.validation.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadRated.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadRated.StadRatedPassengerComplaintDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;

/**
 * 乘客投诉信息 Service 接口
 *
 * @author adminRm01
 */
public interface StadRatedPassengerComplaintService {

    /**
     * 创建乘客投诉信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createStadRatedPassengerComplaint(@Valid StadRatedPassengerComplaintSaveReqVO createReqVO);

    /**
     * 更新乘客投诉信息
     *
     * @param updateReqVO 更新信息
     */
    void updateStadRatedPassengerComplaint(@Valid StadRatedPassengerComplaintSaveReqVO updateReqVO);

    /**
     * 删除乘客投诉信息
     *
     * @param id 编号
     */
    void deleteStadRatedPassengerComplaint(Long id);

    /**
     * 获得乘客投诉信息
     *
     * @param id 编号
     * @return 乘客投诉信息
     */
    StadRatedPassengerComplaintDO getStadRatedPassengerComplaint(Long id);

    /**
     * 获得乘客投诉信息分页
     *
     * @param pageReqVO 分页查询
     * @return 乘客投诉信息分页
     */
    PageResult<StadRatedPassengerComplaintDO> getStadRatedPassengerComplaintPage(StadRatedPassengerComplaintPageReqVO pageReqVO);

}