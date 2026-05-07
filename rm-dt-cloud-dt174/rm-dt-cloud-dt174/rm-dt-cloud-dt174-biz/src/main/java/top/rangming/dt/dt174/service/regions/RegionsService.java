package top.rangming.dt.dt174.service.regions;

import javax.validation.*;
import top.rangming.dt.dt174.controller.admin.regions.vo.RegionsPageReqVO;
import top.rangming.dt.dt174.controller.admin.regions.vo.RegionsSaveReqVO;
import top.rangming.dt.dt174.dal.dataobject.regions.RegionsDO;
import top.rangming.dt.framework.common.pojo.PageResult;

/**
 * 驾校教学区域 Service 接口
 *
 * @author KB
 */
public interface RegionsService {

    /**
     * 创建驾校教学区域
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createRegions(@Valid RegionsSaveReqVO createReqVO);

    /**
     * 更新驾校教学区域
     *
     * @param updateReqVO 更新信息
     */
    void updateRegions(@Valid RegionsSaveReqVO updateReqVO);

    /**
     * 删除驾校教学区域
     *
     * @param id 编号
     */
    void deleteRegions(Integer id);

    /**
     * 获得驾校教学区域
     *
     * @param id 编号
     * @return 驾校教学区域
     */
    RegionsDO getRegions(Integer id);

    /**
     * 获得驾校教学区域分页
     * @param pageReqVO 分页查询
     * @return 驾校教学区域分页
     */
    PageResult<RegionsDO> getRegionsPage(RegionsPageReqVO pageReqVO);

    Long countAllRegions(String[] creditcodeArray);
}