package top.rangming.nrv.module.nrv.admin.service.progress;

import java.util.*;
import javax.validation.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.progress.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.progress.ProgressDO;
import top.rangming.nrv.framework.common.pojo.PageResult;

/**
 * 订单过程 Service 接口
 *
 * @author 让明开发
 */
public interface ProgressService {

    /**
     * 创建订单过程
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createProgress(@Valid ProgressSaveReqVO createReqVO);

    /**
     * 更新订单过程
     *
     * @param updateReqVO 更新信息
     */
    void updateProgress(@Valid ProgressSaveReqVO updateReqVO);

    /**
     * 删除订单过程
     *
     * @param id 编号
     */
    void deleteProgress(String id);

    /**
     * 获得订单过程
     *
     * @param id 编号
     * @return 订单过程
     */
    Map<String, Object> getProgress(String id);

    /**
     * 获得订单过程分页
     *
     * @param pageReqVO 分页查询
     * @return 订单过程分页
     */
    PageResult<ProgressDO> getProgressPage(ProgressPageReqVO pageReqVO);

}