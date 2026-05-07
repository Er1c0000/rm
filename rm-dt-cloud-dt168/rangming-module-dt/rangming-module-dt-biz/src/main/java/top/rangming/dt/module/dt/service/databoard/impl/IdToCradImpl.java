package top.rangming.dt.module.dt.service.databoard.impl;


import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import top.rangming.dt.module.dt.dal.mysql.databoard.IdToCradMapper;
import top.rangming.dt.module.dt.service.databoard.IIdToCrad;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;

/**
 * 驾校信用代码查询 Service 实现
 */
@Service
public class IdToCradImpl implements IIdToCrad {

    @Resource  // 注入 Mapper 接口
    private IdToCradMapper dtSchoolMapper;

    @Override
    public List<Long> getEsEnterpriseIdList(List<Long> idList, List<Long> districtList) {
        // 1. 边界处理：若两个列表都为空，返回空集合（避免全表查询）
        boolean idListEmpty = CollectionUtils.isEmpty(idList);
        boolean districtListEmpty = CollectionUtils.isEmpty(districtList);
        if (idListEmpty && districtListEmpty) {
            return Collections.emptyList();
        }
        // 2. 调用 Mapper 查询去重的 creditcode
        List<Long> creditCodeList = dtSchoolMapper.selectEsEnterpriseIdByParams(idList, districtList);
        return creditCodeList;
    }
}
