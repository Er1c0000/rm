package top.rangming.gs.system.dal.mysql.customcategory.dynamicmapper;

import top.rangming.gs.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.gs.system.api.customcategory.dto.Customcategoryvalue;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

@Mapper
public interface ServicetableCustomcategoryvalueMapper extends BaseMapperX<Customcategoryvalue> {

    default List<Customcategoryvalue> selectListByDataIds(Collection<Long> dataIds) {
        QueryWrapper<Customcategoryvalue> queryWrapper = new QueryWrapper<>();
        queryWrapper.in("data_id", dataIds);
        return selectList(queryWrapper);
    }
}
