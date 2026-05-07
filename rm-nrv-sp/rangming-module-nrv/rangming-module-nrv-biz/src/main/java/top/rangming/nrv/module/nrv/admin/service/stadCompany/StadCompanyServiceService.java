package top.rangming.nrv.module.nrv.admin.service.stadCompany;

import java.util.*;
import javax.validation.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadCompany.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadCompany.StadCompanyServiceDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;

/**
 * 企业营运数据 Service 接口
 *
 * @author adminRm01
 */
public interface StadCompanyServiceService {

    /**
     * 创建企业营运数据
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createStadCompanyService(@Valid StadCompanyServiceSaveReqVO createReqVO);

    /**
     * 更新企业营运数据
     *
     * @param updateReqVO 更新信息
     */
    void updateStadCompanyService(@Valid StadCompanyServiceSaveReqVO updateReqVO);

    /**
     * 删除企业营运数据
     *
     * @param id 编号
     */
    void deleteStadCompanyService(Long id);

    /**
     * 获得企业营运数据
     *
     * @param id 编号
     * @return 企业营运数据
     */
    StadCompanyServiceDO getStadCompanyService(Long id);

    /**
     * 获得企业营运数据分页
     *
     * @param pageReqVO 分页查询
     * @return 企业营运数据分页
     */
    PageResult<StadCompanyServiceDO> getStadCompanyServicePage(StadCompanyServicePageReqVO pageReqVO);

}