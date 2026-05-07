package top.rangming.gs.system.service.customcategory;

import java.util.*;
import javax.validation.*;

import top.rangming.gs.system.controller.admin.customcategory.vo.CustomcategoryPageReqVO;
import top.rangming.gs.system.controller.admin.customcategory.vo.CustomcategorySaveReqVO;
import top.rangming.gs.system.dal.dataobject.customcategory.CustomcategoryAndValueDO;
import top.rangming.gs.system.dal.dataobject.customcategory.CustomcategoryDO;
import top.rangming.gs.system.dal.dataobject.customcategory.CustomcategoryValueDO;
import top.rangming.gs.framework.common.pojo.PageResult;
import top.rangming.gs.framework.common.pojo.PageParam;

/**
 * 系统自定义分类 Service 接口
 *
 * @author 陈厚来
 */
public interface CustomcategoryService {

    /**
     * 创建系统自定义分类
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCustomcategory(@Valid CustomcategorySaveReqVO createReqVO);

    /**
     * 更新系统自定义分类
     *
     * @param updateReqVO 更新信息
     */
    void updateCustomcategory(@Valid CustomcategorySaveReqVO updateReqVO);

    /**
     * 删除系统自定义分类
     *
     * @param id 编号
     */
    void deleteCustomcategory(Long id);

    /**
     * 获得系统自定义分类
     *
     * @param id 编号
     * @return 系统自定义分类
     */
    CustomcategoryDO getCustomcategory(Long id);

    /**
     * 获得系统自定义分类分页
     *
     * @param pageReqVO 分页查询
     * @return 系统自定义分类分页
     */
    PageResult<CustomcategoryDO> getCustomcategoryPage(CustomcategoryPageReqVO pageReqVO);

    // ==================== 子表（系统自定义分类值） ====================

    /**
     * 获得系统自定义分类值分页
     *
     * @param pageReqVO 分页查询
     * @param customcategoryId 自定义分类编号
     * @return 系统自定义分类值分页
     */
    PageResult<CustomcategoryValueDO> getCustomcategoryValuePage(PageParam pageReqVO, Long customcategoryId);

    /**
     * 创建系统自定义分类值
     *
     * @param customcategoryValue 创建信息
     * @return 编号
     */
    Long createCustomcategoryValue(@Valid CustomcategoryValueDO customcategoryValue);

    /**
     * 更新系统自定义分类值
     *
     * @param customcategoryValue 更新信息
     */
    void updateCustomcategoryValue(@Valid CustomcategoryValueDO customcategoryValue);

    /**
     * 删除系统自定义分类值
     *
     * @param id 编号
     */
    void deleteCustomcategoryValue(Long id);

	/**
	 * 获得系统自定义分类值
	 *
	 * @param id 编号
     * @return 系统自定义分类值
	 */
    CustomcategoryValueDO getCustomcategoryValue(Long id);

    /**
     * 获得精简版系统自定义分类和对应值的map
     *
     * @param serviceTableId 业务表编号
     * @return 系统自定义分类值
     */
    Map<String, List<CustomcategoryAndValueDO>> getCustomcategoryAndValue(Long serviceTableId, long tenantId);
}