package top.rangming.dt.module.dt.service.databoard;

import java.util.List;

/**
 * 驾校信用代码查询 Service 接口
 */
public interface IIdToCrad {

    /**
     * 根据驾校 id 列表或区域编码列表，查询去重的统一社会信用代码
     * @param idList 驾校 id 列表（可为空）
     * @param districtList 区域编码列表（可为空）
     * @return 去重后的 creditcode 集合（若两个列表都为空，返回空集合）
     */
    List<Long> getEsEnterpriseIdList(List<Long> idList, List<Long> districtList);
}
