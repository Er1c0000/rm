package top.rangming.dt.dt174.service.index.impl;

import org.springframework.stereotype.Service;
import top.rangming.dt.dt174.controller.admin.record.vo.RecordPeriodVO;
import top.rangming.dt.dt174.dal.mysql.car.CarMapper;
import top.rangming.dt.dt174.dal.mysql.coach.CoachMapper;
import top.rangming.dt.dt174.dal.mysql.regions.RegionsMapper;
import top.rangming.dt.dt174.dal.mysql.school.SchoolMapper;
import top.rangming.dt.dt174.service.index.IndexService;

import javax.annotation.Resource;

@Service
public class IndexServiceImpl implements IndexService {
    @Resource
    private SchoolMapper schoolMapper;
    @Resource
    private RegionsMapper regionsMapper;
    @Resource
    private CoachMapper coachMapper;
    @Resource
    private CarMapper carMapper;

    /**
     * 获取首页统计信息
     * @return 首页统计信息
     */
    @Override
    public RecordPeriodVO getSchoolData() {
        return null;
    }
}
