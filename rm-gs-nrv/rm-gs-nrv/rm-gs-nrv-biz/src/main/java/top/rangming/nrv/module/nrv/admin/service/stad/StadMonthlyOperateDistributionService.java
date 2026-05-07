package top.rangming.nrv.module.nrv.admin.service.stad;

import top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo.StadOperateDistributionRespVO;

import java.util.List;

public interface StadMonthlyOperateDistributionService {
    List<StadOperateDistributionRespVO> getMonthlyOperateDistributionData(String address, String companyId, Integer type);
}
