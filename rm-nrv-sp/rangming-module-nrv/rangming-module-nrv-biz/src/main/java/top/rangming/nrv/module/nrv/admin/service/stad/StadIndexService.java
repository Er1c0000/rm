package top.rangming.nrv.module.nrv.admin.service.stad;

import top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo.StadOrderRunRespVO;

import java.util.List;
import java.util.Map;

/**
 * 首页数据统计接口
 *
 * @author adminRm01
 */
public interface StadIndexService {

    List<Map<String, Object>> getDepHeatMap(String date, String dateType);

    List<Map<String, Object>> getDestHeatMap(String date, String dateType);
}
