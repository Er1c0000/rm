package top.rangming.nrv.module.nrv.admin.service.passengercomplaint;

import java.util.*;
import javax.validation.*;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;
import top.rangming.nrv.module.nrv.admin.controller.admin.passengercomplaint.vo.PassengerComplaintPageReqVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.passengercomplaint.vo.PassengerComplaintSaveReqVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.passengercomplaint.PassengerComplaintDO;

/**
 * 乘客投诉信息 Service 接口
 *
 * @author adminRm01
 */
public interface PassengerComplaintService {

    /**
     * 创建乘客投诉信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createPassengerComplaint(@Valid PassengerComplaintSaveReqVO createReqVO);

    /**
     * 更新乘客投诉信息
     *
     * @param updateReqVO 更新信息
     */
    void updatePassengerComplaint(@Valid PassengerComplaintSaveReqVO updateReqVO);

    /**
     * 删除乘客投诉信息
     *
     * @param id 编号
     */
    void deletePassengerComplaint(Long id);

    /**
     * 获得乘客投诉信息
     *
     * @param id 编号
     * @return 乘客投诉信息
     */
    PassengerComplaintDO getPassengerComplaint(Long id);

    /**
     * 获得乘客投诉信息分页
     *
     * @param pageReqVO 分页查询
     * @return 乘客投诉信息分页
     */
    PageResult<PassengerComplaintDO> getPassengerComplaintPage(PassengerComplaintPageReqVO pageReqVO);

}