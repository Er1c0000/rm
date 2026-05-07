package top.rangming.gs.system.service.customcategory;

import top.rangming.gs.system.controller.admin.customcategory.vo.CustomcategoryPageReqVO;
import top.rangming.gs.system.controller.admin.customcategory.vo.CustomcategorySaveReqVO;
import top.rangming.gs.system.dal.dataobject.customcategory.CustomcategoryAndValueDO;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

import top.rangming.gs.system.dal.dataobject.customcategory.CustomcategoryDO;
import top.rangming.gs.system.dal.dataobject.customcategory.CustomcategoryValueDO;
import top.rangming.gs.framework.common.pojo.PageResult;
import top.rangming.gs.framework.common.pojo.PageParam;
import top.rangming.gs.framework.common.util.object.BeanUtils;

import top.rangming.gs.system.dal.mysql.customcategory.CustomcategoryMapper;
import top.rangming.gs.system.dal.mysql.customcategory.CustomcategoryValueMapper;

import static top.rangming.gs.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.gs.system.enums.ErrorCodeConstants.*;

/**
 * 系统自定义分类 Service 实现类
 *
 * @author 陈厚来
 */
@Service
@Validated
public class CustomcategoryServiceImpl implements CustomcategoryService {

    @Resource
    private CustomcategoryMapper customcategoryMapper;
    @Resource
    private CustomcategoryValueMapper customcategoryValueMapper;

    @Override
    public Long createCustomcategory(CustomcategorySaveReqVO createReqVO) {
        // 插入
        CustomcategoryDO customcategory = BeanUtils.toBean(createReqVO, CustomcategoryDO.class);
        customcategoryMapper.insert(customcategory);
        // 返回
        return customcategory.getId();
    }

    @Override
    public void updateCustomcategory(CustomcategorySaveReqVO updateReqVO) {
        // 校验存在
        validateCustomcategoryExists(updateReqVO.getId());
        // 更新
        CustomcategoryDO updateObj = BeanUtils.toBean(updateReqVO, CustomcategoryDO.class);
        customcategoryMapper.updateById(updateObj);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteCustomcategory(Long id) {
        // 校验存在
        validateCustomcategoryExists(id);
        // 删除
        customcategoryMapper.deleteById(id);

        // 删除子表
        deleteCustomcategoryValueByCustomcategoryId(id);
    }

    private void validateCustomcategoryExists(Long id) {
        if (customcategoryMapper.selectById(id) == null) {
            throw exception(CUSTOMCATEGORY_NOT_EXISTS);
        }
    }

    @Override
    public CustomcategoryDO getCustomcategory(Long id) {
        return customcategoryMapper.selectById(id);
    }

    @Override
    public PageResult<CustomcategoryDO> getCustomcategoryPage(CustomcategoryPageReqVO pageReqVO) {
        return customcategoryMapper.selectPage(pageReqVO);
    }

    // ==================== 子表（系统自定义分类值） ====================

    @Override
    public PageResult<CustomcategoryValueDO> getCustomcategoryValuePage(PageParam pageReqVO, Long customcategoryId) {
        return customcategoryValueMapper.selectPage(pageReqVO, customcategoryId);
    }

    @Override
    public Long createCustomcategoryValue(CustomcategoryValueDO customcategoryValue) {
        customcategoryValueMapper.insert(customcategoryValue);
        return customcategoryValue.getId();
    }

    @Override
    public void updateCustomcategoryValue(CustomcategoryValueDO customcategoryValue) {
        // 校验存在
        validateCustomcategoryValueExists(customcategoryValue.getId());
        // 更新
        customcategoryValue.setUpdater(null).setUpdateTime(null); // 解决更新情况下：updateTime 不更新
        customcategoryValueMapper.updateById(customcategoryValue);
    }

    @Override
    public void deleteCustomcategoryValue(Long id) {
        // 校验存在
        validateCustomcategoryValueExists(id);
        // 删除
        customcategoryValueMapper.deleteById(id);
    }

    @Override
    public CustomcategoryValueDO getCustomcategoryValue(Long id) {
        return customcategoryValueMapper.selectById(id);
    }



    private void validateCustomcategoryValueExists(Long id) {
        if (customcategoryValueMapper.selectById(id) == null) {
            throw exception(CUSTOMCATEGORY_VALUE_NOT_EXISTS);
        }
    }

    private void deleteCustomcategoryValueByCustomcategoryId(Long customcategoryId) {
        customcategoryValueMapper.deleteByCustomcategoryId(customcategoryId);
    }

    // ==================== 其他模块调用 ====================

    @Override
    public Map<String, List<CustomcategoryAndValueDO>> getCustomcategoryAndValue(Long serviceTableId, long tenantId) {
        List<CustomcategoryAndValueDO> list = customcategoryMapper.selectCustomcategoryAndValue(serviceTableId, tenantId);
        return list.stream()
                .collect(Collectors.groupingBy(
                        item -> item.getCategoryName(),
                        HashMap::new,  // 保持插入顺序
                        Collectors.toList()
                ));
    }
}