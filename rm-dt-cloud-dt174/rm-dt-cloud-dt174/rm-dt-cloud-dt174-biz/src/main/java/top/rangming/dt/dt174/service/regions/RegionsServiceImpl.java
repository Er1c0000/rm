package top.rangming.dt.dt174.service.regions;

import top.rangming.dt.dt174.controller.admin.regions.vo.RegionsPageReqVO;
import top.rangming.dt.dt174.controller.admin.regions.vo.RegionsSaveReqVO;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import top.rangming.dt.dt174.dal.dataobject.regions.RegionsDO;
import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.framework.common.util.object.BeanUtils;

import top.rangming.dt.dt174.dal.mysql.regions.RegionsMapper;

import static top.rangming.dt.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.dt.dt174.enums.ErrorCodeConstants.*;

/**
 * 驾校教学区域 Service 实现类
 *
 * @author KB
 */
@Service
@Validated
public class RegionsServiceImpl implements RegionsService {

    @Resource
    private RegionsMapper regionsMapper;

    @Override
    public Integer createRegions(RegionsSaveReqVO createReqVO) {
        // 插入
        RegionsDO regions = BeanUtils.toBean(createReqVO, RegionsDO.class);
        regionsMapper.insert(regions);
        // 返回
        return regions.getId();
    }

    @Override
    public void updateRegions(RegionsSaveReqVO updateReqVO) {
        // 校验存在
        validateRegionsExists(updateReqVO.getId());
        // 更新
        RegionsDO updateObj = BeanUtils.toBean(updateReqVO, RegionsDO.class);
        regionsMapper.updateById(updateObj);
    }

    @Override
    public void deleteRegions(Integer id) {
        // 校验存在
        validateRegionsExists(id);
        // 删除
        regionsMapper.deleteById(id);
    }

    private void validateRegionsExists(Integer id) {
        if (regionsMapper.selectById(id) == null) {
            throw exception(REGIONS_NOT_EXISTS);
        }
    }

    @Override
    public RegionsDO getRegions(Integer id) {
        return regionsMapper.selectById(id);
    }

    @Override
    public PageResult<RegionsDO> getRegionsPage(RegionsPageReqVO pageReqVO) {
        return regionsMapper.selectPage(pageReqVO);
    }
    @Override
    public Long countAllRegions(String[] creditcodeArray){
        QueryWrapper<RegionsDO> wrapper = new QueryWrapper<>();

        if (creditcodeArray != null && creditcodeArray.length > 0) {
            // 条件查询：统计inscode数组匹配的学校数量
            wrapper.in("creditcode", creditcodeArray);
        }

        // 无inscode参数或数组为空时统计所有学校
        return regionsMapper.selectCount(wrapper);
    }
}